<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Escáner de seguridade e calidade de código: un núcleo nativo, envoltorios finos para Python, JavaScript, Java, C#, Ruby, PHP e Go.

[English](README.md) · [Español](i18n/README.es.md) · [Deutsch](i18n/README.de.md) · [Français](i18n/README.fr.md) · [Italiano](i18n/README.it.md) · [Português (BR)](i18n/README.pt-BR.md) · [Русский](i18n/README.ru.md) · [العربية](i18n/README.ar.md) · [हिन्दी](i18n/README.hi.md) · [日本語](i18n/README.ja.md) · [한국어](i18n/README.ko.md) · [中文](i18n/README.zh-CN.md)

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](LICENSE)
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

> **Sobre o aviso de malware npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** é un
> **falso positivo**. O paquete é un envoltorio fino - non `postinstall`, sen rede en
> tempo de instalación — e o binario contén regras de detección do escáner (SQLi/XSS/OWASP
> patróns) que tropezou cunha heurística. Detalles, probas e disputas presentadas:
> [b4n1.com/gl/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Envoltorio de Python para `b4n1-audit` motor - unha seguridade e calidade de código
escáner que se envía como un único binario precompilado. O SDK é un envoltorio fino:
no primeiro uso, descarga o binario para a túa plataforma desde a versión de GitHub
e verifica o seu SHA-256. Non hai nada que compilar nin tempo de execución externo.

## Instalar

```bash
pip install b4n1-audit
```

Require Python ≥ 3.8. O binario precompilado descárgase no primeiro uso (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Inicio rápido

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` eleva `AuditError` (co stderr do binario) cando o proceso sae
distinto de cero. Orde de resolución binaria: `B4N1_AUDIT_BIN` → Descarga da versión de caché / GitHub → `PATH`.

## O que escanea

O SDK expón toda a superficie do motor, por exemplo:

| Verbo | Finalidade |
|------|---------|
| `scan` / `json` | Análisis de directorios, informe JSON |
| `sarif` | Saída SARIF para integración de CI |
| `cve-check` | Comprobación de CVE de dependencia contra unha base de datos integrada |
| `secrets` | Chaves/fichas de API en ficheiros e historial |
| `scan-ai` | Comprobacións de inxección inmediata, MCP e repo-intoxicación |
| `memory` | Problemas de seguridade da memoria (fugas, UB, desbordamentos) |
| `semgrep` | Motor de regras de camiño rápido |
| `report` | Informe HTML autónomo |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenza

Distribuído baixo a licenza Business Source 1.1 (BUSL-1.1) máis un EULA para
o binario do motor. O código fonte é propietario.
