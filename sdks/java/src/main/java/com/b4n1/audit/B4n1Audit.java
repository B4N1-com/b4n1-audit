package com.b4n1.audit;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Wrapper Java del binario precompilado b4n1-audit
 * (patrón one-binary-N-wrappers).
 *
 * Orden de resolución: B4N1_AUDIT_BIN &gt; binario empaquetado &gt; PATH &gt;
 * error loud (§5, sin fallbacks silenciosos).
 */
public final class B4n1Audit {

    /** Versión del SDK (el motor se pide al tag v&lt;SDK_VERSION&gt;). */
    public static final String SDK_VERSION = Resolver.SDK_VERSION;

    /** Fallo tipado del binario o del entorno (§5: loud, nunca silencioso). */
    public static final class AuditException extends RuntimeException {
        public AuditException(String message) {
            super(message);
        }
    }

    private B4n1Audit() {}

    /** Plataforma publicada para esta JVM; null si no está soportada. */
    static String platformBinaryName() {
        String plat = Resolver.platformKey();
        return plat == null ? null : Resolver.assetName(plat);
    }

    /**
     * Ruta del motor: {@code B4N1_AUDIT_BIN} (offline) &gt; caché verificada &gt;
     * descarga del release del tag {@code v<version>}. Lanza {@link AuditException}
     * con un código tipado ({@code audit-*}) cuando no puede.
     */
    public static String binaryPath() {
        return Resolver.binaryPath();
    }

    /** Invoca el binario; stdout crudo. Exit ≠ 0 → AuditException. */
    public static String runRaw(String... args) {
        List<String> cmd = new ArrayList<>();
        cmd.add(binaryPath());
        cmd.addAll(List.of(args));
        try {
            Process proc = new ProcessBuilder(cmd)
                .redirectErrorStream(false)
                .start();
            String out;
            String err;
            try (BufferedReader o = new BufferedReader(
                     new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8));
                 BufferedReader e = new BufferedReader(
                     new InputStreamReader(proc.getErrorStream(), StandardCharsets.UTF_8))) {
                out = o.lines().collect(Collectors.joining("\n"));
                err = e.lines().collect(Collectors.joining("\n"));
            }
            if (!proc.waitFor(2, TimeUnit.HOURS)) {
                proc.destroyForcibly();
                throw new AuditException("timeout (2h): " + String.join(" ", args));
            }
            if (proc.exitValue() != 0) {
                throw new AuditException("b4n1-audit exit=" + proc.exitValue()
                    + ": " + String.join(" ", args)
                    + "\nstderr: " + truncate(err, 2000));
            }
            return out;
        } catch (IOException e) {
            throw new AuditException("no se pudo ejecutar " + cmd.get(0) + ": " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AuditException("interrumpido invocando b4n1-audit");
        }
    }

    /** Como runRaw pero devuelve el texto tal cual (JSON lo parsea el llamador). */
    public static String run(String... args) {
        return runRaw(args);
    }

    private static String truncate(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max) + "…";
    }
}
