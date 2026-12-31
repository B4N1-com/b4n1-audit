<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

सुरक्षा र कोड-गुणस्तर स्क्यानर - एक नेटिभ कोर, पाइथन, JavaScript, Java, C#, Ruby, PHP र Go को लागि पातलो र्यापर।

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

> **📖 पूर्ण म्यानुअल — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm मालवेयर सल्लाहकारको बारेमा (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** यो हो
> **झूटा सकारात्मक**। प्याकेज पातलो र्यापर हो - होइन `postinstall`, मा कुनै नेटवर्क छैन
> स्थापना समय — र बाइनरीमा स्क्यानर पत्ता लगाउने नियमहरू छन् (SQLi/XSS/OWASP
> ढाँचाहरू) जसले एक अनुमानित ट्रिप गर्यो। विवरण, प्रमाण र दायर विवादहरू:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/)।


को लागि पाइथन र्यापर `b4n1-audit` इन्जिन - एक सुरक्षा र कोड गुणस्तर
एकल पूर्वकम्पाइल गरिएको बाइनरीको रूपमा पठाउने स्क्यानर। SDK पातलो र्यापर हो:
पहिलो प्रयोगमा यसले GitHub रिलीजबाट तपाइँको प्लेटफर्मको लागि बाइनरी डाउनलोड गर्दछ
र यसको SHA-256 प्रमाणित गर्दछ। त्यहाँ कम्पाइल गर्न केहि छैन र कुनै बाह्य रनटाइम छैन।

## स्थापना गर्नुहोस्

```bash
pip install b4n1-audit
```

पाइथन ≥ ३.८ आवश्यक छ। पूर्वकम्पाइल गरिएको बाइनरी पहिलो प्रयोगमा डाउनलोड हुन्छ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)।

## द्रुत सुरुवात

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` उठाउँछ `AuditError` (बाइनरीको stderr सँग) जब प्रक्रिया बाहिर निस्कन्छ
गैर शून्य। बाइनरी रिजोलुसन क्रम: `B4N1_AUDIT_BIN` → क्यास / GitHub रिलीज डाउनलोड → `PATH`।

## यसले के स्क्यान गर्छ

SDK ले इन्जिनको पूर्ण सतहलाई उजागर गर्छ, उदाहरणका लागि:

| क्रिया | उद्देश्य |
|------|---------|
| `scan` / `json` | डाइरेक्टरी स्क्यान, JSON रिपोर्ट |
| `sarif` | CI एकीकरणको लागि SARIF आउटपुट |
| `cve-check` | एम्बेडेड डाटाबेस विरुद्ध निर्भरता CVE जाँच |
| `secrets` | फाइल र इतिहासमा API कुञ्जीहरू / टोकनहरू |
| `scan-ai` | तत्काल इंजेक्शन, MCP र रेपो-विषाक्त जाँचहरू |
| `memory` | मेमोरी-सुरक्षा समस्याहरू (लीक, UB, ओभरफ्लो) |
| `semgrep` | द्रुत मार्ग नियम इन्जिन |
| `report` | आत्म-निहित HTML रिपोर्ट |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## इजाजतपत्र

व्यापार स्रोत इजाजतपत्र 1.1 (BUSL-1.1) प्लस एक EULA अन्तर्गत वितरित
इन्जिन बाइनरी। स्रोत कोड स्वामित्व छ।
