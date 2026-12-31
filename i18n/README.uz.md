<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Xavfsizlik va kod sifati skaneri - Python, JavaScript, Java, C#, Ruby, PHP va Go uchun bitta mahalliy yadro, yupqa o'ramlar.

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

> **📖 Toʻliq qoʻllanma — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Npm zararli dasturlari haqida maslahat (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** bu
> **noto‘g‘ri ijobiy**. Paket nozik o'ralgan - yo'q `postinstall`, tarmoq yo'q
> o'rnatish vaqti - va ikkilik skanerni aniqlash qoidalarini o'z ichiga oladi (SQLi/XSS/OWASP
> naqshlar) evristikni qo'zg'atdi. Tafsilotlar, dalillar va berilgan nizolar:
> [b4n1.com/uz/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


uchun Python o'rami `b4n1-audit` dvigatel - xavfsizlik va kod sifati
bitta oldindan kompilyatsiya qilingan ikkilik sifatida yuboriladigan skaner. SDK yupqa o'ramdir:
birinchi foydalanishda u GitHub versiyasidan platformangiz uchun ikkilik faylni yuklab oladi
va uning SHA-256-ni tekshiradi. Kompilyatsiya qilish uchun hech narsa va tashqi ish vaqti yo'q.

## O'rnatish

```bash
pip install b4n1-audit
```

Python ≥ 3.8 talab qiladi. Oldindan kompilyatsiya qilingan ikkilik fayl birinchi foydalanishda yuklab olinadi (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Tez boshlash

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` oshiradi `AuditError` (ikkilik stderr bilan) jarayon tugaganda
nolga teng bo'lmagan. Ikkilik rezolyutsiya tartibi: `B4N1_AUDIT_BIN` → kesh / GitHub versiyasini yuklab olish → `PATH`.

## U nimani skanerlaydi

SDK dvigatelning to'liq yuzasini ochib beradi, masalan:

| fe'l | Maqsad |
|------|---------|
| `scan` / `json` | Katalogni skanerlash, JSON hisoboti |
| `sarif` | CI integratsiyasi uchun SARIF chiqishi |
| `cve-check` | O'rnatilgan ma'lumotlar bazasiga qaramlik CVE tekshiruvi |
| `secrets` | Fayllar va tarixdagi API kalitlari/tokenlari |
| `scan-ai` | Tezkor in'ektsiya, MCP va repo-zaharlanish tekshiruvlari |
| `memory` | Xotira xavfsizligi bilan bog'liq muammolar (oqish, UB, toshib ketish) |
| `semgrep` | Tez yo'l qoidalari mexanizmi |
| `report` | O'z ichiga olgan HTML hisoboti |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Litsenziya

Biznes manbasi litsenziyasi 1.1 (BUSL-1.1) va EULA asosida tarqatiladi
dvigatel ikkilik. Manba kodi xususiydir.
