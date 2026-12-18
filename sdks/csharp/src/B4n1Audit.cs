using System;
using System.Diagnostics;
using System.IO;
using System.Runtime.InteropServices;
using System.Text;
using System.Text.Json;

namespace B4n1Audit;

/// <summary>
/// Wrapper .NET del motor b4n1-audit.
///
/// El paquete publicado lleva SOLO este wrapper: el motor viaja como asset del
/// release del tag v&lt;SdkVersion&gt; y se descarga verificado al primer uso
/// (ver <see cref="Resolver"/>).
/// </summary>
public static class B4n1Audit
{
    /// <summary>Versión del SDK (el motor se pide al tag v&lt;SdkVersion&gt;).</summary>
    public const string SdkVersion = Resolver.SdkVersion;

    /// <summary>Fallo tipado del binario o del entorno (§5: loud, nunca silencioso).</summary>
    public class AuditException : Exception
    {
        public AuditException(string message) : base(message) { }
    }

    /// <summary>Nombre del asset para esta plataforma; null si no está publicada.</summary>
    public static string? PlatformBinaryName()
    {
        var plat = Resolver.PlatformKey();
        return plat is null ? null : Resolver.AssetName(plat);
    }

    /// <summary>
    /// Ruta del motor: B4N1_AUDIT_BIN (offline) &gt; caché verificada &gt;
    /// descarga del release. Lanza AuditException con código tipado (audit-*).
    /// </summary>
    public static string BinaryPath() => Resolver.BinaryPath();

    /// <summary>Invoca el binario; stdout crudo. Exit ≠ 0 → AuditException.</summary>
    public static string RunRaw(params string[] args) => RunRaw(null, args);

    /// <summary>Con timeout opcional (ms).</summary>
    public static string RunRaw(int? timeoutMs, params string[] args)
    {
        var psi = new ProcessStartInfo
        {
            FileName = BinaryPath(),
            RedirectStandardOutput = true,
            RedirectStandardError = true,
            UseShellExecute = false,
        };
        foreach (var a in args) psi.ArgumentList.Add(a);

        using var proc = Process.Start(psi) ?? throw new AuditException("no se pudo iniciar el binario");
        var stdout = proc.StandardOutput.ReadToEnd();
        var stderr = proc.StandardError.ReadToEnd();
        if (timeoutMs is int t && !proc.WaitForExit(t))
        {
            try { proc.Kill(entireProcessTree: true); } catch { /* ya terminado */ }
            throw new AuditException($"timeout tras {t} ms: {string.Join(' ', args)}");
        }
        proc.WaitForExit();
        if (proc.ExitCode != 0)
            throw new AuditException($"b4n1-audit exit={proc.ExitCode}: {string.Join(' ', args)}\nstderr: {Truncate(stderr, 2000)}");
        return stdout;
    }

    /// <summary>Como RunRaw pero parsea JSON (JsonElement) cuando la salida lo es.</summary>
    public static object Run(params string[] args)
    {
        var outText = RunRaw(args);
        try
        {
            using var doc = JsonDocument.Parse(outText);
            return doc.RootElement.Clone();
        }
        catch (JsonException)
        {
            return outText; // salida no-JSON: texto humano
        }
    }

    private static string Truncate(string s, int max) =>
        s.Length <= max ? s : s[..max] + "…";
}
