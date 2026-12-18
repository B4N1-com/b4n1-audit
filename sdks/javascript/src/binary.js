"use strict";
/**
 * Resolución del motor b4n1-audit sin empotrarlo (§10m, decisión 2026-12-14).
 *
 * Orden ÚNICO en los 7 wrappers:
 *   1. B4N1_AUDIT_BIN (la puerta offline: si no existe, falla loud y NO cae a otra ruta)
 *   2. caché verificada <cache>/b4n1/b4n1-audit/<version>/<platform>/<asset>
 *   3. descarga <base>/v<version>/<asset> + SHA256SUMS del MISMO tag, verifica
 *      el SHA-256 ANTES de ejecutar y cachea
 *
 * La comprobación local del caché es síncrona y barata; la descarga (solo en
 * frío) se delega a un proceso Node aparte, porque `https` es asíncrono y el
 * wrapper promete una API síncrona. Con el caché lleno no hay hijo ni red.
 */
const crypto = require("crypto");
const fs = require("fs");
const os = require("os");
const path = require("path");
const { execFileSync } = require("child_process");

const { VERSION } = require("./version");

const BIN_ENV = "B4N1_AUDIT_BIN";
const CACHE_ENV = "B4N1_AUDIT_CACHE_DIR";
const BASE_ENV = "B4N1_AUDIT_RELEASE_BASE_URL";
const CRATE = "b4n1-audit";
const DEFAULT_BASE = `https://github.com/B4N1-com/${CRATE}/releases/download`;
const WORKER = path.join(__dirname, "download-worker.js");

const PUBLISHED = [
  "linux-amd64",
  "linux-arm64",
  "linux-ia32",
  "macos-x64",
  "macos-arm64",
  "windows-amd64",
  "windows-ia32",
];

/** Fallo tipado: el prefijo del mensaje ES el código (audit-*). */
class ResolveError extends Error {
  constructor(message) {
    super(message);
    this.name = "ResolveError";
  }
}

/** (platform, arch) → plataforma publicada; null si no está soportada. */
function platformKey() {
  const archMap = { x64: "amd64", arm64: "arm64", ia32: "ia32", x86: "ia32" };
  const arch = archMap[os.arch()] || null;
  if (!arch) return null;
  if (process.platform === "linux") return `linux-${arch}`;
  if (process.platform === "darwin")
    return `macos-${arch === "arm64" ? "arm64" : "x64"}`;
  if (process.platform === "win32") return `windows-${arch}`;
  return null;
}

/** Plataforma → nombre del asset del release (Windows lleva .exe). */
function assetName(plat) {
  return plat.startsWith("windows-") ? `${CRATE}-${plat}.exe` : `${CRATE}-${plat}`;
}

/** Raíz del caché: env > XDG/OS por defecto (nunca dentro del paquete). */
function cacheRoot() {
  const override = (process.env[CACHE_ENV] || "").trim();
  if (override) return path.resolve(override.replace(/^~(?=$|\/)/, os.homedir()));
  if (process.platform === "win32") {
    return process.env.LOCALAPPDATA || path.join(os.homedir(), "AppData", "Local");
  }
  if (process.platform === "darwin") {
    return path.join(os.homedir(), "Library", "Caches");
  }
  return process.env.XDG_CACHE_HOME || path.join(os.homedir(), ".cache");
}

function sha256Of(file) {
  return crypto.createHash("sha256").update(fs.readFileSync(file)).digest("hex");
}

/** sha256sum format → Map(nombre → hex). Líneas raras se ignoran. */
function parseSums(text) {
  const out = new Map();
  for (const line of text.split(/\r?\n/)) {
    const parts = line.trim().split(/\s+/);
    if (parts.length !== 2) continue;
    out.set(parts[1].replace(/^\*/, ""), parts[0].toLowerCase());
  }
  return out;
}

function instructions(plat, asset) {
  const shown = plat || "<plataforma no publicada>";
  return (
    `descarga el fichero ${asset} y SHA256SUMS desde v${VERSION} ` +
    `(${DEFAULT_BASE}/v${VERSION}/), colócalos en ` +
    `${path.join(cacheRoot(), "b4n1", CRATE, VERSION, shown)}/ ` +
    `o define ${BIN_ENV} con la ruta al binario`
  );
}

/**
 * Devuelve la ruta ejecutable del motor, descargándolo si hace falta.
 * Lanza ResolveError con código tipado cuando no puede.
 */
function binaryPath() {
  const envBin = (process.env[BIN_ENV] || "").trim();
  if (envBin) {
    const resolved = path.resolve(envBin.replace(/^~(?=$|\/)/, os.homedir()));
    if (fs.existsSync(resolved) && fs.statSync(resolved).isFile()) return resolved;
    throw new ResolveError(
      `audit-binary-not-found: ${BIN_ENV}=${envBin} no existe ` +
        "(la variable es la puerta offline y no cae a otra ruta)"
    );
  }

  const plat = platformKey();
  if (!plat) {
    throw new ResolveError(
      `audit-unsupported-platform: ${process.platform}/${os.arch()} no está ` +
        `publicada; plataformas del release: ${PUBLISHED.join(", ")}`
    );
  }

  const asset = assetName(plat);
  const targetDir = path.join(cacheRoot(), "b4n1", CRATE, VERSION, plat);
  const binary = path.join(targetDir, asset);
  const sumsFile = path.join(targetDir, "SHA256SUMS");

  if (fs.existsSync(binary) && fs.existsSync(sumsFile)) {
    const sums = parseSums(fs.readFileSync(sumsFile, "utf8"));
    const expected = sums.get(asset);
    if (expected && sha256Of(binary) === expected) return binary;
    // Caché corrupto o sin huella: se descarta y se vuelve a descargar.
    fs.rmSync(binary, { force: true });
  }

  const base = (process.env[BASE_ENV] || DEFAULT_BASE).replace(/\/+$/, "");
  const tag = `${base}/v${VERSION}`;
  try {
    fs.mkdirSync(targetDir, { recursive: true });
  } catch (e) {
    throw new ResolveError(
      `audit-download-failed: no se pudo crear el caché ${targetDir}: ${e.message}. ` +
        instructions(plat, asset)
    );
  }

  try {
    execFileSync(process.execPath, [WORKER, targetDir, asset, tag], {
      encoding: "utf8",
      stdio: ["ignore", "pipe", "pipe"],
      timeout: 120000,
    });
  } catch (e) {
    const detail = (e.stderr ? String(e.stderr) : e.message || "").trim();
    throw new ResolveError(
      `audit-download-failed: no se pudo descargar ${asset} desde ${tag} ` +
        `(sin red o el release aún no existe): ${detail}. ` +
        instructions(plat, asset)
    );
  }

  const tmpBin = path.join(targetDir, `.${asset}.part`);
  const tmpSums = path.join(targetDir, ".SHA256SUMS.part");
  const sums = parseSums(fs.readFileSync(tmpSums, "utf8"));
  const expected = sums.get(asset);
  if (!expected) {
    fs.rmSync(tmpBin, { force: true });
    fs.rmSync(tmpSums, { force: true });
    throw new ResolveError(
      `audit-checksum-missing: SHA256SUMS de v${VERSION} no lista ${asset}. ` +
        instructions(plat, asset)
    );
  }
  const got = sha256Of(tmpBin);
  if (got !== expected) {
    fs.rmSync(tmpBin, { force: true });
    fs.rmSync(tmpSums, { force: true });
    throw new ResolveError(
      `audit-checksum-mismatch: ${asset} esperado ${expected} y recibido ${got}; ` +
        "NO se ejecuta (descárgalo otra vez del release oficial)"
    );
  }

  fs.chmodSync(tmpBin, 0o755);
  fs.renameSync(tmpSums, sumsFile);
  fs.renameSync(tmpBin, binary);
  return binary;
}

module.exports = {
  binaryPath,
  platformKey,
  assetName,
  ResolveError,
  BIN_ENV,
  VERSION,
};
