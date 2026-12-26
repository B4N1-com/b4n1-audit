<?php
namespace B4N1\Audit;

/**
 * Resolución del motor b4n1-audit sin empotrarlo (§10m, 2026-12-14).
 *
 * Orden ÚNICO en los 7 wrappers:
 *   1. B4N1_AUDIT_BIN (puerta offline: si no existe, falla loud y NO cae a otra ruta)
 *   2. caché verificada <cache>/b4n1/b4n1-audit/<version>/<platform>/<asset>
 *   3. descarga <base>/v<version>/<asset> + SHA256SUMS del MISMO tag, verifica
 *      el SHA-256 ANTES de ejecutar y cachea
 */
final class Resolver {
    public const VERSION = "0.3.7";
    public const BIN_ENV = "B4N1_AUDIT_BIN";
    private const CACHE_ENV = "B4N1_AUDIT_CACHE_DIR";
    private const BASE_ENV = "B4N1_AUDIT_RELEASE_BASE_URL";
    private const CRATE = "b4n1-audit";
    private const DEFAULT_BASE = "https://github.com/B4N1-com/b4n1-audit/releases/download";
    public const PUBLISHED = [
        "linux-amd64", "linux-arm64", "linux-ia32", "macos-x64",
        "macos-arm64", "windows-amd64", "windows-ia32",
    ];

    /** Plataforma publicada para este PHP; null si no está soportada. */
    public static function platformKey(): ?string {
        $machine = strtolower((string) php_uname("m"));
        $arch = null;
        if (in_array($machine, ["x86_64", "amd64"], true)) $arch = "amd64";
        elseif (in_array($machine, ["aarch64", "arm64"], true)) $arch = "arm64";
        elseif (in_array($machine, ["i386", "i486", "i586", "i686", "x86"], true)) $arch = "ia32";

        switch (PHP_OS_FAMILY) {
            case "Linux":   return $arch ? "linux-$arch" : null;
            case "Darwin":  return "macos-" . ($arch === "arm64" ? "arm64" : "x64");
            case "Windows": return $arch ? "windows-$arch" : null;
            default:        return null;
        }
    }

    public static function assetName(string $plat): string {
        return str_starts_with($plat, "windows-") ? self::CRATE . "-$plat.exe" : self::CRATE . "-$plat";
    }

    public static function cacheRoot(): string {
        $override = trim((string) getenv(self::CACHE_ENV));
        if ($override !== "") return rtrim($override, "/\\");
        switch (PHP_OS_FAMILY) {
            case "Windows": return getenv("LOCALAPPDATA") ?: (getenv("USERPROFILE") ?: ".") . "\\AppData\\Local";
            case "Darwin":  return (getenv("HOME") ?: ".") . "/Library/Caches";
            default:        return getenv("XDG_CACHE_HOME") ?: (getenv("HOME") ?: ".") . "/.cache";
        }
    }

    /** sha256sum format → [nombre => hex]. Líneas raras se ignoran. */
    public static function parseSums(string $text): array {
        $out = [];
        foreach (preg_split('/\r?\n/', $text) as $line) {
            $parts = preg_split('/\s+/', trim($line));
            if ($parts === false || count($parts) !== 2) continue;
            $out[ltrim($parts[1], "*")] = strtolower($parts[0]);
        }
        return $out;
    }

    public static function instructions(?string $plat, string $asset): string {
        $shown = $plat ?? "<plataforma no publicada>";
        return "descarga el fichero $asset y SHA256SUMS desde v" . self::VERSION .
            " (" . self::DEFAULT_BASE . "/v" . self::VERSION . "/), colócalos en " .
            self::cacheRoot() . "/b4n1/" . self::CRATE . "/" . self::VERSION . "/$shown/ " .
            "o define " . self::BIN_ENV . " con la ruta al binario";
    }

    /** GET con redirects (GitHub manda a objects.githubusercontent.com). */
    private static function download(string $url, string $dest): void {
        $ctx = stream_context_create([
            "http"  => ["timeout" => 120, "follow_location" => 1, "max_redirects" => 8,
                        "header" => "User-Agent: b4n1-audit-sdk\r\n"],
            "https" => ["timeout" => 120],
        ]);
        $in = @fopen($url, "rb", false, $ctx);
        if ($in === false) {
            $err = error_get_last()["message"] ?? "sin respuesta";
            throw new \RuntimeException("no se pudo abrir $url: $err");
        }
        $out = @fopen($dest, "wb");
        if ($out === false) { fclose($in); throw new \RuntimeException("no se pudo escribir $dest"); }
        if (stream_copy_to_stream($in, $out) === false) {
            fclose($in); fclose($out); @unlink($dest);
            throw new \RuntimeException("copia incompleta de $url");
        }
        fclose($in); fclose($out);
    }

    /** Ruta ejecutable del motor, descargándolo si hace falta (o typed RuntimeException). */
    public static function binaryPath(): string {
        $env = trim((string) getenv(self::BIN_ENV));
        if ($env !== "") {
            if (is_file($env)) return $env;
            throw new \RuntimeException(
                "audit-binary-not-found: " . self::BIN_ENV . "=$env no existe " .
                "(la variable es la puerta offline y no cae a otra ruta)"
            );
        }

        $plat = self::platformKey();
        if ($plat === null) {
            throw new \RuntimeException(
                "audit-unsupported-platform: " . php_uname("s") . "/" . php_uname("m") .
                " no está publicada; plataformas del release: " . implode(", ", self::PUBLISHED)
            );
        }

        $asset = self::assetName($plat);
        $dir = self::cacheRoot() . "/b4n1/" . self::CRATE . "/" . self::VERSION . "/$plat";
        $binary = "$dir/$asset";
        $sumsFile = "$dir/SHA256SUMS";

        if (is_file($binary) && is_file($sumsFile)) {
            $sums = self::parseSums((string) file_get_contents($sumsFile));
            $expected = $sums[$asset] ?? null;
            if ($expected !== null && hash_file("sha256", $binary) === $expected) return $binary;
            @unlink($binary); // caché corrupto: se descarta y se rebaja
        }

        $base = rtrim((string) (getenv(self::BASE_ENV) ?: self::DEFAULT_BASE), "/");
        $tag = "$base/v" . self::VERSION;
        if (!is_dir($dir) && !@mkdir($dir, 0777, true) && !is_dir($dir)) {
            throw new \RuntimeException(
                "audit-download-failed: no se pudo crear el caché $dir. " . self::instructions($plat, $asset)
            );
        }

        $tmpBin = "$dir/.$asset.part";
        $tmpSums = "$dir/.SHA256SUMS.part";
        try {
            self::download("$tag/SHA256SUMS", $tmpSums);
            self::download("$tag/$asset", $tmpBin);
        } catch (\RuntimeException $e) {
            @unlink($tmpBin); @unlink($tmpSums);
            throw new \RuntimeException(
                "audit-download-failed: no se pudo descargar $asset desde $tag " .
                "(sin red o el release aún no existe): " . $e->getMessage() . ". " .
                self::instructions($plat, $asset)
            );
        }

        $sums = self::parseSums((string) file_get_contents($tmpSums));
        $expected = $sums[$asset] ?? null;
        if ($expected === null) {
            @unlink($tmpBin); @unlink($tmpSums);
            throw new \RuntimeException(
                "audit-checksum-missing: SHA256SUMS de v" . self::VERSION . " no lista $asset. " .
                self::instructions($plat, $asset)
            );
        }
        $got = hash_file("sha256", $tmpBin);
        if ($got !== $expected) {
            @unlink($tmpBin); @unlink($tmpSums);
            throw new \RuntimeException(
                "audit-checksum-mismatch: $asset esperado $expected y recibido $got; " .
                "NO se ejecuta (descárgalo otra vez del release oficial)"
            );
        }

        @chmod($tmpBin, 0755);
        if (!@rename($tmpSums, $sumsFile) || !@rename($tmpBin, $binary)) {
            @unlink($tmpBin); @unlink($tmpSums);
            throw new \RuntimeException("audit-download-failed: no se pudo instalar el caché en $dir. " . self::instructions($plat, $asset));
        }
        return $binary;
    }
}
