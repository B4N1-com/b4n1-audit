<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

સુરક્ષા અને કોડ-ગુણવત્તા સ્કેનર — એક મૂળ કોર, પાયથોન, JavaScript, Java, C#, Ruby, PHP અને Go માટે પાતળા રેપર.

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

> **📖 સંપૂર્ણ માર્ગદર્શિકા — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm મૉલવેર એડવાઇઝરી વિશે (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** તે છે
> **ખોટા હકારાત્મક**. પેકેજ એક પાતળું આવરણ છે — ના `postinstall`પર કોઈ નેટવર્ક નથી
> ઇન્સ્ટોલ સમય — અને બાઈનરી સ્કેનર શોધ નિયમો ધરાવે છે (SQLi/XSS/OWASP
> પેટર્ન) જે એક અનુમાનિતને ટ્રીપ કરે છે. વિગતો, પુરાવા અને દાખલ થયેલા વિવાદો:
> [b4n1.com/en/બ્લોગ/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


માટે પાયથોન રેપર `b4n1-audit` એન્જિન - સુરક્ષા અને કોડ-ગુણવત્તા
સ્કેનર જે સિંગલ પ્રી-કમ્પાઈલ બાઈનરી તરીકે મોકલે છે. SDK એક પાતળું આવરણ છે:
પ્રથમ ઉપયોગ પર તે GitHub રિલીઝમાંથી તમારા પ્લેટફોર્મ માટે બાઈનરી ડાઉનલોડ કરે છે
અને તેના SHA-256 ની ચકાસણી કરે છે. કમ્પાઈલ કરવા માટે કંઈ નથી અને કોઈ બાહ્ય રનટાઇમ નથી.

## ઇન્સ્ટોલ કરો

```bash
pip install b4n1-audit
```

Python ≥ 3.8 ની જરૂર છે. પ્રી-કમ્પાઈલ બાઈનરી પ્રથમ ઉપયોગ પર ડાઉનલોડ થાય છે (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## ઝડપી શરૂઆત

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ઉભા કરે છે `AuditError` (બાઈનરીના stderr સાથે) જ્યારે પ્રક્રિયા બહાર નીકળે છે
બિન-શૂન્ય. બાઈનરી રિઝોલ્યુશન ઓર્ડર: `B4N1_AUDIT_BIN` → cache / GitHub રિલીઝ ડાઉનલોડ → `PATH`.

## તે શું સ્કેન કરે છે

SDK સંપૂર્ણ એન્જિન સપાટીને ઉજાગર કરે છે, ઉદાહરણ તરીકે:

| ક્રિયાપદ | હેતુ |
|------|---------|
| `scan` / `json` | ડિરેક્ટરી સ્કેન, JSON રિપોર્ટ |
| `sarif` | CI એકીકરણ માટે SARIF આઉટપુટ |
| `cve-check` | એમ્બેડેડ ડેટાબેઝ સામે નિર્ભરતા CVE તપાસો |
| `secrets` | ફાઇલો અને ઇતિહાસમાં API કી / ટોકન્સ |
| `scan-ai` | પ્રોમ્પ્ટ ઇન્જેક્શન, MCP અને રેપો-પોઇઝનિંગ તપાસો |
| `memory` | મેમરી-સુરક્ષા સમસ્યાઓ (લીક, UB, ઓવરફ્લો) |
| `semgrep` | ફાસ્ટ-પાથ નિયમ એન્જિન |
| `report` | સ્વ-સમાયેલ HTML રિપોર્ટ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## લાઇસન્સ

બિઝનેસ સોર્સ લાઇસન્સ 1.1 (BUSL-1.1) વત્તા એક EULA હેઠળ વિતરિત
એન્જિન દ્વિસંગી. સ્ત્રોત કોડ માલિકીનો છે.
