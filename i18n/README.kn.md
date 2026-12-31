<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

ಭದ್ರತೆ ಮತ್ತು ಕೋಡ್-ಗುಣಮಟ್ಟದ ಸ್ಕ್ಯಾನರ್ - ಪೈಥಾನ್, ಜಾವಾಸ್ಕ್ರಿಪ್ಟ್, ಜಾವಾ, ಸಿ#, ರೂಬಿ, ಪಿಎಚ್ಪಿ ಮತ್ತು ಗೋಗಾಗಿ ಒಂದು ಸ್ಥಳೀಯ ಕೋರ್, ತೆಳುವಾದ ಹೊದಿಕೆಗಳು.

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

> **📖 ಪೂರ್ಣ ಕೈಪಿಡಿ - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm ಮಾಲ್‌ವೇರ್ ಸಲಹಾ ಕುರಿತು (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ಇದು ಒಂದು
> ** ತಪ್ಪು ಧನಾತ್ಮಕ **. ಪ್ಯಾಕೇಜ್ ತೆಳುವಾದ ಹೊದಿಕೆಯಾಗಿದೆ - ಇಲ್ಲ `postinstall`, ನಲ್ಲಿ ನೆಟ್‌ವರ್ಕ್ ಇಲ್ಲ
> ಸ್ಥಾಪಿಸುವ ಸಮಯ - ಮತ್ತು ಬೈನರಿಯು ಸ್ಕ್ಯಾನರ್ ಪತ್ತೆ ನಿಯಮಗಳನ್ನು ಒಳಗೊಂಡಿದೆ (SQLi/XSS/OWASP
> ಮಾದರಿಗಳು) ಒಂದು ಹ್ಯೂರಿಸ್ಟಿಕ್ ಅನ್ನು ಮುಗ್ಗರಿಸುತ್ತವೆ. ವಿವರಗಳು, ಸಾಕ್ಷ್ಯಗಳು ಮತ್ತು ಸಲ್ಲಿಸಿದ ವಿವಾದಗಳು:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


ಗಾಗಿ ಪೈಥಾನ್ ಹೊದಿಕೆ `b4n1-audit` ಎಂಜಿನ್ - ಭದ್ರತೆ ಮತ್ತು ಕೋಡ್-ಗುಣಮಟ್ಟ
ಸ್ಕ್ಯಾನರ್ ಒಂದೇ ಪ್ರಿಕಂಪೈಲ್ಡ್ ಬೈನರಿಯಾಗಿ ರವಾನಿಸುತ್ತದೆ. SDK ತೆಳುವಾದ ಹೊದಿಕೆಯಾಗಿದೆ:
ಮೊದಲ ಬಳಕೆಯಲ್ಲಿ ಅದು ನಿಮ್ಮ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್‌ಗಾಗಿ ಬೈನರಿಯನ್ನು GitHub ಬಿಡುಗಡೆಯಿಂದ ಡೌನ್‌ಲೋಡ್ ಮಾಡುತ್ತದೆ
ಮತ್ತು ಅದರ SHA-256 ಅನ್ನು ಪರಿಶೀಲಿಸುತ್ತದೆ. ಕಂಪೈಲ್ ಮಾಡಲು ಏನೂ ಇಲ್ಲ ಮತ್ತು ಬಾಹ್ಯ ರನ್ಟೈಮ್ ಇಲ್ಲ.

## ಸ್ಥಾಪಿಸಿ

```bash
pip install b4n1-audit
```

ಪೈಥಾನ್ ≥ 3.8 ಅಗತ್ಯವಿದೆ. ಪೂರ್ವಸಂಯೋಜಿತ ಬೈನರಿಯನ್ನು ಮೊದಲ ಬಳಕೆಯಲ್ಲಿ ಡೌನ್‌ಲೋಡ್ ಮಾಡಲಾಗಿದೆ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## ತ್ವರಿತ ಆರಂಭ

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ಹುಟ್ಟುಹಾಕುತ್ತದೆ `AuditError` (ದ್ವಿಮಾನದ stderr ನೊಂದಿಗೆ) ಪ್ರಕ್ರಿಯೆಯು ನಿರ್ಗಮಿಸಿದಾಗ
ಶೂನ್ಯವಲ್ಲದ. ಬೈನರಿ ರೆಸಲ್ಯೂಶನ್ ಕ್ರಮ: `B4N1_AUDIT_BIN` → ಸಂಗ್ರಹ / GitHub ಬಿಡುಗಡೆ ಡೌನ್‌ಲೋಡ್ → `PATH`.

## ಅದು ಏನು ಸ್ಕ್ಯಾನ್ ಮಾಡುತ್ತದೆ

SDK ಪೂರ್ಣ ಎಂಜಿನ್ ಮೇಲ್ಮೈಯನ್ನು ಬಹಿರಂಗಪಡಿಸುತ್ತದೆ, ಉದಾಹರಣೆಗೆ:

| ಕ್ರಿಯಾಪದ | ಉದ್ದೇಶ |
|------|---------|
| `scan` / `json` | ಡೈರೆಕ್ಟರಿ ಸ್ಕ್ಯಾನ್, JSON ವರದಿ |
| `sarif` | CI ಏಕೀಕರಣಕ್ಕಾಗಿ SARIF ಔಟ್‌ಪುಟ್ |
| `cve-check` | ಎಂಬೆಡೆಡ್ ಡೇಟಾಬೇಸ್ ವಿರುದ್ಧ ಅವಲಂಬನೆ CVE ಚೆಕ್ |
| `secrets` | ಫೈಲ್‌ಗಳು ಮತ್ತು ಇತಿಹಾಸದಲ್ಲಿ API ಕೀಗಳು / ಟೋಕನ್‌ಗಳು |
| `scan-ai` | ಪ್ರಾಂಪ್ಟ್ ಇಂಜೆಕ್ಷನ್, ಎಂಸಿಪಿ ಮತ್ತು ರೆಪೊ-ಪಾಯ್ಸನಿಂಗ್ ತಪಾಸಣೆ |
| `memory` | ಮೆಮೊರಿ-ಸುರಕ್ಷತಾ ಸಮಸ್ಯೆಗಳು (ಸೋರಿಕೆಗಳು, UB, ಓವರ್‌ಫ್ಲೋಗಳು) |
| `semgrep` | ಫಾಸ್ಟ್-ಪಾತ್ ರೂಲ್ ಎಂಜಿನ್ |
| `report` | ಸ್ವಯಂ-ಒಳಗೊಂಡಿರುವ HTML ವರದಿ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## ಪರವಾನಗಿ

ವ್ಯಾಪಾರ ಮೂಲ ಪರವಾನಗಿ 1.1 (BUSL-1.1) ಜೊತೆಗೆ EULA ಅಡಿಯಲ್ಲಿ ವಿತರಿಸಲಾಗಿದೆ
ಎಂಜಿನ್ ಬೈನರಿ. ಮೂಲ ಕೋಡ್ ಸ್ವಾಮ್ಯವಾಗಿದೆ.
