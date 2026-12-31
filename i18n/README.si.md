<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

ආරක්ෂාව සහ කේත-ගුණාත්මක ස්කෑනරය - Python, JavaScript, Java, C#, Ruby, PHP සහ Go සඳහා එක් ස්වදේශීය හරයක්, තුනී දවටන.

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

> **📖 සම්පූර්ණ අත්පොත - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm අනිෂ්ට මෘදුකාංග උපදේශනය ගැන (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** එය
> **අසත්‍ය ධනාත්මක**. පැකේජය තුනී පටලයක් - නැත `postinstall`, දී ජාලයක් නැත
> ස්ථාපන කාලය - සහ ද්විමය ස්කෑනර් හඳුනාගැනීමේ රීති අඩංගු වේ (SQLi/XSS/OWASP
> රටා) එය හූරිස්ටික් අවුල් විය. විස්තර, සාක්ෂි සහ ගොනු කළ ආරවුල්:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


සඳහා පයිතන් එතුම `b4n1-audit` එන්ජිම - ආරක්ෂාව සහ කේත-ගුණාත්මකභාවය
තනි පූර්ව සම්පාදනය කරන ලද ද්විමය ලෙස නැව්ගත කරන ස්කෑනරය. SDK යනු තුනී එතුමකි:
පළමු භාවිතයේදී එය GitHub නිකුතුවෙන් ඔබගේ වේදිකාව සඳහා ද්විමය බාගත කරයි
සහ එහි SHA-256 සත්‍යාපනය කරයි. සම්පාදනය කිරීමට කිසිවක් නොමැති අතර බාහිර ධාවන කාලයක් නොමැත.

## ස්ථාපනය කරන්න

```bash
pip install b4n1-audit
```

Python ≥ 3.8 අවශ්‍යයි. පෙර සම්පාදනය කරන ලද ද්විමය පළමු භාවිතයේදී බාගත කර ඇත (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## ඉක්මන් ආරම්භය

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` මතු කරයි `AuditError` (ද්විමය ගේ stderr සමඟ) ක්‍රියාවලිය පිටවන විට
ශුන්ය නොවන. ද්විමය විභේදන අනුපිළිවෙල: `B4N1_AUDIT_BIN` → හැඹිලි / GitHub නිකුතුව බාගැනීම → `PATH`.

## එය ස්කෑන් කරන දේ

SDK සම්පූර්ණ එන්ජිම මතුපිට නිරාවරණය කරයි, උදාහරණයක් ලෙස:

| ක්‍රියා පදය | අරමුණ |
|------|---------|
| `scan` / `json` | නාමාවලි ස්කෑන්, JSON වාර්තාව |
| `sarif` | CI ඒකාබද්ධ කිරීම සඳහා SARIF ප්රතිදානය |
| `cve-check` | කාවැද්දූ දත්ත සමුදායකට එරෙහිව යැපුම් CVE පරීක්ෂාව |
| `secrets` | ගොනු සහ ඉතිහාසයේ API යතුරු / ටෝකන |
| `scan-ai` | ඉක්මන් එන්නත් කිරීම, MCP සහ repo-poisoning චෙක්පත් |
| `memory` | මතක-ආරක්ෂිත ගැටළු (කාන්දු, UB, පිටාර ගැලීම්) |
| `semgrep` | වේගවත් මාර්ග රීති එන්ජිම |
| `report` | ස්වයං අන්තර්ගත HTML වාර්තාව |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## බලපත්රය

ව්‍යාපාර මූලාශ්‍ර බලපත්‍රය 1.1 (BUSL-1.1) සහ EULA යටතේ බෙදා හරිනු ලැබේ
එන්ජින් ද්විමය. මූලාශ්‍ර කේතය හිමිකාර වේ.
