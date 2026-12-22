"""b4n1audit — wrapper Python del binario ``b4n1-audit``.

Arquitectura de entrega (§10m, decisión 2026-12-14): el paquete publicado lleva
**solo el wrapper**; el motor viaja como asset del release del tag
``v<version>``. ``binary_path()`` lo descarga al primer uso, verificando el
SHA-256 contra ``SHA256SUMS`` del MISMO tag, y lo cachea. El segundo uso no
toca la red. ``B4N1_AUDIT_BIN`` es la puerta offline y gana siempre.

Contrato:
- ``binary_path()`` → resuelve (env > caché verificada > descarga del release).
- ``run(*args)`` invoca y devuelve stdout parseado como JSON cuando lo es.
- Exit ≠ 0 → ``AuditError`` con stderr tipado (nunca fallback silencioso).

Este módulo NO reimplementa escaneo: solo localiza, invoca y parsea.
"""

from __future__ import annotations

import json
import subprocess
from typing import Any, List, Optional, Union

from ._resolve import BIN_ENV, ResolveError, resolve

__version__ = "0.3.6"


class AuditError(RuntimeError):
    """Fallo tipado del binario o del entorno (§5: loud, nunca silencioso)."""


def binary_path() -> str:
    """Ruta ejecutable del motor (lanza ``AuditError`` con el código tipado)."""
    try:
        return resolve(__version__)
    except ResolveError as exc:
        raise AuditError(str(exc)) from exc


def run_raw(*args: str, timeout: Optional[int] = None) -> str:
    """Invoca el binario con *args* y devuelve stdout crudo. Exit ≠ 0 → AuditError."""
    cmd: List[str] = [binary_path(), *args]
    try:
        proc = subprocess.run(
            cmd, capture_output=True, text=True, timeout=timeout, check=False
        )
    except FileNotFoundError as e:
        raise AuditError(f"no se pudo ejecutar {cmd[0]}: {e}") from e
    except subprocess.TimeoutExpired as e:
        raise AuditError(f"timeout tras {timeout}s: {' '.join(cmd)}") from e
    if proc.returncode != 0:
        raise AuditError(
            f"b4n1-audit exit={proc.returncode}: {' '.join(args)}\n"
            f"stderr: {proc.stderr[:2000]}"
        )
    return proc.stdout


def run(*args: str, timeout: Optional[int] = None) -> Union[dict, list, str]:
    """Como ``run_raw`` pero parsea el stdout como JSON si lo es (dict/list)."""
    out = run_raw(*args, timeout=timeout)
    try:
        parsed: Any = json.loads(out)
    except (json.JSONDecodeError, ValueError):
        return out  # salidas no-JSON (texto humano) se entregan como str
    if isinstance(parsed, (dict, list)):
        return parsed
    return out


__all__ = ["AuditError", "binary_path", "run", "run_raw", "__version__"]
