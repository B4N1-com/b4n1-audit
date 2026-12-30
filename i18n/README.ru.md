<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Сканер безопасности и качества кода — одно собственное ядро, тонкие оболочки для Python, JavaScript, Java, C#, Ruby, PHP и Go.

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](../LICENSE)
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

> **Об уведомлении о вредоносном ПО в npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** это
> **ложное срабатывание**. Пакет — тонкая обёртка: без `postinstall`, без сети во время
> установки, а бинарный файл содержит правила обнаружения сканера (шаблоны SQLi/XSS/OWASP),
> сработавшие по эвристике. Подробности, доказательства и поданные споры:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python обертка для `b4n1-audit` движок — безопасность и качество кода
сканер, который поставляется в виде одного предварительно скомпилированного двоичного файла.  SDK представляет собой тонкую обертку:
при первом использовании он загружает двоичный файл для вашей платформы с  GitHub выпускать
и проверяет его SHA-256. Здесь нечего компилировать и нет внешней среды выполнения.

## Установить

```bash
pip install b4n1-audit
```

Требует Python ≥ 3.8. Предварительно скомпилированный двоичный файл загружается при первом использовании (Linux х86_64/арм64/х86, macOS х86_64/арм64, Windows x86_64/x86).

## Быстрый старт

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` поднимает `AuditError` (с помощью stderr двоичного файла), когда процесс завершается
ненулевой. Порядок двоичного разрешения: `B4N1_AUDIT_BIN` → кэш / GitHub скачать релиз → `PATH`.

## Что он сканирует

 SDK обнажает всю поверхность двигателя, например:

| Глагол | Цель |
|------|---------|
| `scan` / `json` | сканирование каталогов, JSON отчет |
| `sarif` | Вывод SARIF для интеграции CI |
| `cve-check` | Проверка зависимостей CVE по встроенной базе данных |
| `secrets` | API ключи/токены в файлах и истории |
| `scan-ai` | Оперативная инъекция, MCP и проверки на отравление репо |
| `memory` | Проблемы с безопасностью памяти (утечки, UB, переполнения) |
| `semgrep` | Механизм правил быстрого пути |
| `report` | Автономный HTML-отчет |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лицензия

Распространяется по лицензии Business Source License 1.1 (BUSL-1.1) плюс EULA для
бинарный двигатель. Исходный код является собственностью.
