<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Сканер бяспекі і якасці кода — адно ўласнае ядро, тонкія абалонкі для Python, JavaScript, Java, C#, Ruby, PHP і Go.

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

> **📖 Поўнае кіраўніцтва — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Аб рэкамендацыі npm па шкоднасных праграмах (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** гэта
> **ілжывададатны**. Пакет тонкая абгортка — не `postinstall`, няма сеткі ў
> час усталёўкі — і двайковы файл змяшчае правілы выяўлення сканэра (SQLi/XSS/OWASP
> шаблоны), што спрацавала эўрыстыка. Рэквізіты, доказы і заяўленыя спрэчкі:
> [b4n1.com/en/блог/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python абгортка для `b4n1-audit` рухавічок — бяспеку і якасць кода
сканер, які пастаўляецца ў выглядзе аднаго папярэдне скампіляванага двайковага файла. SDK - гэта тонкая абгортка:
пры першым выкарыстанні ён спампоўвае двайковы файл для вашай платформы з выпуску GitHub
і правярае яго SHA-256. Няма чаго кампіляваць і вонкавага асяроддзя выканання.

## Усталяваць

```bash
pip install b4n1-audit
```

Патрабуецца Python ≥ 3.8. Папярэдне скампіляваны двайковы файл спампоўваецца пры першым выкарыстанні (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Хуткі старт

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` падымае `AuditError` (з stderr двайковага файла), калі працэс завяршаецца
ненулявы. Двайковы парадак раздзялення: `B4N1_AUDIT_BIN` → кэш / загрузка выпуску GitHub → `PATH`.

## Што ён скануе

SDK паказвае поўную паверхню рухавіка, напрыклад:

| Дзеяслоў | Прызначэнне |
|------|---------|
| `scan` / `json` | Сканаванне каталога, справаздача JSON |
| `sarif` | Вывад SARIF для інтэграцыі CI |
| `cve-check` | Праверка CVE залежнасці ад убудаванай базы дадзеных |
| `secrets` | Ключы / токены API ў файлах і гісторыі |
| `scan-ai` | Аператыўная праверка ін'екцый, MCP і атручвання |
| `memory` | Праблемы з бяспекай памяці (уцечкі, UB, перапаўненні) |
| `semgrep` | Рухавік правілаў хуткага шляху |
| `report` | Аўтаномная справаздача HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Ліцэнзія

Распаўсюджваецца ў адпаведнасці з ліцэнзіяй Business Source License 1.1 (BUSL-1.1) і EULA для
бінарны рухавік. Зыходны код з'яўляецца ўласнасцю.
