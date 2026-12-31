<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

امنیت و اسکنر با کیفیت کد - یک هسته بومی، بسته‌بندی‌های نازک برای Python، JavaScript، Java، C#، Ruby، PHP و Go.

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

> **📖 راهنمای کامل — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **درباره مشاوره بدافزار npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):**
> **مثبت کاذب**. بسته یک بسته بندی نازک است - نه `postinstall`، بدون شبکه در
> زمان نصب - و باینری حاوی قوانین تشخیص اسکنر (SQLi/XSS/OWASP
> الگوها) که یک اکتشافی را به هم زد. جزئیات، شواهد و اختلافات ثبت شده:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


بسته بندی پایتون برای `b4n1-audit` موتور - امنیت و کیفیت کد
اسکنر که به عنوان یک باینری از پیش کامپایل شده ارسال می شود. SDK یک لفاف نازک است:
در اولین استفاده، باینری را برای پلتفرم شما از نسخه GitHub دانلود می کند
و SHA-256 آن را تأیید می کند. چیزی برای کامپایل و زمان اجرا خارجی وجود ندارد.

## نصب کنید

```bash
pip install b4n1-audit
```

به پایتون ≥ 3.8 نیاز دارد. باینری از پیش کامپایل شده در اولین استفاده دانلود می شود (Linux x86_64/arm64/x86، macOS x86_64/arm64، ویندوز x86_64/x86).

## شروع سریع

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` را افزایش می دهد `AuditError` (با stderr باینری) هنگامی که فرآیند خارج می شود
غیر صفر ترتیب تفکیک دودویی: `B4N1_AUDIT_BIN` → کش / دانلود نسخه GitHub → `PATH`.

## آنچه را اسکن می کند

SDK تمام سطح موتور را در معرض دید قرار می دهد، به عنوان مثال:

| فعل | هدف |
|------|---------|
| `scan` / `json` | اسکن دایرکتوری، گزارش JSON |
| `sarif` | خروجی SARIF برای ادغام CI |
| `cve-check` | بررسی وابستگی CVE در برابر یک پایگاه داده تعبیه شده |
| `secrets` | کلیدها / نشانه های API در پرونده ها و تاریخچه |
| `scan-ai` | بررسی سریع تزریق، MCP و مسمومیت مخزن |
| `memory` | مشکلات ایمنی حافظه (نشت، UB، سرریز) |
| `semgrep` | موتور قانون مسیر سریع |
| `report` | گزارش خود شامل HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## مجوز

تحت مجوز منبع کسب و کار 1.1 (BUSL-1.1) به اضافه یک EULA برای
باینری موتور کد منبع اختصاصی است.
