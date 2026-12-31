<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Turvallisuus ja koodilaatuinen skanneri – yksi ydin, ohuet kääreet Pythonille, JavaScriptille, Javalle, C#:lle, Rubylle, PHP:lle ja Golle.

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

> **📖 Täydellinen käsikirja — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Tietoja npm-haittaohjelmavaroituksesta (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** se on
> **väärä positiivinen**. Pakkaus on ohut kääre - ei `postinstall`, ei verkkoa osoitteessa
> asennusaika — ja binaari sisältää skannerin tunnistussäännöt (SQLi/XSS/OWASP
> kuvioita), jotka laukaisivat heuristin. Yksityiskohdat, todisteet ja jätetyt riidat:
> [b4n1.com/en/blogi/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python-kääre `b4n1-audit` moottori – turvallisuus ja koodin laatu
skanneri, joka toimitetaan yhtenä esikäännettynä binaarina. SDK on ohut kääre:
ensimmäisellä käyttökerralla se lataa alustasi binaarin GitHub-julkaisusta
ja vahvistaa sen SHA-256. Ei ole mitään käännettävää eikä ulkoista suoritusaikaa.

## Asentaa

```bash
pip install b4n1-audit
```

Vaatii Python ≥ 3.8. Esikäännetty binaari ladataan ensimmäisellä käyttökerralla (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Pika aloitus

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` nostaa `AuditError` (binaarin stderr:n kanssa), kun prosessi loppuu
ei-nolla. Binääriresoluutiojärjestys: `B4N1_AUDIT_BIN` → välimuisti / GitHub-julkaisun lataus → `PATH`.

## Mitä se skannaa

SDK paljastaa koko moottorin pinnan, esimerkiksi:

| Verbi | Tarkoitus |
|------|---------|
| `scan` / `json` | Hakemiston tarkistus, JSON-raportti |
| `sarif` | SARIF-lähtö CI-integrointia varten |
| `cve-check` | Riippuvuuden CVE-tarkistus sulautettuun tietokantaan |
| `secrets` | API-avaimet / tunnukset tiedostoissa ja historiassa |
| `scan-ai` | Nopea injektio, MCP ja uudelleenmyrkytystarkistukset |
| `memory` | Muistin turvallisuusongelmat (vuodot, UB, ylivuoto) |
| `semgrep` | Nopean polun sääntömoottori |
| `report` | Itsenäinen HTML-raportti |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Lisenssi

Jaettu Business Source License 1.1 -lisenssillä (BUSL-1.1) sekä EULA:lla
moottorin binääri. Lähdekoodi on omaisuutta.
