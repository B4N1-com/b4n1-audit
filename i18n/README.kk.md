<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Қауіпсіздік және код сапасы сканері — Python, JavaScript, Java, C#, Ruby, PHP және Go үшін бір өзек, жұқа қаптамалар.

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

> **📖 Толық нұсқаулық — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Npm зиянды бағдарламалық қамтамасыз ету кеңесі туралы (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** бұл
> **жалған оң**. Қаптама жұқа қаптама болып табылады - жоқ `postinstall`, желі жоқ
> орнату уақыты — және екілік файлда сканерді анықтау ережелері бар (SQLi/XSS/OWASP
> үлгілер) эвристиканы тоқтатты. Мәліметтер, дәлелдер және берілген даулар:
> [b4n1.com/kz/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


үшін Python қаптамасы `b4n1-audit` қозғалтқыш — қауіпсіздік және код сапасы
бір алдын ала құрастырылған екілік ретінде жіберілетін сканер. SDK жұқа қаптама болып табылады:
бірінші пайдаланған кезде ол GitHub шығарылымынан платформаңызға арналған екілік файлды жүктейді
және оның SHA-256-ны тексереді. Құрастыру үшін ештеңе жоқ және сыртқы жұмыс уақыты жоқ.

## Орнату

```bash
pip install b4n1-audit
```

Python ≥ 3.8 талап етеді. Алдын ала құрастырылған екілік файл бірінші пайдаланғанда жүктеледі (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Жылдам бастау

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` көтереді `AuditError` (екілік stderr көмегімен) процесс шыққанда
нөл емес. Екілік ажыратымдылық тәртібі: `B4N1_AUDIT_BIN` → кэш / GitHub шығарылымын жүктеп алу → `PATH`.

## Ол не сканерлейді

SDK қозғалтқыштың толық бетін көрсетеді, мысалы:

| Етістік | Мақсат |
|------|---------|
| `scan` / `json` | Каталогты сканерлеу, JSON есебі |
| `sarif` | CI интеграциясы үшін SARIF шығысы |
| `cve-check` | Кірістірілген дерекқорға қатысты CVE тәуелділігін тексеру |
| `secrets` | Файлдардағы және тарихтағы API кілттері / таңбалауыштары |
| `scan-ai` | Жедел инъекция, MCP және репо-улау тексерулері |
| `memory` | Жад қауіпсіздігі мәселелері (ағып кету, UB, толып кету) |
| `semgrep` | Жылдам жүру ережесінің қозғалтқышы |
| `report` | Өзіндік HTML есебі |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Лицензия

Бизнес көзі лицензиясы 1.1 (BUSL-1.1) және EULA бойынша таратылады.
қозғалтқыш екілік. Бастапқы код меншікті болып табылады.
