<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Turva- ja koodikvaliteediga skanner – üks põhituum, õhukesed ümbrised Pythoni, JavaScripti, Java, C#, Ruby, PHP ja Go jaoks.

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

> **📖 Täielik kasutusjuhend — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Teave npm pahavara nõuannete kohta (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** see on
> **valepositiivne**. Pakend on õhuke ümbris — ei `postinstall`, puudub võrk aadressil
> installiaeg - ja kahendfail sisaldab skanneri tuvastamise reegleid (SQLi / XSS / OWASP
> mustrid), mis käivitasid heuristika. Üksikasjad, tõendid ja esitatud vaidlused:
> [b4n1.com/et/blogi/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Pythoni ümbris `b4n1-audit` mootor – turvalisus ja koodikvaliteet
skanner, mis tarnitakse ühe eelkompileeritud kahendfailina. SDK on õhuke ümbris:
esmakordsel kasutamisel laadib see GitHubi versioonist alla teie platvormi jaoks mõeldud binaarfaili
ja kontrollib selle SHA-256. Pole midagi kompileerida ega välist käitusaega.

## Installige

```bash
pip install b4n1-audit
```

Nõuab Pythoni versiooni ≥ 3.8. Eelkompileeritud kahendfail laaditakse alla esmakordsel kasutamisel (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Kiire algus

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` tõstab `AuditError` (koos binaarse stderr-iga), kui protsess väljub
nullist erinev. Binaarse eraldusvõime järjekord: `B4N1_AUDIT_BIN` → vahemälu / GitHubi väljalaske allalaadimine → `PATH`.

## Mida see skannib

SDK paljastab kogu mootori pinna, näiteks:

| Tegusõna | Eesmärk |
|------|---------|
| `scan` / `json` | Kataloogi skannimine, JSON-aruanne |
| `sarif` | SARIF-väljund CI integreerimiseks |
| `cve-check` | Sõltuvus-CVE kontroll manustatud andmebaasiga |
| `secrets` | API võtmed / märgid failides ja ajaloos |
| `scan-ai` | Kiire süstimine, MCP ja uuesti mürgistuse kontroll |
| `memory` | Mälu ohutuse probleemid (lekked, UB, ületäitumised) |
| `semgrep` | Kiire tee reegli mootor |
| `report` | Iseseisev HTML-aruanne |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Litsents

Levitatakse äriallika litsentsi 1.1 (BUSL-1.1) ja EULA alusel
mootori binaar. Lähtekood on varaline.
