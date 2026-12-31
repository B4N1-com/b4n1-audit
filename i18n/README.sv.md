<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Säkerhets- och kodkvalitetsskanner — en inbyggd kärna, tunna omslag för Python, JavaScript, Java, C#, Ruby, PHP och Go.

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

> **📖 Fullständig manual — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Om npm skadlig programvara (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** det är en
> **falskt positivt**. Förpackningen är ett tunt omslag — nej `postinstall`, inget nätverk kl
> installationstid — och binären innehåller skannerdetekteringsregler (SQLi/XSS/OWASP
> mönster) som utlöste en heuristik. Detaljer, bevis och de inlämnade tvisterna:
> [b4n1.com/en/blogg/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python-omslag för `b4n1-audit` motor — en säkerhet och kodkvalitet
skanner som skickas som en enda förkompilerad binär. SDK är ett tunt omslag:
vid första användningen laddar den ner binären för din plattform från GitHub-versionen
och verifierar sin SHA-256. Det finns inget att kompilera och ingen extern körtid.

## Installera

```bash
pip install b4n1-audit
```

Kräver Python ≥ 3.8. Den förkompilerade binära filen laddas ner vid första användningen (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Snabbstart

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` höjer `AuditError` (med binärens stderr) när processen avslutas
icke-noll. Binär upplösningsordning: `B4N1_AUDIT_BIN` → cache / GitHub release nedladdning → `PATH`.

## Vad den skannar

SDK exponerar hela motorytan, till exempel:

| Verb | Ändamål |
|------|---------|
| `scan` / `json` | Katalogsökning, JSON-rapport |
| `sarif` | SARIF-utgång för CI-integration |
| `cve-check` | CVE-kontroll av beroende mot en inbäddad databas |
| `secrets` | API-nycklar/tokens i filer och historik |
| `scan-ai` | Snabb injektion, MCP och repo-förgiftningskontroller |
| `memory` | Minnessäkerhetsproblem (läckor, UB, översvämningar) |
| `semgrep` | Fast-path regelmotor |
| `report` | Självständig HTML-rapport |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licens

Distribueras under Business Source License 1.1 (BUSL-1.1) plus ett EULA för
motorn binär. Källkoden är proprietär.
