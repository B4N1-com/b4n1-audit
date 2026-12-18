/** Tipos del SDK b4n1-audit (JavaScript) — sin paso de build. */

export type RunOptions = {
  /** Timeout en ms; sin él no hay límite. */
  timeout?: number;
};

export declare class AuditError extends Error {
  name: "AuditError";
}

/** Versión del SDK (el motor se pide al tag v<VERSION>). */
export declare const VERSION: string;

/**
 * Ruta del motor: B4N1_AUDIT_BIN > caché verificada > descarga del release
 * del tag (SHA-256 verificado antes de ejecutar). Lanza AuditError si no.
 */
export declare function binaryPath(): string;

/**
 * Invoca el binario; stdout crudo. Exit ≠ 0 → AuditError.
 * Acepta variadic ("json", ".") o array (["json", "."], {timeout}).
 */
export declare function runRaw(
  ...rest: (string | string[] | RunOptions)[]
): string;

/** Como runRaw pero parsea JSON (objeto/array) cuando la salida lo es. */
export declare function run(
  ...rest: (string | string[] | RunOptions)[]
): unknown | string;
