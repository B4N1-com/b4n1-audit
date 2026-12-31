<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Biztonsági és kódminőségű szkenner – egy natív mag, vékony burkolatok Python, JavaScript, Java, C#, Ruby, PHP és Go számára.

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

> **📖 Teljes kézikönyv — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Az npm rosszindulatú programokkal kapcsolatos figyelmeztetésről (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ez egy
> **fals pozitív**. A csomag vékony burkolat – nem `postinstall`, nincs hálózat a címen
> telepítési idő — és a bináris fájl szkennerészlelési szabályokat tartalmaz (SQLi/XSS/OWASP
> minták), amelyek egy heurisztikát váltottak ki. Részletek, bizonyítékok és a benyújtott viták:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper a `b4n1-audit` motor – biztonsági és kódminőségű
szkenner, amely egyetlen előre lefordított binárisként érkezik. Az SDK egy vékony burkolat:
az első használatkor letölti a platform bináris fájlját a GitHub kiadásból
és ellenőrzi az SHA-256-ot. Nincs mit fordítani, és nincs külső futási környezet.

## Telepítés

```bash
pip install b4n1-audit
```

Python ≥ 3.8 szükséges. Az előre lefordított bináris fájl első használatkor letöltődik (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Gyors kezdés

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` emel `AuditError` (a bináris stderr-jével), amikor a folyamat kilép
nem nulla. Bináris felbontási sorrend: `B4N1_AUDIT_BIN` → gyorsítótár / GitHub kiadás letöltése → `PATH`.

## Mit szkennel

Az SDK a teljes motorfelületet feltárja, például:

| Ige | Cél |
|------|---------|
| `scan` / `json` | Címtár vizsgálat, JSON jelentés |
| `sarif` | SARIF kimenet a CI-integrációhoz |
| `cve-check` | A függőségi CVE ellenőrzése beágyazott adatbázissal |
| `secrets` | API kulcsok / tokenek a fájlokban és az előzményekben |
| `scan-ai` | Azonnali injekció, MCP és újramérgezési ellenőrzések |
| `memory` | Memóriabiztonsági problémák (szivárgás, UB, túlcsordulás) |
| `semgrep` | Gyors út szabálymotor |
| `report` | Önálló HTML jelentés |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Engedély

A Business Source License 1.1 (BUSL-1.1) és egy EULA alatt terjesztve
a motor bináris. A forráskód védett.
