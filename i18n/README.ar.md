<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

ماسح ضوئي للأمان وجودة التعليمات البرمجية - نواة أصلية واحدة، وأغلفة رفيعة لـ Python, JavaScript, Java, C#, Ruby, PHP و Go.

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

> **📖 الدليل كاملاً — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **حول تنبيه البرمجيات الخبيثة في npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** هو
> **إنذار كاذب**. الحزمة غلاف رقيق — بدون `postinstall`، بدون شبكة أثناء التثبيت — والملف
> الثُّنائي يحتوي على قواعد كشف الماسح (أنماط SQLi/XSS/OWASP) التي فعّلت heuristic. التفاصيل والأدلة والنزاعات المقدمة:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python المجمع ل `b4n1-audit` المحرك - أمان وجودة التعليمات البرمجية
الماسح الضوئي الذي يأتي كملف ثنائي واحد مترجم مسبقًا. ال SDK عبارة عن غلاف رقيق:
عند الاستخدام لأول مرة، يقوم بتنزيل الملف الثنائي لنظامك الأساسي من ملف GitHub يطلق
والتحقق منها SHA-256. لا يوجد شيء لتجميعه ولا يوجد وقت تشغيل خارجي.

## ثَبَّتَ

```bash
pip install b4n1-audit
```

يتطلب Python ≥ 3.8. يتم تنزيل الملف الثنائي المترجم مسبقًا عند الاستخدام الأول (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## بداية سريعة

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` يثير `AuditError` (مع stderr الثنائي) عند خروج العملية
غير الصفر. ترتيب القرار الثنائي: `B4N1_AUDIT_BIN` → ذاكرة التخزين المؤقت / GitHub تنزيل الإصدار → `PATH`.

## ما يمسح

ال SDK يعرض سطح المحرك بالكامل، على سبيل المثال:

| فعل | غاية |
|------|---------|
| `scan` / `json` | مسح الدليل, JSON تقرير |
| `sarif` | إخراج SARIF لتكامل CI |
| `cve-check` | التحقق من التبعية CVE مقابل قاعدة بيانات مضمنة |
| `secrets` | API المفاتيح / الرموز المميزة في الملفات والتاريخ |
| `scan-ai` | الحقن الفوري MCP وفحوصات إعادة التسمم |
| `memory` | مشكلات تتعلق بسلامة الذاكرة (التسريبات، UB، الفيضانات) |
| `semgrep` | محرك قاعدة المسار السريع |
| `report` | تقرير HTML قائم بذاته |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## رخصة

يتم توزيعها بموجب ترخيص مصدر الأعمال 1.1 (BUSL-1.1) بالإضافة إلى EULA ل
المحرك الثنائي. كود المصدر هو الملكية.
