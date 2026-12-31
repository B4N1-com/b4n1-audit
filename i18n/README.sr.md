<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Скенер безбедности и квалитета кода — једно матично језгро, танки омоти за Питхон, ЈаваСцрипт, Јава, Ц#, Руби, ПХП и Го.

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

> **📖 Комплетан приручник — [b4n1-com.гитхуб.ио/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **О упозорењима за нпм малвер (ГХСА-84кф-82к2-м8г6 · ОСВ МАЛ-2026-21748):** то је
> **лажно позитиван**. Паковање је танак омотач — не `postinstall`, нема мреже на
> време инсталације — и бинарни фајл садржи правила за откривање скенера (СКЛи/КССС/ОВАСП
> обрасци) који су ометали хеуристику. Детаљи, докази и поднети спорови:
> [b4n1.com/ср/блог/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Питхон омотач за `b4n1-audit` мотор — сигурност и квалитет кода
скенер који се испоручује као један унапред компајлирани бинарни фајл. СДК је танак омот:
при првој употреби преузима бинарни фајл за вашу платформу из ГитХуб издања
and verifies its SHA-256. Нема шта да се компајлира и нема спољашњег времена извршавања.

## Инсталирај

```bash
pip install b4n1-audit
```

Захтева Питхон ≥ 3.8. Унапред компајлирани бинарни фајл се преузима при првој употреби (Линук к86_64/арм64/к86, мацОС к86_64/арм64, Виндовс к86_64/к86).

## Брзи почетак

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` подиже `AuditError` (са бинарним стдерр) када процес изађе
не-нула. Редослед бинарне резолуције: `B4N1_AUDIT_BIN` → кеш / ГитХуб издање преузимање → `PATH`.

## Шта скенира

СДК открива целу површину мотора, на пример:

| Глагол | Сврха |
|------|---------|
| `scan` / `json` | Скенирање директоријума, ЈСОН извештај |
| `sarif` | САРИФ излаз за ЦИ интеграцију |
| `cve-check` | ЦВЕ провера зависности у односу на уграђену базу података |
| `secrets` | АПИ кључеви / токени у датотекама и историји |
| `scan-ai` | Промптне провере убризгавања, МЦП и репо-тровања |
| `memory` | Проблеми са безбедношћу меморије (цурење, УБ, преливи) |
| `semgrep` | Мотор правила брзе путање |
| `report` | Самостални ХТМЛ извештај |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лиценца

Дистрибуирано под лиценцом Бусинесс Соурце 1.1 (БУСЛ-1.1) плус ЕУЛА за
бинарни мотор. Изворни код је власнички.
