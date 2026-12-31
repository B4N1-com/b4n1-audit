<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

பாதுகாப்பு மற்றும் குறியீடு-தர ஸ்கேனர் - பைதான், ஜாவாஸ்கிரிப்ட், ஜாவா, சி#, ரூபி, பிஎச்பி மற்றும் கோ ஆகியவற்றிற்கான ஒரு நேட்டிவ் கோர், மெல்லிய ரேப்பர்கள்.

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

> **📖 முழு கையேடு - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm மால்வேர் ஆலோசனை (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** இது ஒரு
> **தவறான நேர்மறை**. தொகுப்பு ஒரு மெல்லிய ரேப்பர் - இல்லை `postinstall`, இல் நெட்வொர்க் இல்லை
> நிறுவும் நேரம் — மற்றும் பைனரியில் ஸ்கேனர் கண்டறிதல் விதிகள் உள்ளன (SQLi/XSS/OWASP
> வடிவங்கள்) ஒரு ஹூரிஸ்டிக் தடங்கல். விவரங்கள், சான்றுகள் மற்றும் தாக்கல் செய்யப்பட்ட தகராறுகள்:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


பைதான் ரேப்பர் `b4n1-audit` இயந்திரம் - ஒரு பாதுகாப்பு மற்றும் குறியீடு-தரம்
ஒற்றை முன்தொகுக்கப்பட்ட பைனரியாக அனுப்பப்படும் ஸ்கேனர். SDK ஒரு மெல்லிய ரேப்பர்:
முதல் பயன்பாட்டில் அது உங்கள் இயங்குதளத்திற்கான பைனரியை GitHub வெளியீட்டிலிருந்து பதிவிறக்குகிறது
மற்றும் அதன் SHA-256 ஐச் சரிபார்க்கிறது. தொகுக்க எதுவும் இல்லை மற்றும் வெளிப்புற இயக்க நேரம் இல்லை.

## நிறுவவும்

```bash
pip install b4n1-audit
```

பைதான் ≥ 3.8 தேவைப்படுகிறது. முன்தொகுக்கப்பட்ட பைனரி முதல் பயன்பாட்டில் பதிவிறக்கம் செய்யப்படுகிறது (லினக்ஸ் x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## விரைவான தொடக்கம்

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` எழுப்புகிறது `AuditError` (பைனரியின் stderr உடன்) செயல்முறை வெளியேறும் போது
பூஜ்யம் அல்லாத. பைனரி தெளிவுத்திறன் வரிசை: `B4N1_AUDIT_BIN` → கேச் / கிட்ஹப் வெளியீடு பதிவிறக்கம் → `PATH`.

## அது என்ன ஸ்கேன் செய்கிறது

SDK முழு இயந்திர மேற்பரப்பையும் வெளிப்படுத்துகிறது, எடுத்துக்காட்டாக:

| வினைச்சொல் | நோக்கம் |
|------|---------|
| `scan` / `json` | அடைவு ஸ்கேன், JSON அறிக்கை |
| `sarif` | CI ஒருங்கிணைப்புக்கான SARIF வெளியீடு |
| `cve-check` | உட்பொதிக்கப்பட்ட தரவுத்தளத்திற்கு எதிராக சார்பு CVE சோதனை |
| `secrets` | கோப்புகள் மற்றும் வரலாற்றில் API விசைகள் / டோக்கன்கள் |
| `scan-ai` | உடனடி ஊசி, MCP மற்றும் repo-நச்சு சோதனைகள் |
| `memory` | நினைவக-பாதுகாப்பு சிக்கல்கள் (கசிவுகள், UB, வழிதல்) |
| `semgrep` | வேகமான பாதை விதி இயந்திரம் |
| `report` | தன்னிறைவான HTML அறிக்கை |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## உரிமம்

வணிக மூல உரிமம் 1.1 (BUSL-1.1) மற்றும் EULA இன் கீழ் விநியோகிக்கப்பட்டது
இயந்திர பைனரி. மூல குறியீடு தனியுரிமமானது.
