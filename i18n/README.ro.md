<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scaner de securitate și calitate a codului — un nucleu nativ, pachete subțiri pentru Python, JavaScript, Java, C#, Ruby, PHP și Go.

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

> **Despre avizul de malware npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** este un
> **fals pozitiv**. Pachetul este un ambalaj subțire - nu `postinstall`, fără rețea la
> timpul de instalare — iar binarul conține reguli de detectare a scanerului (SQLi/XSS/OWASP
> modele) care a împiedicat o euristică. Detalii, probe și litigiile formulate:
> [b4n1.com/ro/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Înveliș Python pentru `b4n1-audit` motor — un cod de calitate și securitate
scaner care este livrat ca un singur binar precompilat. SDK-ul este un înveliș subțire:
la prima utilizare, descarcă binarul pentru platforma dvs. din versiunea GitHub
și își verifică SHA-256. Nu există nimic de compilat și nici un runtime extern.

## Instala

```bash
pip install b4n1-audit
```

Necesită Python ≥ 3.8. Binarul precompilat este descărcat la prima utilizare (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Pornire rapidă

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ridică `AuditError` (cu stderr-ul binarului) când procesul iese
diferit de zero. Ordine de rezoluție binară: `B4N1_AUDIT_BIN` → cache / descărcare versiuni GitHub → `PATH`.

## Ce scanează

SDK-ul expune întreaga suprafață a motorului, de exemplu:

| Verb | Scop |
|------|---------|
| `scan` / `json` | Scanare director, raport JSON |
| `sarif` | Ieșire SARIF pentru integrarea CI |
| `cve-check` | Verificarea dependenței CVE față de o bază de date încorporată |
| `secrets` | Chei / jetoane API în fișiere și istoric |
| `scan-ai` | Verificări prompte de injectare, MCP și repo-otrăvire |
| `memory` | Probleme de siguranță a memoriei (scurgeri, UB, depășiri) |
| `semgrep` | Motor de reguli cu cale rapidă |
| `report` | Raport HTML autonom |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenţă

Distribuit sub Licența Business Source 1.1 (BUSL-1.1) plus un EULA pentru
binarul motorului. Codul sursă este proprietar.
