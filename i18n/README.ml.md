<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

സുരക്ഷയും കോഡ് നിലവാരമുള്ള സ്കാനറും - ഒരു നേറ്റീവ് കോർ, പൈത്തൺ, ജാവാസ്ക്രിപ്റ്റ്, ജാവ, സി#, റൂബി, പിഎച്ച്പി, ഗോ എന്നിവയ്ക്കുള്ള നേർത്ത റാപ്പറുകൾ.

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

> **📖 മുഴുവൻ മാനുവൽ - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm ക്ഷുദ്രവെയർ ഉപദേശത്തെ കുറിച്ച് (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ഇത് ഒരു
> **തെറ്റായ പോസിറ്റീവ്**. പാക്കേജ് ഒരു നേർത്ത റാപ്പർ ആണ് - ഇല്ല `postinstall`, എന്നതിൽ നെറ്റ്‌വർക്ക് ഇല്ല
> ഇൻസ്റ്റാൾ സമയം — ബൈനറിയിൽ സ്കാനർ കണ്ടെത്തൽ നിയമങ്ങൾ അടങ്ങിയിരിക്കുന്നു (SQLi/XSS/OWASP
> പാറ്റേണുകൾ) ഒരു ഹ്യൂറിസ്റ്റിക് ട്രിപ്പ്. വിശദാംശങ്ങളും തെളിവുകളും ഫയൽ ചെയ്ത തർക്കങ്ങളും:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


അതിനുള്ള പൈത്തൺ റാപ്പർ `b4n1-audit` എഞ്ചിൻ - ഒരു സുരക്ഷയും കോഡ് നിലവാരവും
ഒറ്റ പ്രീ-കംപൈൽഡ് ബൈനറിയായി അയയ്ക്കുന്ന സ്കാനർ. SDK ഒരു നേർത്ത റാപ്പറാണ്:
ആദ്യ ഉപയോഗത്തിൽ അത് GitHub റിലീസിൽ നിന്ന് നിങ്ങളുടെ പ്ലാറ്റ്‌ഫോമിനായി ബൈനറി ഡൗൺലോഡ് ചെയ്യുന്നു
അതിൻ്റെ SHA-256 സ്ഥിരീകരിക്കുകയും ചെയ്യുന്നു. കംപൈൽ ചെയ്യാൻ ഒന്നുമില്ല കൂടാതെ ബാഹ്യ റൺടൈമും ഇല്ല.

## ഇൻസ്റ്റാൾ ചെയ്യുക

```bash
pip install b4n1-audit
```

പൈത്തൺ ≥ 3.8 ആവശ്യമാണ്. പ്രീകംപൈൽ ചെയ്ത ബൈനറി ആദ്യ ഉപയോഗത്തിൽ ഡൗൺലോഡ് ചെയ്യപ്പെടും (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## പെട്ടെന്നുള്ള തുടക്കം

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ഉയർത്തുന്നു `AuditError` (ബൈനറിയുടെ stderr ഉപയോഗിച്ച്) പ്രക്രിയ പുറത്തുകടക്കുമ്പോൾ
പൂജ്യമല്ലാത്തത്. ബൈനറി റെസലൂഷൻ ക്രമം: `B4N1_AUDIT_BIN` → കാഷെ / GitHub റിലീസ് ഡൗൺലോഡ് → `PATH`.

## ഇത് എന്താണ് സ്കാൻ ചെയ്യുന്നത്

SDK പൂർണ്ണ എഞ്ചിൻ ഉപരിതലം തുറന്നുകാട്ടുന്നു, ഉദാഹരണത്തിന്:

| ക്രിയ | ഉദ്ദേശ്യം |
|------|---------|
| `scan` / `json` | ഡയറക്ടറി സ്കാൻ, JSON റിപ്പോർട്ട് |
| `sarif` | CI സംയോജനത്തിനായുള്ള SARIF ഔട്ട്പുട്ട് |
| `cve-check` | ഒരു ഉൾച്ചേർത്ത ഡാറ്റാബേസിനെതിരായ ആശ്രിതത്വ CVE പരിശോധന |
| `secrets` | ഫയലുകളിലും ചരിത്രത്തിലും API കീകൾ / ടോക്കണുകൾ |
| `scan-ai` | പെട്ടെന്നുള്ള കുത്തിവയ്പ്പ്, എംസിപി, റിപ്പോ-വിഷ പരിശോധനകൾ |
| `memory` | മെമ്മറി-സുരക്ഷാ പ്രശ്നങ്ങൾ (ലീക്കുകൾ, യുബി, ഓവർഫ്ലോകൾ) |
| `semgrep` | ഫാസ്റ്റ്-പാത്ത് റൂൾ എഞ്ചിൻ |
| `report` | സ്വയം ഉൾക്കൊള്ളുന്ന HTML റിപ്പോർട്ട് |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## ലൈസൻസ്

ബിസിനസ് സോഴ്സ് ലൈസൻസ് 1.1 (BUSL-1.1) കൂടാതെ ഒരു EULA പ്രകാരം വിതരണം ചെയ്തു
എഞ്ചിൻ ബൈനറി. സോഴ്സ് കോഡ് കുത്തകയാണ്.
