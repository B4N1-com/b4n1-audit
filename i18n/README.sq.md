<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Skaneri i sigurisë dhe i cilësisë së kodit — një bërthamë amtare, mbështjellës të hollë për Python, JavaScript, Java, C#, Ruby, PHP dhe Go.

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

> **📖 Manual i plotë — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Rreth këshillimit npm malware (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** është një
> **pozitive false**. Paketa është një mbështjellës i hollë - jo `postinstall`, nuk ka rrjet në
> koha e instalimit — dhe binar përmban rregullat e zbulimit të skanerit (SQLi/XSS/OWASP
> modelet) që penguan një heuristik. Detajet, provat dhe mosmarrëveshjet e paraqitura:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Mbështjellës Python për `b4n1-audit` motor - një cilësi sigurie dhe kodi
skaner që dërgohet si një binar i vetëm i parakompiluar. SDK është një mbështjellës i hollë:
në përdorimin e parë, ai shkarkon binarin për platformën tuaj nga lëshimi i GitHub
dhe verifikon SHA-256 të saj. Nuk ka asgjë për të përpiluar dhe asnjë kohë ekzekutimi të jashtëm.

## Instaloni

```bash
pip install b4n1-audit
```

Kërkon Python ≥ 3.8. Binar i parapërpiluar shkarkohet në përdorimin e parë (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Fillimi i shpejtë

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ngre `AuditError` (me stderr-in e binarit) kur procesi del
jo zero. Renditja e rezolucionit binar: `B4N1_AUDIT_BIN` → shkarkimi i lëshimit të cache / GitHub → `PATH`.

## Çfarë skanon

SDK ekspozon sipërfaqen e plotë të motorit, për shembull:

| Folje | Qëllimi |
|------|---------|
| `scan` / `json` | Skanimi i drejtorisë, raporti JSON |
| `sarif` | Prodhimi SARIF për integrimin CI |
| `cve-check` | Kontrolli i varësisë CVE kundrejt një baze të dhënash të integruar |
| `secrets` | Çelësat / shenjat API në skedarë dhe histori |
| `scan-ai` | Kontrollet e menjëhershme të injektimit, MCP dhe helmimit të repove |
| `memory` | Probleme me sigurinë e kujtesës (rrjedhje, UB, tejmbushje) |
| `semgrep` | Motori i rregullave me rrugë të shpejtë |
| `report` | Raport HTML i pavarur |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenca

Shpërndarë sipas Licencës së Burimit të Biznesit 1.1 (BUSL-1.1) plus një EULA për
binar i motorit. Kodi burimor është i pronarit.
