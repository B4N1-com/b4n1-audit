<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Անվտանգության և կոդի որակի սկաներ՝ մեկ բնիկ միջուկ, բարակ փաթաթիչներ Python-ի, JavaScript-ի, Java-ի, C#-ի, Ruby-ի, PHP-ի և Go-ի համար:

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

> **📖 Ամբողջական ձեռնարկ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm չարամիտ ծրագրի մասին խորհրդատվական (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** դա
> **կեղծ դրական**: Փաթեթը բարակ փաթաթան է՝ ոչ `postinstall`, ցանց չկա
> տեղադրման ժամանակը, և երկուականը պարունակում է սկաների հայտնաբերման կանոններ (SQLi/XSS/OWASP
> օրինաչափություններ), որոնք անջատել են էվրիստիկա: Մանրամասները, ապացույցները և ներկայացված վեճերը.
> [b4n1.com/հմ/բլոգ/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python փաթաթան համար `b4n1-audit` շարժիչ - անվտանգության և ծածկագրի որակ
սկաներ, որը առաքվում է որպես մեկ նախապես կազմված երկուական: SDK-ն բարակ փաթաթված է.
առաջին օգտագործման դեպքում այն ​​ներբեռնում է ձեր հարթակի երկուական տարբերակը GitHub թողարկումից
և ստուգում է իր SHA-256-ը: Կազմելու բան չկա և արտաքին գործարկման ժամանակ չկա:

## Տեղադրեք

```bash
pip install b4n1-audit
```

Պահանջում է Python ≥ 3.8: Նախապես կազմված երկուականը ներբեռնվում է առաջին օգտագործման ժամանակ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86):

## Արագ մեկնարկ

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` բարձրացնում է `AuditError` (երկուականի stderr-ով), երբ գործընթացը դուրս է գալիս
ոչ զրոյական. Երկուական լուծման կարգը. `B4N1_AUDIT_BIN` → քեշ / GitHub թողարկման ներբեռնում → `PATH`.

## Այն, ինչ սկանավորում է

SDK-ն բացահայտում է շարժիչի ամբողջ մակերեսը, օրինակ՝

| Բայ | Նպատակը |
|------|---------|
| `scan` / `json` | Գրացուցակի սկանավորում, JSON հաշվետվություն |
| `sarif` | SARIF ելք CI ինտեգրման համար |
| `cve-check` | Կախվածության CVE ստուգում ներկառուցված տվյալների բազայի վրա |
| `secrets` | API ստեղներ / նշաններ ֆայլերում և պատմության մեջ |
| `scan-ai` | Արագ ներարկում, MCP և ռեպո-թունավորման ստուգումներ |
| `memory` | Հիշողության անվտանգության հետ կապված խնդիրներ (արտահոսքեր, UB, վարարումներ) |
| `semgrep` | Արագ ճանապարհի կանոնների շարժիչ |
| `report` | Ինքնամփոփ HTML հաշվետվություն |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Լիցենզիա

Բաշխված է Business Source License 1.1 (BUSL-1.1) և EULA-ի ներքո
շարժիչի երկուական. Աղբյուրի կոդը սեփականության իրավունք է:
