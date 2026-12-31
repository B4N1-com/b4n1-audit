<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Drošības un koda kvalitātes skeneris — viens iekšējais kodols, plāni Python, JavaScript, Java, C#, Ruby, PHP un Go iesaiņojumi.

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

> **📖 Pilna rokasgrāmata — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Par npm brīdinājumu par ļaunprātīgu programmatūru (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** tas ir
> **viltus pozitīvs**. Iepakojums ir plāns iesaiņojums - nē `postinstall`, nav tīkla pie
> instalēšanas laiks — un binārais fails satur skenera noteikšanas noteikumus (SQLi/XSS/OWASP
> modeļi), kas bloķēja heiristiku. Sīkāka informācija, pierādījumi un iesniegtie strīdi:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python iesaiņojums `b4n1-audit` dzinējs — drošība un koda kvalitāte
skeneris, kas tiek piegādāts kā viens iepriekš kompilēts binārs. SDK ir plāns iesaiņojums:
Pirmajā lietošanas reizē tas lejupielādē jūsu platformas bināro failu no GitHub laidiena
un pārbauda tā SHA-256. Nav ko kompilēt un nav ārēja izpildlaika.

## Instalējiet

```bash
pip install b4n1-audit
```

Nepieciešams Python ≥ 3.8. Iepriekš kompilētais binārs tiek lejupielādēts pirmajā lietošanas reizē (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Ātrs sākums

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` paaugstina `AuditError` (ar binārā stderr), kad process iziet
kas nav nulle. Binārā izšķirtspēja: `B4N1_AUDIT_BIN` → kešatmiņa / GitHub laidiena lejupielāde → `PATH`.

## Ko tas skenē

SDK parāda visu dzinēja virsmu, piemēram:

| Darbības vārds | Mērķis |
|------|---------|
| `scan` / `json` | Direktoriju skenēšana, JSON pārskats |
| `sarif` | SARIF izvade CI integrācijai |
| `cve-check` | Atkarības CVE pārbaude pret iegulto datu bāzi |
| `secrets` | API atslēgas / marķieri failos un vēsturē |
| `scan-ai` | Ātra injekcija, MCP un atkārtotas saindēšanās pārbaudes |
| `memory` | Atmiņas drošības problēmas (noplūdes, UB, pārpildes) |
| `semgrep` | Ātrā ceļa noteikumu dzinējs |
| `report` | Pašpietiekams HTML pārskats |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licence

Izplatīts saskaņā ar biznesa avota licenci 1.1 (BUSL-1.1) un EULA
dzinēja binārais. Avota kods ir patentēts.
