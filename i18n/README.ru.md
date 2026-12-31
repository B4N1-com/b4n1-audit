<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Сканер безопасности и качества кода — одно встроенное ядро, тонкие оболочки для Python, JavaScript, Java, C#, Ruby, PHP и Go.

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

> **📖 Полное руководство — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Информация о вредоносном ПО npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** это
> **ложноположительный**. Упаковка представляет собой тонкую обертку — нет. `postinstall`, нет сети в
> время установки — и двоичный файл содержит правила обнаружения сканера (SQLi/XSS/OWASP
> шаблоны), что нарушило эвристику. Подробности, доказательства и заявленные споры:
> [b4n1.com/ru/блог/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Обертка Python для `b4n1-audit` движок — безопасность и качество кода
сканер, который поставляется в виде одного предварительно скомпилированного двоичного файла. SDK представляет собой тонкую обертку:
при первом использовании он загружает двоичный файл для вашей платформы из выпуска GitHub.
и проверяет его SHA-256. Здесь нечего компилировать и нет внешней среды выполнения.

## Установить

```bash
pip install b4n1-audit
```

Требуется Python ≥ 3.8. Предварительно скомпилированный двоичный файл загружается при первом использовании (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Быстрый старт

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` поднимает `AuditError` (с помощью stderr двоичного файла), когда процесс завершается
ненулевой. Порядок двоичного разрешения: `B4N1_AUDIT_BIN` → кэш / загрузка релиза GitHub → `PATH`.

## Что он сканирует

SDK раскрывает всю поверхность движка, например:

| Глагол | Цель |
|------|---------|
| `scan` / `json` | Сканирование каталога, отчет JSON |
| `sarif` | Вывод SARIF для интеграции CI |
| `cve-check` | Проверка зависимостей CVE по встроенной базе данных |
| `secrets` | Ключи/токены API в файлах и истории |
| `scan-ai` | Оперативная инъекция, проверка MCP и репо-отравления |
| `memory` | Проблемы с безопасностью памяти (утечки, UB, переполнения) |
| `semgrep` | Механизм правил быстрого пути |
| `report` | Автономный HTML-отчет |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лицензия

Распространяется по лицензии Business Source License 1.1 (BUSL-1.1) плюс лицензионному соглашению для
бинарный двигатель. Исходный код является собственностью.
