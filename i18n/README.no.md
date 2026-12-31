<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Sikkerhets- og kodekvalitetsskanner – én innebygd kjerne, tynne omslag for Python, JavaScript, Java, C#, Ruby, PHP og Go.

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

> **📖 Full manual — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Om npm-veiledningen for skadelig programvare (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** det er en
> **falsk positiv**. Pakken er en tynn innpakning — nei `postinstall`, ikke noe nettverk kl
> installasjonstid - og binærfilen inneholder regler for skannerdeteksjon (SQLi/XSS/OWASP
> mønstre) som utløste en heuristikk. Detaljer, bevis og de innleverte tvistene:
> [b4n1.com/no/blogg/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python-omslag for `b4n1-audit` motor — en sikkerhet og kodekvalitet
skanner som leveres som en enkelt forhåndskompilert binær. SDK-en er en tynn innpakning:
ved første bruk laster den ned binærfilen for plattformen din fra GitHub-utgivelsen
og verifiserer SHA-256. Det er ingenting å kompilere og ingen ekstern kjøretid.

## Installer

```bash
pip install b4n1-audit
```

Krever Python ≥ 3.8. Den forhåndskompilerte binære filen lastes ned ved første gangs bruk (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Rask start

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` reiser `AuditError` (med binærens stderr) når prosessen avsluttes
ikke-null. Binær oppløsningsrekkefølge: `B4N1_AUDIT_BIN` → cache / GitHub-utgivelsesnedlasting → `PATH`.

## Hva den skanner

SDK-en viser hele motoroverflaten, for eksempel:

| Verb | Hensikt |
|------|---------|
| `scan` / `json` | Katalogskanning, JSON-rapport |
| `sarif` | SARIF-utgang for CI-integrasjon |
| `cve-check` | Avhengighet CVE-sjekk mot en innebygd database |
| `secrets` | API-nøkler / tokens i filer og historikk |
| `scan-ai` | Rask injeksjon, MCP og repo-forgiftningskontroller |
| `memory` | Minnesikkerhetsproblemer (lekkasjer, UB, overløp) |
| `semgrep` | Fast-path regel motor |
| `report` | Selvstendig HTML-rapport |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Tillatelse

Distribuert under Business Source License 1.1 (BUSL-1.1) pluss en EULA for
motoren binær. Kildekoden er proprietær.
