<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Безбедност и скенер за квалитет на код - едно природно јадро, тенки обвивки за Python, JavaScript, Java, C#, Ruby, PHP и Go.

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

> **📖 Целосен прирачник — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **За советот за малициозен софтвер npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** тоа е
> **лажно позитивно**. Пакетот е тенка обвивка - не `postinstall`, нема мрежа на
> време на инсталирање — и бинарното содржи правила за откривање скенер (SQLi/XSS/OWASP
> шаблони) што исфрли хеуристика. Детали, докази и поднесените спорови:
> [b4n1.com/ен/блог/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Пајтон обвивка за `b4n1-audit` мотор - квалитет на безбедност и код
скенер што се испорачува како единечен претходно компајлиран бинар. SDK е тенка обвивка:
при првата употреба го презема бинарното за вашата платформа од изданието на GitHub
и го потврдува неговиот SHA-256. Нема што да се компајлира и нема надворешно траење.

## Инсталирајте

```bash
pip install b4n1-audit
```

Потребен е Python ≥ 3.8. Прекомпајлираниот бинарен систем се презема при првата употреба (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Брз почеток

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` покренува `AuditError` (со stderr на бинарната) кога процесот ќе излезе
не-нула. Редоследот на бинарна резолуција: `B4N1_AUDIT_BIN` → кеш / преземање на издавање на GitHub → `PATH`.

## Она што го скенира

SDK ја изложува целата површина на моторот, на пример:

| Глагол | Цел |
|------|---------|
| `scan` / `json` | Скенирање директориум, извештај за JSON |
| `sarif` | Излез SARIF за CI интеграција |
| `cve-check` | Проверка на CVE на зависност од вградена база на податоци |
| `secrets` | API клучеви / токени во датотеки и историја |
| `scan-ai` | Проверки за брзо инјектирање, MCP и репо-труење |
| `memory` | Проблеми со безбедноста на меморијата (протекување, UB, прелевање) |
| `semgrep` | Мотор со правило за брза патека |
| `report` | Самостоен HTML извештај |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лиценца

Дистрибуиран под лиценцата за бизнис извор 1.1 (BUSL-1.1) плус EULA за
бинарниот мотор. Изворниот код е комерцијален.
