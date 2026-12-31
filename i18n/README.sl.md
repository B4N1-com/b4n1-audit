<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Pregledovalnik varnosti in kakovosti kode — eno izvorno jedro, tanki ovoji za Python, JavaScript, Java, C#, Ruby, PHP in Go.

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

> **📖 Celoten priročnik — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **O nasvetu npm o zlonamerni programski opremi (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** je
> **lažno pozitivno**. Paket je tanek ovoj — št `postinstall`, ni omrežja na
> čas namestitve — in binarno vsebuje pravila za zaznavanje skenerja (SQLi/XSS/OWASP
> vzorci), ki so sprožili hevristiko. Podrobnosti, dokazi in vloženi spori:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python ovoj za `b4n1-audit` motor — varnost in kakovost kode
optični bralnik, ki je dobavljen kot ena vnaprej prevedena dvojiška datoteka. SDK je tanek ovoj:
ob prvi uporabi prenese binarno datoteko za vašo platformo iz izdaje GitHub
in preveri svoj SHA-256. Ničesar ni za prevajanje in zunanjega izvajalnega okolja.

## Namestite

```bash
pip install b4n1-audit
```

Zahteva Python ≥ 3.8. Vnaprej prevedena binarna datoteka se prenese ob prvi uporabi (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Hitri začetek

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` dviguje `AuditError` (z binarnim stderr), ko se proces konča
različen od nič. Vrstni red binarne ločljivosti: `B4N1_AUDIT_BIN` → predpomnilnik / prenos izdaje GitHub → `PATH`.

## Kaj skenira

SDK izpostavi celotno površino motorja, na primer:

| Glagol | Namen |
|------|---------|
| `scan` / `json` | Pregled imenika, poročilo JSON |
| `sarif` | Izhod SARIF za integracijo CI |
| `cve-check` | Preverjanje odvisnosti CVE glede na vdelano bazo podatkov |
| `secrets` | API ključi/žetoni v datotekah in zgodovini |
| `scan-ai` | Hitro vbrizgavanje, MCP in pregledi zastrupitve |
| `memory` | Težave z varnostjo pomnilnika (puščanje, UB, prelivanje) |
| `semgrep` | Motor pravil hitre poti |
| `report` | Samostojno poročilo HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenca

Distribuirano pod licenco Business Source License 1.1 (BUSL-1.1) in EULA za
binarni motor. Izvorna koda je zaščitena.
