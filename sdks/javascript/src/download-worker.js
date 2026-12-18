"use strict";
/**
 * download-worker — descarga los dos ficheros del release del tag pedido.
 *
 * Vive en un proceso aparte porque `https` es asíncrono y la API del wrapper
 * es síncrona (`execFileSync`). Escribe `<targetDir>/.<asset>.part` y
 * `<targetDir>/.SHA256SUMS.part`; NO verifica (el padre verifica el SHA-256
 * antes de mover nada a su sitio). Un fallo borra lo parcial y sale ≠ 0.
 *
 * Uso: node download-worker.js <targetDir> <asset> <tagUrl>
 */
const fs = require("fs");
const http = require("http");
const https = require("https");
const path = require("path");

const MAX_REDIRECTS = 5;

function get(url, dest, redirects = MAX_REDIRECTS) {
  return new Promise((resolve, reject) => {
    const mod = url.startsWith("https:") ? https : http;
    const req = mod.get(url, { headers: { "user-agent": "b4n1-audit-sdk" } }, (res) => {
      const status = res.statusCode || 0;
      if (status >= 300 && status < 400 && res.headers.location) {
        res.resume();
        if (redirects <= 0) return reject(new Error(`demasiados redirects en ${url}`));
        const next = new URL(res.headers.location, url).toString();
        return get(next, dest, redirects - 1).then(resolve, reject);
      }
      if (status !== 200) {
        res.resume();
        return reject(new Error(`HTTP ${status} en ${url}`));
      }
      const out = fs.createWriteStream(dest);
      res.pipe(out);
      out.on("finish", () => out.close(() => resolve()));
      out.on("error", reject);
      res.on("error", reject);
    });
    req.on("error", reject);
    req.setTimeout(60000, () => req.destroy(new Error(`timeout en ${url}`)));
  });
}

async function main() {
  const [targetDir, asset, tag] = process.argv.slice(2);
  if (!targetDir || !asset || !tag) {
    throw new Error("uso: download-worker.js <targetDir> <asset> <tagUrl>");
  }
  const tmpSums = path.join(targetDir, ".SHA256SUMS.part");
  const tmpBin = path.join(targetDir, `.${asset}.part`);
  try {
    await get(`${tag}/SHA256SUMS`, tmpSums);
    await get(`${tag}/${asset}`, tmpBin);
  } catch (e) {
    fs.rmSync(tmpSums, { force: true });
    fs.rmSync(tmpBin, { force: true });
    throw e;
  }
}

main().catch((e) => {
  process.stderr.write(String(e.message || e) + "\n");
  process.exit(3);
});
