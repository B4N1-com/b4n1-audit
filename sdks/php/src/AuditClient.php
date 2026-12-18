<?php
namespace B4N1\Audit;

// Sin autoloader (test del árbol, copia suelta) el wrapper carga su resolver;
// con Composer el require_once es idempotente.
require_once __DIR__ . '/Resolver.php';

/**
 * Wrapper PHP del motor b4n1-audit.
 *
 * El paquete publicado lleva SOLO este wrapper: el motor se descarga verificado
 * del release del tag `v<VERSION>` al primer uso (ver Resolver).
 */
class AuditClient {
    public const VERSION = Resolver::VERSION;
    private string $binary;

    public function __construct(?string $binaryPath = null) {
        $this->binary = $binaryPath ?? Resolver::binaryPath();
    }

    /** Ruta del motor: B4N1_AUDIT_BIN > caché verificada > descarga del release. */
    public static function binaryPath(): string {
        return Resolver::binaryPath();
    }

    /** Invoca el binario; exit != 0 lanza RuntimeException (§5). */
    public function runRaw(array $args): string {
        $cmd = escapeshellarg($this->binary) . " " . implode(" ", array_map("escapeshellarg", $args)) . " 2>&1";
        $lines = [];
        $rc = 0;
        exec($cmd, $lines, $rc);
        $out = rtrim(implode("\n", $lines));
        if ($rc !== 0) {
            throw new \RuntimeException("b4n1-audit exit=$rc: " . implode(" ", $args) . "\nstderr: " . substr($out, 0, 2000));
        }
        return $out;
    }

    public function help(): string { return $this->runRaw(["--help"]); }
    public function scan(string $path): string { return $this->runRaw(["scan", $path]); }
    public function json(string $path): string { return $this->runRaw(["json", $path]); }
}
