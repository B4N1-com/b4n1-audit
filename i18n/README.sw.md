<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Kichanganuzi cha usalama na ubora wa msimbo - msingi mmoja asilia, kanga nyembamba za Python, JavaScript, Java, C#, Ruby, PHP na Go.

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

> **📖 Mwongozo kamili — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Kuhusu ushauri wa programu hasidi ya npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ni
> **chanya ya uwongo**. Kifurushi ni kitambaa nyembamba - hapana `postinstall`, hakuna mtandao
> muda wa kusakinisha — na jozi ina sheria za ugunduzi wa skana (SQLi/XSS/OWASP
> mifumo) ambayo ilikwaza heuristic. Maelezo, ushahidi na mabishano yaliyowasilishwa:
> [b4n1.com/sw/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Karatasi ya Python kwa `b4n1-audit` injini - usalama na ubora wa kanuni
kichanganuzi ambacho husafirishwa kama jozi moja iliyokusanywa mapema. SDK ni kanga nyembamba:
kwa matumizi ya kwanza hupakua jozi ya jukwaa lako kutoka kwa toleo la GitHub
na inathibitisha SHA-256 yake. Hakuna kitu cha kukusanya na hakuna wakati wa kukimbia wa nje.

## Sakinisha

```bash
pip install b4n1-audit
```

Inahitaji Chatu ≥ 3.8. Nambari iliyokusanywa mapema inapakuliwa kwa matumizi ya kwanza (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Kuanza haraka

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` huinua `AuditError` (na binary's stderr) mchakato unapotoka
isiyo ya sifuri. Agizo la azimio la binary: `B4N1_AUDIT_BIN` → kache / upakuaji wa kutolewa kwa GitHub → `PATH`.

## Inachanganua nini

SDK inafichua uso kamili wa injini, kwa mfano:

| Kitenzi | Kusudi |
|------|---------|
| `scan` / `json` | Uchanganuzi wa saraka, ripoti ya JSON |
| `sarif` | Pato la SARIF kwa ujumuishaji wa CI |
| `cve-check` | Angalia CVE ya utegemezi dhidi ya hifadhidata iliyopachikwa |
| `secrets` | Vifunguo / ishara za API kwenye faili na historia |
| `scan-ai` | Sindano ya haraka, MCP na hundi ya repo-sumu |
| `memory` | Masuala ya usalama wa kumbukumbu (uvujaji, UB, kufurika) |
| `semgrep` | Injini ya sheria ya njia ya haraka |
| `report` | Ripoti ya HTML inayojitosheleza |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Leseni

Inasambazwa chini ya Leseni ya Chanzo cha Biashara 1.1 (BUSL-1.1) pamoja na EULA ya
binary ya injini. Msimbo wa chanzo ni wa umiliki.
