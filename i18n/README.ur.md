<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

سیکورٹی اور کوڈ کوالٹی سکینر — ایک مقامی کور، پتلی ریپرز از Python، JavaScript، Java، C#، Ruby، PHP اور Go۔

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

> **📖 مکمل دستی — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm میلویئر ایڈوائزری کے بارے میں (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** یہ ایک ہے
> **غلط مثبت**۔ پیکج ایک پتلی ریپر ہے — نہیں۔ `postinstall`پر کوئی نیٹ ورک نہیں ہے۔
> انسٹال کرنے کا وقت — اور بائنری میں سکینر کا پتہ لگانے کے قواعد شامل ہیں (SQLi/XSS/OWASP
> پیٹرن) جس نے ہورسٹک کو ٹرپ کیا۔ تفصیلات، شواہد اور دائر تنازعات:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


کے لیے ازگر کا ریپر `b4n1-audit` انجن - ایک سیکورٹی اور کوڈ کا معیار
سکینر جو ایک پہلے سے مرتب شدہ بائنری کے طور پر بھیجتا ہے۔ SDK ایک پتلا ریپر ہے:
پہلے استعمال پر یہ GitHub ریلیز سے آپ کے پلیٹ فارم کے لیے بائنری ڈاؤن لوڈ کرتا ہے۔
اور اس کے SHA-256 کی تصدیق کرتا ہے۔ مرتب کرنے کے لیے کچھ نہیں ہے اور کوئی بیرونی رن ٹائم نہیں ہے۔

## انسٹال کریں۔

```bash
pip install b4n1-audit
```

Python ≥ 3.8 کی ضرورت ہے۔ پہلے سے مرتب شدہ بائنری پہلے استعمال پر ڈاؤن لوڈ کی جاتی ہے (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)۔

## فوری آغاز

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` اٹھاتا ہے `AuditError` (بائنری کے stderr کے ساتھ) جب عمل ختم ہوجاتا ہے۔
غیر صفر بائنری ریزولوشن آرڈر: `B4N1_AUDIT_BIN` → کیشے / گٹ ہب ریلیز ڈاؤن لوڈ → `PATH`.

## یہ کیا اسکین کرتا ہے۔

SDK انجن کی مکمل سطح کو ظاہر کرتا ہے، مثال کے طور پر:

| فعل | مقصد |
|------|---------|
| `scan` / `json` | ڈائرکٹری اسکین، JSON رپورٹ |
| `sarif` | CI انضمام کے لیے SARIF آؤٹ پٹ |
| `cve-check` | ایمبیڈڈ ڈیٹا بیس کے خلاف انحصار CVE چیک کریں۔ |
| `secrets` | فائلوں اور تاریخ میں API کیز / ٹوکن |
| `scan-ai` | فوری انجیکشن، MCP اور ریپو پوائزننگ چیک |
| `memory` | یادداشت کی حفاظت کے مسائل (لیک، یو بی، اوور فلو) |
| `semgrep` | فاسٹ پاتھ رول انجن |
| `report` | خود پر مشتمل HTML رپورٹ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## لائسنس

بزنس سورس لائسنس 1.1 (BUSL-1.1) کے علاوہ EULA کے تحت تقسیم کیا گیا
انجن بائنری. ماخذ کوڈ ملکیتی ہے۔
