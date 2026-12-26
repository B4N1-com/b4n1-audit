package com.b4n1.audit;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Resolución del motor b4n1-audit sin empotrarlo (§10m, 2026-12-14).
 *
 * <p>Orden ÚNICO en los 7 wrappers:
 * <ol>
 *   <li>{@code B4N1_AUDIT_BIN} (puerta offline: si no existe, falla loud)</li>
 *   <li>caché verificada {@code <cache>/b4n1/b4n1-audit/<version>/<platform>/}</li>
 *   <li>descarga del release del tag {@code v<version>} + SHA256SUMS del MISMO
 *       tag; el SHA-256 se verifica ANTES de ejecutar</li>
 * </ol>
 */
public final class Resolver {

    /**
     * Contrato publico: ruta del motor como texto. Es el nombre que el resto de
     * SDKs expone, para que la suite los ejercite con el mismo driver.
     */
    public static String resolve() {
        return binaryPath();
    }

    static final String SDK_VERSION = "0.3.7";

    private static final String BIN_ENV = "B4N1_AUDIT_BIN";
    private static final String CACHE_ENV = "B4N1_AUDIT_CACHE_DIR";
    private static final String BASE_ENV = "B4N1_AUDIT_RELEASE_BASE_URL";
    private static final String CRATE = "b4n1-audit";
    private static final String DEFAULT_BASE =
        "https://github.com/B4N1-com/b4n1-audit/releases/download";
    private static final String[] PUBLISHED = {
        "linux-amd64", "linux-arm64", "linux-ia32", "macos-x64",
        "macos-arm64", "windows-amd64", "windows-ia32",
    };

    private Resolver() {}

    /** Plataforma publicada para esta JVM; null si no está soportada. */
    static String platformKey() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String archRaw = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        String arch;
        if (archRaw.equals("amd64") || archRaw.equals("x86_64")) arch = "amd64";
        else if (archRaw.equals("aarch64") || archRaw.equals("arm64")) arch = "arm64";
        else if (archRaw.equals("x86") || archRaw.equals("i386") || archRaw.equals("i686")) arch = "ia32";
        else return null;

        if (os.contains("linux")) return "linux-" + arch;
        if (os.contains("mac") || os.contains("darwin"))
            return "macos-" + ("arm64".equals(arch) ? "arm64" : "x64");
        if (os.contains("windows")) return "windows-" + arch;
        return null;
    }

    static String assetName(String plat) {
        return plat.startsWith("windows-") ? CRATE + "-" + plat + ".exe" : CRATE + "-" + plat;
    }

    static Path cacheRoot() {
        String override = System.getenv(CACHE_ENV);
        if (override != null && !override.isBlank()) return Path.of(override.trim());
        String xdg = System.getenv("XDG_CACHE_HOME");
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            String local = System.getenv("LOCALAPPDATA");
            return Path.of(local != null ? local : System.getProperty("user.home"), "AppData", "Local");
        }
        if (os.contains("mac") || os.contains("darwin"))
            return Path.of(System.getProperty("user.home"), "Library", "Caches");
        return xdg != null && !xdg.isBlank()
            ? Path.of(xdg) : Path.of(System.getProperty("user.home"), ".cache");
    }

    /** sha256sum format → {nombre: hex}; líneas raras se ignoran. */
    static Map<String, String> parseSums(String text) {
        Map<String, String> out = new HashMap<>();
        for (String line : text.split("\\R")) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 2) continue;
            out.put(parts[1].replaceFirst("^\\*", ""), parts[0].toLowerCase(Locale.ROOT));
        }
        return out;
    }

    private static String sha256(Path file) throws IOException {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] buf = new byte[1 << 20];
            try (var in = Files.newInputStream(file)) {
                int n;
                while ((n = in.read(buf)) > 0) md.update(buf, 0, n);
            }
            StringBuilder sb = new StringBuilder();
            for (byte b : md.digest()) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }

    private static String instructions(String plat, String asset) {
        String shown = plat != null ? plat : "<plataforma no publicada>";
        return "descarga el fichero " + asset + " y SHA256SUMS desde v" + SDK_VERSION
            + " (" + DEFAULT_BASE + "/v" + SDK_VERSION + "/), colócalos en "
            + cacheRoot().resolve("b4n1").resolve(CRATE).resolve(SDK_VERSION).resolve(shown)
            + "/ o define " + BIN_ENV + " con la ruta al binario";
    }

    private static void download(String url, Path dest) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(30))
            .build();
        HttpRequest req = HttpRequest.newBuilder(URI.create(url))
            .timeout(Duration.ofSeconds(120))
            .header("User-Agent", "b4n1-audit-sdk")
            .GET()
            .build();
        HttpResponse<Path> res = client.send(req, HttpResponse.BodyHandlers.ofFile(dest));
        if (res.statusCode() != 200) {
            Files.deleteIfExists(dest);
            throw new IOException("HTTP " + res.statusCode() + " en " + url);
        }
    }

    /** Ruta ejecutable del motor, descargándolo si hace falta. */
    static String binaryPath() {
        String envBin = System.getenv(BIN_ENV);
        if (envBin != null && !envBin.isBlank()) {
            Path p;
            try {
                p = Path.of(envBin.trim());
            } catch (RuntimeException e) {
                throw new B4n1Audit.AuditException(
                    "audit-binary-not-found: " + BIN_ENV + "=" + envBin + " no es una ruta válida");
            }
            if (Files.isRegularFile(p)) return p.toString();
            throw new B4n1Audit.AuditException(
                "audit-binary-not-found: " + BIN_ENV + "=" + envBin
                    + " no existe (la variable es la puerta offline y no cae a otra ruta)");
        }

        String plat = platformKey();
        if (plat == null) {
            throw new B4n1Audit.AuditException(
                "audit-unsupported-platform: " + System.getProperty("os.name") + "/"
                    + System.getProperty("os.arch")
                    + " no está publicada; plataformas del release: " + String.join(", ", PUBLISHED));
        }

        String asset = assetName(plat);
        Path dir = cacheRoot().resolve("b4n1").resolve(CRATE).resolve(SDK_VERSION).resolve(plat);
        Path binary = dir.resolve(asset);
        Path sumsFile = dir.resolve("SHA256SUMS");

        if (Files.isRegularFile(binary) && Files.isRegularFile(sumsFile)) {
            try {
                String expected = parseSums(Files.readString(sumsFile, StandardCharsets.UTF_8)).get(asset);
                if (expected != null && sha256(binary).equals(expected)) return binary.toString();
            } catch (IOException ignored) {
                // caché ilegible: se trata como corrupto
            }
            try {
                Files.deleteIfExists(binary); // caché corrupto: se descarta y se rebaja
            } catch (IOException ignored) {
                // si no se puede borrar, la descarga escribirá encima al final
            }
        }

        String base = System.getenv(BASE_ENV);
        if (base == null || base.isBlank()) base = DEFAULT_BASE;
        base = base.replaceAll("/+$", "");
        String tag = base + "/v" + SDK_VERSION;

        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new B4n1Audit.AuditException(
                "audit-download-failed: no se pudo crear el caché " + dir + ": "
                    + e.getMessage() + ". " + instructions(plat, asset));
        }

        Path tmpBin = dir.resolve("." + asset + ".part");
        Path tmpSums = dir.resolve(".SHA256SUMS.part");
        try {
            download(tag + "/SHA256SUMS", tmpSums);
            download(tag + "/" + asset, tmpBin);
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            deleteQuietly(tmpBin);
            deleteQuietly(tmpSums);
            throw new B4n1Audit.AuditException(
                "audit-download-failed: no se pudo descargar " + asset + " desde " + tag
                    + " (sin red o el release aún no existe): " + e.getMessage() + ". "
                    + instructions(plat, asset));
        }

        Map<String, String> sums;
        try {
            sums = parseSums(Files.readString(tmpSums, StandardCharsets.UTF_8));
        } catch (IOException e) {
            deleteQuietly(tmpBin);
            deleteQuietly(tmpSums);
            throw new B4n1Audit.AuditException(
                "audit-download-failed: SHA256SUMS ilegible: " + e.getMessage() + ". "
                    + instructions(plat, asset));
        }
        String expected = sums.get(asset);
        if (expected == null) {
            deleteQuietly(tmpBin);
            deleteQuietly(tmpSums);
            throw new B4n1Audit.AuditException(
                "audit-checksum-missing: SHA256SUMS de v" + SDK_VERSION + " no lista " + asset
                    + ". " + instructions(plat, asset));
        }
        String got;
        try {
            got = sha256(tmpBin);
        } catch (IOException e) {
            throw new B4n1Audit.AuditException(
                "audit-download-failed: no se pudo leer " + tmpBin + ": " + e.getMessage());
        }
        if (!got.equals(expected)) {
            deleteQuietly(tmpBin);
            deleteQuietly(tmpSums);
            throw new B4n1Audit.AuditException(
                "audit-checksum-mismatch: " + asset + " esperado " + expected + " y recibido "
                    + got + "; NO se ejecuta (descárgalo otra vez del release oficial)");
        }

        try {
            tmpBin.toFile().setExecutable(true, false);
            Files.move(tmpSums, sumsFile, StandardCopyOption.REPLACE_EXISTING);
            Files.move(tmpBin, binary, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            deleteQuietly(tmpBin);
            deleteQuietly(tmpSums);
            throw new B4n1Audit.AuditException(
                "audit-download-failed: no se pudo instalar el caché en " + dir + ": "
                    + e.getMessage() + ". " + instructions(plat, asset));
        }
        return binary.toString();
    }

    private static void deleteQuietly(Path p) {
        try {
            Files.deleteIfExists(p);
        } catch (IOException ignored) {
            // limpieza best-effort: nunca oculta el fallo original
        }
    }
}
