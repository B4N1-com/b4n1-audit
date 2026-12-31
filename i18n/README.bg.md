<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Скенер за сигурност и качество на кода — едно собствено ядро, тънки обвивки за Python, JavaScript, Java, C#, Ruby, PHP и Go.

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

> **📖 Пълно ръководство — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Относно съвета за npm злонамерен софтуер (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** това е
> **фалшиво положително**. Опаковката е тънка обвивка — не `postinstall`, няма мрежа в
> време за инсталиране — и двоичният файл съдържа правила за откриване на скенер (SQLi/XSS/OWASP
> шаблони), които задействаха евристика. Подробности, доказателства и заведените оспорвания:
> [b4n1.com/bg/блог/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python обвивка за `b4n1-audit` двигател — сигурност и качество на кода
скенер, който се доставя като единичен предварително компилиран двоичен файл. SDK е тънка обвивка:
при първо използване той изтегля двоичния файл за вашата платформа от версията на GitHub
и проверява своя SHA-256. Няма нищо за компилиране и външно време за изпълнение.

## Инсталирайте

```bash
pip install b4n1-audit
```

Изисква Python ≥ 3.8. Предварително компилираният двоичен файл се изтегля при първо използване (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Бърз старт

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` повдига `AuditError` (със stderr на двоичния файл), когато процесът излезе
ненулев. Ред на двоично разделяне: `B4N1_AUDIT_BIN` → кеш / изтегляне на версия на GitHub → `PATH`.

## Какво сканира

SDK разкрива цялата повърхност на двигателя, например:

| Глагол | Цел |
|------|---------|
| `scan` / `json` | Сканиране на директория, JSON отчет |
| `sarif` | SARIF изход за CI интеграция |
| `cve-check` | CVE проверка на зависимост спрямо вградена база данни |
| `secrets` | API ключове/токени във файлове и история |
| `scan-ai` | Бързо инжектиране, MCP и проверки за повторно отравяне |
| `memory` | Проблеми с безопасността на паметта (течове, UB, препълване) |
| `semgrep` | Машина за правила за бърз път |
| `report` | Самостоятелен HTML отчет |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лиценз

Разпространява се под лиценза за бизнес източник 1.1 (BUSL-1.1) плюс EULA за
двоичният файл на двигателя. Изходният код е патентован.
