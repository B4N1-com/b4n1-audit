<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

सुरक्षा और कोड-गुणवत्ता स्कैनर - एक देशी कोर, पायथन, जावास्क्रिप्ट, जावा, सी#, रूबी, पीएचपी और गो के लिए पतले रैपर।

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

> **📖 पूर्ण मैनुअल — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **एनपीएम मैलवेयर एडवाइजरी (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748) के बारे में:** यह एक है
> **गलत सकारात्मक**। पैकेज एक पतला आवरण है - नहीं `postinstall`, कोई नेटवर्क नहीं
> इंस्टॉल समय - और बाइनरी में स्कैनर डिटेक्शन नियम (SQLi/XSS/OWASP) शामिल हैं
> पैटर्न) जिसने एक अनुमान को विफल कर दिया। विवरण, साक्ष्य और दायर विवाद:
> [b4n1.com/en/ब्लॉग/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


के लिए पायथन रैपर `b4n1-audit` इंजन - एक सुरक्षा और कोड-गुणवत्ता
स्कैनर जो एकल पूर्व संकलित बाइनरी के रूप में शिप होता है। SDK एक पतला आवरण है:
पहली बार उपयोग करने पर यह GitHub रिलीज़ से आपके प्लेटफ़ॉर्म के लिए बाइनरी डाउनलोड करता है
और इसके SHA-256 को सत्यापित करता है। संकलित करने के लिए कुछ भी नहीं है और कोई बाहरी रनटाइम नहीं है।

## स्थापित करना

```bash
pip install b4n1-audit
```

पायथन की आवश्यकता है ≥ 3.8. पहले से संकलित बाइनरी को पहले उपयोग पर डाउनलोड किया जाता है (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)।

## त्वरित शुरुआत

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` उठाता `AuditError` (बाइनरी के stderr के साथ) जब प्रक्रिया समाप्त हो जाती है
शून्येतर. बाइनरी रिज़ॉल्यूशन ऑर्डर: `B4N1_AUDIT_BIN` → कैशे / GitHub रिलीज़ डाउनलोड → `PATH`.

## यह क्या स्कैन करता है

SDK संपूर्ण इंजन सतह को उजागर करता है, उदाहरण के लिए:

| क्रिया | उद्देश्य |
|------|---------|
| `scan` / `json` | निर्देशिका स्कैन, JSON रिपोर्ट |
| `sarif` | सीआई एकीकरण के लिए SARIF आउटपुट |
| `cve-check` | एम्बेडेड डेटाबेस के विरुद्ध निर्भरता सीवीई जाँच |
| `secrets` | फ़ाइलों और इतिहास में एपीआई कुंजियाँ/टोकन |
| `scan-ai` | शीघ्र इंजेक्शन, एमसीपी और रेपो-पॉइज़निंग जाँच |
| `memory` | मेमोरी-सुरक्षा समस्याएँ (लीक, यूबी, ओवरफ्लो) |
| `semgrep` | फास्ट-पाथ नियम इंजन |
| `report` | स्व-निहित HTML रिपोर्ट |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## लाइसेंस

बिजनेस सोर्स लाइसेंस 1.1 (बीयूएसएल-1.1) प्लस ईयूएलए के तहत वितरित किया गया
इंजन बाइनरी. स्रोत कोड मालिकाना है.
