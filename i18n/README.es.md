<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Escáner de seguridad y calidad del código: un núcleo nativo, envoltorios finos para Python, JavaScript, Java, C#, Ruby, PHP y Go.

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](../LICENSE)
[![PyPI](https://img.shields.io/pypi/v/b4n1-audit.svg)](https://pypi.org/project/b4n1-audit/)
[![PyPI downloads](https://img.shields.io/pypi/dm/b4n1-audit.svg)](https://pypi.org/project/b4n1-audit/)
[![Pepy downloads](https://img.shields.io/pepy/dt/b4n1-audit.svg)](https://pepy.tech/project/b4n1-audit)
[![npm](https://img.shields.io/npm/v/b4n1-audit.svg)](https://www.npmjs.com/package/b4n1-audit)
[![npm downloads](https://img.shields.io/npm/dm/b4n1-audit.svg)](https://www.npmjs.com/package/b4n1-audit)
[![NuGet](https://img.shields.io/nuget/v/b4n1.audit.svg)](https://www.nuget.org/packages/b4n1.audit)
[![NuGet downloads](https://img.shields.io/nuget/dt/b4n1.audit.svg)](https://www.nuget.org/packages/b4n1.audit)
[![RubyGems](https://img.shields.io/gem/v/b4n1-audit.svg)](https://rubygems.org/gems/b4n1-audit)
[![Packagist](https://img.shields.io/packagist/v/b4n1/b4n1-audit.svg)](https://packagist.org/packages/b4n1/b4n1-audit)
[![Go Reference](https://pkg.go.dev/badge/github.com/B4N1-com/b4n1-audit/sdks/go.svg)](https://pkg.go.dev/github.com/B4N1-com/b4n1-audit/sdks/go)

> **📖 Manual completo — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Sobre el aviso de malware de npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** es un
> **falso positivo**. El paquete es un envoltorio fino — sin `postinstall`, sin red en
> tiempo de instalación — y el binario contiene reglas de detección del scanner (patrones
> SQLi/XSS/OWASP) que activaron una heurística. Detalles, evidencia y las disputas presentadas:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python envoltorio para el `b4n1-audit` motor: seguridad y calidad del código
escáner que se envía como un único binario precompilado. El SDK es una envoltura delgada:
En el primer uso, descarga el binario para su plataforma desde el GitHub liberar
y verifica su SHA-256. No hay nada que compilar ni tiempo de ejecución externo.

## Instalar

```bash
pip install b4n1-audit
```

Requiere Python ≥ 3.8. El binario precompilado se descarga la primera vez que se utiliza (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Inicio rápido

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` eleva `AuditError` (con el stderr del binario) cuando el proceso sale
distinto de cero. Orden de resolución binaria: `B4N1_AUDIT_BIN` → caché / GitHub descargar lanzamiento → `PATH`.

## lo que escanea

El SDK expone toda la superficie del motor, por ejemplo:

| Verbo | Objetivo |
|------|---------|
| `scan` / `json` | escaneo de directorio, JSON informe |
| `sarif` | Salida SARIF para la integración de CI |
| `cve-check` | Verificación de dependencia CVE con una base de datos integrada |
| `secrets` | API claves/tokens en archivos e historial |
| `scan-ai` | Inyección rápida, MCP y controles de intoxicación |
| `memory` | Problemas de seguridad de la memoria (fugas, UB, desbordamientos) |
| `semgrep` | Motor de reglas de ruta rápida |
| `report` | Informe HTML autónomo |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licencia

Distribuido bajo la licencia Business Source 1.1 (BUSL-1.1) más un EULA para
el binario del motor. El código fuente es propietario.
