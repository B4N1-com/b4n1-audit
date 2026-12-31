<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Sikkerheds- og kodekvalitetsscanner — én indbygget kerne, tynde omslag til Python, JavaScript, Java, C#, Ruby, PHP og Go.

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

> **📖 Fuld manual — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Om npm malware-rådgivningen (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** det er en
> **falsk positiv**. Pakken er en tynd indpakning — nej `postinstall`, intet netværk kl
> installationstid - og binæren indeholder scannerdetektionsregler (SQLi/XSS/OWASP
> mønstre), der udløste en heuristik. Detaljer, beviser og de indgivne tvister:
> [b4n1.com/da/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python-indpakning til `b4n1-audit` motor — en sikkerhed og kodekvalitet
scanner, der sendes som en enkelt prækompileret binær. SDK er en tynd indpakning:
ved første brug downloader den binæren til din platform fra GitHub-udgivelsen
og verificerer sin SHA-256. Der er intet at kompilere og ingen ekstern runtime.

## Installere

```bash
pip install b4n1-audit
```

Kræver Python ≥ 3.8. Den prækompilerede binære fil downloades ved første brug (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Hurtig start

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` rejser `AuditError` (med binærens stderr), når processen afsluttes
ikke-nul. Binær opløsningsrækkefølge: `B4N1_AUDIT_BIN` → cache / GitHub release download → `PATH`.

## Hvad den scanner

SDK blotlægger hele motorens overflade, for eksempel:

| Udsagnsord | Formål |
|------|---------|
| `scan` / `json` | Katalogscanning, JSON-rapport |
| `sarif` | SARIF-output til CI-integration |
| `cve-check` | Afhængigheds-CVE-tjek mod en indlejret database |
| `secrets` | API nøgler / tokens i filer og historie |
| `scan-ai` | Hurtig injektion, MCP og gentagelsesforgiftningskontrol |
| `memory` | Hukommelsessikkerhedsproblemer (lækager, UB, overløb) |
| `semgrep` | Fast-path regel motor |
| `report` | Selvstændig HTML-rapport |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licens

Distribueret under Business Source License 1.1 (BUSL-1.1) plus en EULA for
motorens binære. Source code is proprietary.
