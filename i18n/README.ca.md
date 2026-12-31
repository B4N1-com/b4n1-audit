<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Escàner de seguretat i qualitat de codi: un nucli natiu, embolcalls prims per a Python, JavaScript, Java, C#, Ruby, PHP i Go.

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

> **📖 Manual complet — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Sobre l'avís de programari maliciós npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** és un
> **fals positiu**. El paquet és un embolcall prim, no `postinstall`, sense xarxa a
> temps d'instal·lació, i el binari conté regles de detecció de l'escàner (SQLi/XSS/OWASP
> patrons) que van ensopegar una heurística. Detalls, proves i disputes presentades:
> [b4n1.com/ca/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Embolcall de Python per a `b4n1-audit` motor: seguretat i qualitat de codi
escàner que s'envia com un únic binari precompilat. L'SDK és un embolcall prim:
al primer ús, baixa el binari de la vostra plataforma des de la versió de GitHub
i verifica el seu SHA-256. No hi ha res per compilar ni temps d'execució extern.

## Instal·lar

```bash
pip install b4n1-audit
```

Requereix Python ≥ 3.8. El binari precompilat es descarrega el primer ús (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Inici ràpid

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` puja `AuditError` (amb l'stderr del binari) quan el procés surt
diferent de zero. Ordre de resolució binària: `B4N1_AUDIT_BIN` → descàrrega del llançament de la memòria cau / GitHub → `PATH`.

## El que escaneja

L'SDK exposa tota la superfície del motor, per exemple:

| Verb | Propòsit |
|------|---------|
| `scan` / `json` | Exploració de directoris, informe JSON |
| `sarif` | Sortida SARIF per a la integració de CI |
| `cve-check` | Comprovació de CVE de dependència amb una base de dades incrustada |
| `secrets` | Claus/fitxers API en fitxers i historial |
| `scan-ai` | Injecció ràpida, MCP i controls de repo-intoxicació |
| `memory` | Problemes de seguretat de memòria (fuites, UB, desbordaments) |
| `semgrep` | Motor de regles de camí ràpid |
| `report` | Informe HTML autònom |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## llicència

Distribuït sota la llicència d'origen empresarial 1.1 (BUSL-1.1) més un EULA per a
el binari del motor. El codi font és propietari.
