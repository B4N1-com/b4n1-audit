<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Коопсуздук жана код сапаты сканери — Python, JavaScript, Java, C#, Ruby, PHP жана Go үчүн бир түпкү өзөк, жука орогучтар.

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

> **📖 Толук колдонмо — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Npm кесепеттүү программалык камсыздоо кеңеши жөнүндө (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** бул
> **жалган оң**. Пакет жука орогуч - жок `postinstall`, тармак жок
> орнотуу убактысы - жана бинардык сканерди аныктоо эрежелерин камтыйт (SQLi/XSS/OWASP
> калыптар) эвристикага учурап калган. Чоо-жайы, далилдери жана келтирилген талаштар:
> [b4n1.com/ky/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


үчүн Python орогуч `b4n1-audit` кыймылдаткыч — коопсуздук жана код-сапат
бирдиктүү алдын ала түзүлгөн экилик катары жөнөтүүчү сканер. SDK жука орогуч болуп саналат:
биринчи колдонууда ал GitHub релизинен платформаңыз үчүн бинардык файлды жүктөйт
жана анын SHA-256 текшерет. Компиляциялоо үчүн эч нерсе жок жана тышкы иштөө убактысы жок.

## Орнотуу

```bash
pip install b4n1-audit
```

Python ≥ 3.8 талап кылынат. Алдын ала компиляцияланган бинардык биринчи колдонууда жүктөлүп алынат (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Тез баштоо

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` көтөрөт `AuditError` (бинардык stderr менен) процесс чыкканда
нөл эмес. Бинардык резолюция тартиби: `B4N1_AUDIT_BIN` → кэш / GitHub чыгарууну жүктөө → `PATH`.

## Эмне сканерлейт

SDK кыймылдаткычтын толук бетин ачып берет, мисалы:

| этиш | Максат |
|------|---------|
| `scan` / `json` | Каталог скандоо, JSON отчету |
| `sarif` | CI интеграциясы үчүн SARIF чыгаруу |
| `cve-check` | Көз карандылык CVE камтылган маалымат базасына каршы текшерүү |
| `secrets` | Файлдардагы жана тарыхтагы API ачкычтары / энбелгилери |
| `scan-ai` | Ыкчам инъекция, MCP жана репо-ууланууну текшерүү |
| `memory` | Эстутум-коопсуздук маселелери (агып кетүү, UB, толуп кетүү) |
| `semgrep` | Ыкчам жол эрежесинин кыймылдаткычы |
| `report` | Өз алдынча HTML отчету |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лицензия

Business Source License 1.1 (BUSL-1.1) жана EULA боюнча таратылган
кыймылдаткыч бинардык. Булак коду менчик болуп саналат.
