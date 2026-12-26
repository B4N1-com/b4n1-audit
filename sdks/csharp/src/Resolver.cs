using System;
using System.Collections.Generic;
using System.IO;
using System.Net;
using System.Net.Http;
using System.Runtime.InteropServices;
using System.Security.Cryptography;
using System.Text;
using System.Threading.Tasks;

namespace B4n1Audit;

/// <summary>
/// Resolución del motor b4n1-audit sin empotrarlo (§10m, 2026-12-14).
///
/// Orden ÚNICO en los 7 wrappers:
/// 1. B4N1_AUDIT_BIN (puerta offline: si no existe, falla loud)
/// 2. caché verificada &lt;cache&gt;/b4n1/b4n1-audit/&lt;version&gt;/&lt;platform&gt;/
/// 3. descarga del release del tag v&lt;version&gt; + SHA256SUMS del MISMO tag;
///    el SHA-256 se verifica ANTES de ejecutar
/// </summary>
public static class Resolver
{
    /// <summary>
    /// Contrato publico: ruta del motor como texto. Es el nombre que el resto de
    /// SDKs expone, para que la suite los ejercite con el mismo driver.
    /// </summary>
    public static string Resolve()
    {
        return BinaryPath();
    }

    internal const string SdkVersion = "0.3.7";

    private const string BinEnv = "B4N1_AUDIT_BIN";
    private const string CacheEnv = "B4N1_AUDIT_CACHE_DIR";
    private const string BaseEnv = "B4N1_AUDIT_RELEASE_BASE_URL";
    private const string Crate = "b4n1-audit";
    private const string DefaultBase = "https://github.com/B4N1-com/b4n1-audit/releases/download";

    internal static readonly string[] Published =
    {
        "linux-amd64", "linux-arm64", "linux-ia32", "macos-x64",
        "macos-arm64", "windows-amd64", "windows-ia32",
    };

    /// <summary>Plataforma publicada para este runtime; null si no está soportada.</summary>
    internal static string? PlatformKey()
    {
        string? arch = RuntimeInformation.ProcessArchitecture switch
        {
            Architecture.X64 => "amd64",
            Architecture.Arm64 => "arm64",
            Architecture.X86 => "ia32",
            _ => null,
        };
        if (arch is null) return null;
        if (RuntimeInformation.IsOSPlatform(OSPlatform.Linux)) return $"linux-{arch}";
        if (RuntimeInformation.IsOSPlatform(OSPlatform.OSX))
            return $"macos-{(arch == "arm64" ? "arm64" : "x64")}";
        if (RuntimeInformation.IsOSPlatform(OSPlatform.Windows)) return $"windows-{arch}";
        return null;
    }

    internal static string AssetName(string plat) =>
        plat.StartsWith("windows-", StringComparison.Ordinal) ? $"{Crate}-{plat}.exe" : $"{Crate}-{plat}";

    internal static string CacheRoot()
    {
        var over = Environment.GetEnvironmentVariable(CacheEnv);
        if (!string.IsNullOrWhiteSpace(over)) return over.Trim();

        if (RuntimeInformation.IsOSPlatform(OSPlatform.Windows))
            return Environment.GetEnvironmentVariable("LOCALAPPDATA")
                ?? Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.UserProfile), "AppData", "Local");
        if (RuntimeInformation.IsOSPlatform(OSPlatform.OSX))
            return Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.UserProfile), "Library", "Caches");
        var xdg = Environment.GetEnvironmentVariable("XDG_CACHE_HOME");
        return string.IsNullOrWhiteSpace(xdg)
            ? Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.UserProfile), ".cache")
            : xdg;
    }

    /// <summary>sha256sum format → nombre → hex; líneas raras se ignoran.</summary>
    internal static Dictionary<string, string> ParseSums(string text)
    {
        var map = new Dictionary<string, string>(StringComparer.Ordinal);
        foreach (var raw in text.Split('\n'))
        {
            var line = raw.Trim();
            if (line.Length == 0) continue;
            var parts = line.Split((char[]?)null, StringSplitOptions.RemoveEmptyEntries);
            if (parts.Length != 2) continue;
            map[parts[1].TrimStart('*')] = parts[0].ToLowerInvariant();
        }
        return map;
    }

    internal static string Sha256Of(string file)
    {
        using var sha = SHA256.Create();
        using var fs = File.OpenRead(file);
        var hash = sha.ComputeHash(fs);
        var sb = new StringBuilder(hash.Length * 2);
        foreach (var b in hash) sb.Append(b.ToString("x2"));
        return sb.ToString();
    }

    private static string Instructions(string? plat, string asset)
    {
        var shown = plat ?? "<plataforma no publicada>";
        return $"descarga el fichero {asset} y SHA256SUMS desde v{SdkVersion} " +
               $"({DefaultBase}/v{SdkVersion}/), colócalos en " +
               $"{Path.Combine(CacheRoot(), "b4n1", Crate, SdkVersion, shown)}/ " +
               $"o define {BinEnv} con la ruta al binario";
    }

    private static void Download(string url, string dest)
    {
        using var handler = new HttpClientHandler { AllowAutoRedirect = true };
        using var client = new HttpClient(handler) { Timeout = TimeSpan.FromSeconds(120) };
        client.DefaultRequestHeaders.UserAgent.ParseAdd("b4n1-audit-sdk");
        using var res = client.GetAsync(url, HttpCompletionOption.ResponseHeadersRead)
            .GetAwaiter().GetResult();
        if (res.StatusCode != HttpStatusCode.OK)
        {
            try { File.Delete(dest); } catch { /* best-effort */ }
            throw new InvalidOperationException($"HTTP {(int)res.StatusCode} en {url}");
        }
        using var body = res.Content.ReadAsStream();
        using var outFile = new FileStream(dest, FileMode.Create, FileAccess.Write, FileShare.None);
        body.CopyTo(outFile);
    }

    /// <summary>Ruta ejecutable del motor, descargándolo si hace falta.</summary>
    internal static string BinaryPath()
    {
        var envBin = Environment.GetEnvironmentVariable(BinEnv);
        if (!string.IsNullOrWhiteSpace(envBin))
        {
            if (File.Exists(envBin)) return envBin;
            throw new B4n1Audit.AuditException(
                $"audit-binary-not-found: {BinEnv}={envBin} no existe " +
                "(la variable es la puerta offline y no cae a otra ruta)");
        }

        var plat = PlatformKey();
        if (plat is null)
        {
            throw new B4n1Audit.AuditException(
                $"audit-unsupported-platform: {RuntimeInformation.OSDescription}/" +
                $"{RuntimeInformation.ProcessArchitecture} no está publicada; " +
                $"plataformas del release: {string.Join(", ", Published)}");
        }

        var asset = AssetName(plat);
        var dir = Path.Combine(CacheRoot(), "b4n1", Crate, SdkVersion, plat);
        var binary = Path.Combine(dir, asset);
        var sumsFile = Path.Combine(dir, "SHA256SUMS");

        if (File.Exists(binary) && File.Exists(sumsFile))
        {
            try
            {
                var expected = ParseSums(File.ReadAllText(sumsFile)).GetValueOrDefault(asset);
                if (expected is not null && Sha256Of(binary) == expected) return binary;
            }
            catch (IOException) { /* caché ilegible: se trata como corrupto */ }
            try { File.Delete(binary); } catch (IOException) { /* se sobrescribe al final */ }
        }

        var baseUrl = Environment.GetEnvironmentVariable(BaseEnv);
        if (string.IsNullOrWhiteSpace(baseUrl)) baseUrl = DefaultBase;
        var tag = $"{baseUrl!.TrimEnd('/')}/v{SdkVersion}";

        try
        {
            Directory.CreateDirectory(dir);
        }
        catch (IOException e)
        {
            throw new B4n1Audit.AuditException(
                $"audit-download-failed: no se pudo crear el caché {dir}: {e.Message}. " +
                Instructions(plat, asset));
        }

        var tmpBin = Path.Combine(dir, $".{asset}.part");
        var tmpSums = Path.Combine(dir, ".SHA256SUMS.part");
        try
        {
            Download($"{tag}/SHA256SUMS", tmpSums);
            Download($"{tag}/{asset}", tmpBin);
        }
        catch (Exception e) when (e is InvalidOperationException or HttpRequestException or IOException or TaskCanceledException)
        {
            TryDelete(tmpBin);
            TryDelete(tmpSums);
            throw new B4n1Audit.AuditException(
                $"audit-download-failed: no se pudo descargar {asset} desde {tag} " +
                $"(sin red o el release aún no existe): {e.Message}. " +
                Instructions(plat, asset));
        }

        Dictionary<string, string> sums;
        try
        {
            sums = ParseSums(File.ReadAllText(tmpSums));
        }
        catch (IOException e)
        {
            TryDelete(tmpBin);
            TryDelete(tmpSums);
            throw new B4n1Audit.AuditException(
                $"audit-download-failed: SHA256SUMS ilegible: {e.Message}. " +
                Instructions(plat, asset));
        }
        if (!sums.TryGetValue(asset, out var expectedSha))
        {
            TryDelete(tmpBin);
            TryDelete(tmpSums);
            throw new B4n1Audit.AuditException(
                $"audit-checksum-missing: SHA256SUMS de v{SdkVersion} no lista {asset}. " +
                Instructions(plat, asset));
        }
        var got = Sha256Of(tmpBin);
        if (!string.Equals(got, expectedSha, StringComparison.Ordinal))
        {
            TryDelete(tmpBin);
            TryDelete(tmpSums);
            throw new B4n1Audit.AuditException(
                $"audit-checksum-mismatch: {asset} esperado {expectedSha} y recibido {got}; " +
                "NO se ejecuta (descárgalo otra vez del release oficial)");
        }

        try
        {
            if (!RuntimeInformation.IsOSPlatform(OSPlatform.Windows))
                File.SetUnixFileMode(tmpBin, UnixFileMode.UserRead | UnixFileMode.UserWrite | UnixFileMode.UserExecute);
            File.Move(tmpSums, sumsFile, overwrite: true);
            File.Move(tmpBin, binary, overwrite: true);
        }
        catch (IOException e)
        {
            TryDelete(tmpBin);
            TryDelete(tmpSums);
            throw new B4n1Audit.AuditException(
                $"audit-download-failed: no se pudo instalar el caché en {dir}: {e.Message}. " +
                Instructions(plat, asset));
        }
        return binary;
    }

    private static void TryDelete(string path)
    {
        try { File.Delete(path); } catch (IOException) { /* best-effort */ }
    }
}
