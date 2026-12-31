<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Аюулгүй байдал, кодын чанартай скан хийгч — Python, JavaScript, Java, C#, Ruby, PHP болон Go-д зориулсан нэг үндсэн цөм, нимгэн боодол.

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

> **📖 Бүрэн гарын авлага — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Npm хортой програмын зөвлөмжийн тухай (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** энэ нь
> **худал эерэг**. Багц нь нимгэн боодолтой - үгүй `postinstall`, сүлжээ байхгүй
> суулгах хугацаа — мөн хоёртын файл нь сканнер илрүүлэх дүрмийг (SQLi/XSS/OWASP
> хэв маяг) нь эвристикийг алдлаа. Дэлгэрэнгүй мэдээлэл, нотлох баримт, гаргасан маргаан:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


-д зориулсан Python боодол `b4n1-audit` хөдөлгүүр - аюулгүй байдал, кодын чанар
нэг урьдчилан хөрвүүлсэн хоёртын файл хэлбэрээр илгээгддэг сканнер. SDK нь нимгэн боодол юм:
Эхний удаа ашиглахдаа GitHub хувилбараас таны платформд зориулсан хоёртын файлыг татаж авдаг
мөн SHA-256-г баталгаажуулна. Эмхэтгэх зүйл байхгүй, гадаад ажиллах хугацаа байхгүй.

## Суулгах

```bash
pip install b4n1-audit
```

Python ≥ 3.8 шаардлагатай. Урьдчилан хөрвүүлсэн хоёртын файлыг эхний хэрэглээнд татаж авдаг (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Түргэн эхлэл

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` өсгөдөг `AuditError` (хоёртын файлын stderr-тай) процесс гарах үед
тэг биш. Хоёртын нарийвчлалын дараалал: `B4N1_AUDIT_BIN` → кэш / GitHub хувилбарыг татаж авах → `PATH`.

## Энэ нь юу сканнердаж байна

SDK нь хөдөлгүүрийн бүрэн гадаргууг ил гаргадаг, жишээлбэл:

| Үйл үг | Зорилго |
|------|---------|
| `scan` / `json` | Лавлах скан, JSON тайлан |
| `sarif` | CI интеграцид зориулсан SARIF гаралт |
| `cve-check` | CVE-ийн хамаарлыг суулгагдсан мэдээллийн баазаас шалгана |
| `secrets` | Файл болон түүхэн дэх API түлхүүрүүд / токенууд |
| `scan-ai` | Шуурхай тарилга, MCP болон репо-хордлогын шалгалт |
| `memory` | Санах ойн аюулгүй байдлын асуудал (алдагдах, УБ, халих) |
| `semgrep` | Хурдан замын дүрмийн хөдөлгүүр |
| `report` | Бие даасан HTML тайлан |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лиценз

Бизнесийн эх сурвалжийн лиценз 1.1 (BUSL-1.1) болон EULA-ийн дагуу тараагдсан.
хөдөлгүүрийн хоёртын хувилбар. Эх код нь өмч юм.
