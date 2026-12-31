<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Сканери бехатарӣ ва сифати код - як ядрои аслӣ, парпечҳои борик барои Python, JavaScript, Java, C#, Ruby, PHP ва Go.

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

> **📖 Дастури пурра — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Дар бораи машварати нармафзори зараровар npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** он аст
> ** мусбати бардурӯғ**. Маҷмӯа як бастаи борик аст - нест `postinstall`, шабака нест
> вақти насб - ва бинарӣ дорои қоидаҳои муайянкунии сканер (SQLi/XSS/OWASP
> намунаҳо), ки эвристикаро пеш гирифтанд. Тафсилот, далелҳо ва баҳсҳои пешниҳодшуда:
> [b4n1.com/tg/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Сарпӯши Python барои `b4n1-audit` мотор — бехатарй ва код-сифат
сканер, ки ҳамчун бинарии ягонаи пешакӣ тартибдодашуда фиристода мешавад. SDK як бастаи борик аст:
ҳангоми истифодаи аввал он бинариро барои платформаи шумо аз версияи GitHub зеркашӣ мекунад
ва SHA-256-и онро тафтиш мекунад. Ҳеҷ чиз барои тартиб додан ва вақти кории беруна вуҷуд надорад.

## Насб кунед

```bash
pip install b4n1-audit
```

Python ≥ 3.8-ро талаб мекунад. Бинарии пешакӣ тартибдодашуда ҳангоми истифодаи аввал бор карда мешавад (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Оғози зуд

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` баланд мебардорад `AuditError` (бо stderr дуӣ) вақте ки раванд хориҷ мешавад
ғайри сифр. Тартиби ҳалли дуӣ: `B4N1_AUDIT_BIN` → кэш / зеркашӣ GitHub озод → `PATH`.

## Он чиро скан мекунад

SDK сатҳи пурраи муҳаррикро фош мекунад, масалан:

| Феъл | Мақсад |
|------|---------|
| `scan` / `json` | Сканкунии директория, гузориши JSON |
| `sarif` | Натиҷаи SARIF барои ҳамгироии CI |
| `cve-check` | Санҷиши вобастагии CVE аз пойгоҳи додаҳои дарунсохт |
| `secrets` | Калидҳои API / аломатҳо дар файлҳо ва таърих |
| `scan-ai` | Тазриқи саривақтӣ, MCP ва санҷишҳои репо-заҳролудшавӣ |
| `memory` | Масъалаҳои бехатарии хотира (ихроҷ, UB, обхезӣ) |
| `semgrep` | Муҳаррики қоидаи роҳи зуд |
| `report` | Ҳисоботи мустақили HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Иҷозатнома

Дар доираи Литсензияи манбаи тиҷорат 1.1 (BUSL-1.1) ва инчунин EULA барои
бинарии муҳаррик. Рамзи манбаъ моликият аст.
