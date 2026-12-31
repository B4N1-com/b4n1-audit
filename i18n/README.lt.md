<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Saugos ir kodo kokybės skaitytuvas – vienas vietinis branduolys, ploni įvyniojimai, skirti Python, JavaScript, Java, C#, Ruby, PHP ir Go.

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

> **📖 Visas vadovas — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Apie npm įspėjimą dėl kenkėjiškų programų (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** tai yra
> **klaidingai teigiamas**. Pakuotė yra plona įvynioklis - ne `postinstall`, nėra tinklo
> diegimo laikas – dvejetainiame faile yra skaitytuvo aptikimo taisyklės (SQLi/XSS/OWASP
> modeliai), kurie suveikė euristiką. Išsami informacija, įrodymai ir pareikšti ginčai:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python įvynioklis, skirtas `b4n1-audit` variklis – saugumas ir kodo kokybė
skaitytuvas, kuris pristatomas kaip vienas iš anksto sukompiliuotas dvejetainis failas. SDK yra plonas apvalkalas:
pirmą kartą naudojant, jis atsisiunčia jūsų platformos dvejetainį failą iš „GitHub“ leidimo
ir patikrina jo SHA-256. Nėra ką kompiliuoti ir nėra išorinio vykdymo laiko.

## Įdiegti

```bash
pip install b4n1-audit
```

Reikia Python ≥ 3.8. Iš anksto sukompiliuotas dvejetainis failas atsisiunčiamas pirmą kartą naudojant (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Greita pradžia

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` kelia `AuditError` (su dvejetainiu stderr), kai procesas baigiamas
ne nulis. Dvejetainės skyros tvarka: `B4N1_AUDIT_BIN` → talpykla / GitHub leidimo atsisiuntimas → `PATH`.

## Ką nuskaito

SDK atskleidžia visą variklio paviršių, pavyzdžiui:

| Veiksmažodis | Tikslas |
|------|---------|
| `scan` / `json` | Katalogų nuskaitymas, JSON ataskaita |
| `sarif` | SARIF išvestis CI integravimui |
| `cve-check` | Priklausomybės CVE patikrinimas pagal įterptąją duomenų bazę |
| `secrets` | API raktai / prieigos raktai failuose ir istorijoje |
| `scan-ai` | Greitas injekcijos, MCP ir pakartotinio apsinuodijimo patikrinimas |
| `memory` | Atminties saugos problemos (nutekėjimai, UB, perpildymai) |
| `semgrep` | Greito kelio taisyklių variklis |
| `report` | Savarankiška HTML ataskaita |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licencija

Platinama pagal verslo šaltinio licenciją 1.1 (BUSL-1.1) ir EULA
variklio dvejetainis. Šaltinio kodas yra patentuotas.
