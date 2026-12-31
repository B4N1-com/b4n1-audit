<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

सुरक्षा आणि कोड-गुणवत्ता स्कॅनर — एक मूळ कोर, पायथन, JavaScript, Java, C#, Ruby, PHP आणि Go साठी पातळ रॅपर.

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

> **📖 संपूर्ण मॅन्युअल — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **एनपीएम मालवेअर सल्ल्याबद्दल (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** हे आहे
> **खोटे सकारात्मक**. पॅकेज एक पातळ आवरण आहे — नाही `postinstall`, येथे नेटवर्क नाही
> इन्स्टॉल वेळ — आणि बायनरीमध्ये स्कॅनर शोधण्याचे नियम असतात (SQLi/XSS/OWASP
> नमुने) ज्याने हिरीस्टिकला ट्रिप केले. तपशील, पुरावे आणि दाखल केलेले विवाद:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


साठी पायथन आवरण `b4n1-audit` इंजिन - एक सुरक्षा आणि कोड-गुणवत्ता
स्कॅनर जो एकल पूर्वसंकलित बायनरी म्हणून पाठवतो. SDK एक पातळ आवरण आहे:
प्रथम वापर केल्यावर ते गिटहब रिलीझमधून तुमच्या प्लॅटफॉर्मसाठी बायनरी डाउनलोड करते
आणि त्याचे SHA-256 सत्यापित करते. संकलित करण्यासाठी काहीही नाही आणि बाह्य रनटाइम नाही.

## स्थापित करा

```bash
pip install b4n1-audit
```

Python ≥ 3.8 आवश्यक आहे. पूर्वसंकलित बायनरी प्रथम वापरावर डाउनलोड केली जाते (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## जलद सुरुवात

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` वाढवते `AuditError` (बायनरीच्या stderr सह) जेव्हा प्रक्रिया बाहेर पडते
शून्य नसलेले बायनरी रिझोल्यूशन ऑर्डर: `B4N1_AUDIT_BIN` → कॅशे / गिटहब रिलीझ डाउनलोड → `PATH`.

## ते काय स्कॅन करते

SDK संपूर्ण इंजिन पृष्ठभाग उघड करतो, उदाहरणार्थ:

| क्रियापद | उद्देश |
|------|---------|
| `scan` / `json` | निर्देशिका स्कॅन, JSON अहवाल |
| `sarif` | CI एकत्रीकरणासाठी SARIF आउटपुट |
| `cve-check` | एम्बेडेड डेटाबेस विरुद्ध अवलंबित्व CVE तपासा |
| `secrets` | फायली आणि इतिहासातील API की / टोकन |
| `scan-ai` | त्वरित इंजेक्शन, MCP आणि रेपो-विषबाधा तपासण्या |
| `memory` | मेमरी-सुरक्षा समस्या (गळती, UB, ओव्हरफ्लो) |
| `semgrep` | जलद-मार्ग नियम इंजिन |
| `report` | स्वयंपूर्ण HTML अहवाल |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## परवाना

व्यवसाय स्रोत परवाना 1.1 (BUSL-1.1) तसेच EULA अंतर्गत वितरित
इंजिन बायनरी. स्त्रोत कोड मालकीचा आहे.
