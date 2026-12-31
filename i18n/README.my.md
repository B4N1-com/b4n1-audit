<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

လုံခြုံရေးနှင့် ကုဒ်အရည်အသွေးစကင်နာ — မူရင်း core တစ်ခု၊ Python၊ JavaScript၊ Java၊ C#၊ Ruby၊ PHP နှင့် Go အတွက် ပါးလွှာသော ထုပ်ပိုးမှုများ။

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

> **📖 လက်စွဲအပြည့်အစုံ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> ** npm malware အကြံပေးချက် (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ၎င်းသည်
> **false positive**။ အထုပ်သည် ပါးလွှာသော ထုပ်ပိုးခြင်းဖြစ်သည် — မဟုတ်ပါ။ `postinstall`ကွန်ရက်မရှိ၊
> ထည့်သွင်းချိန် — နှင့် binary တွင် စကင်နာရှာဖွေခြင်းစည်းမျဉ်းများ (SQLi/XSS/OWASP
> ပုံစံများ) သည် အယူဝါဒကို ခလုတ်တိုက်သွားသည် ။ အသေးစိတ်၊ အထောက်အထားများနှင့် တိုင်ကြားထားသော အငြင်းပွားမှုများ-
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper အတွက် `b4n1-audit` အင်ဂျင် — လုံခြုံရေးနှင့် ကုဒ်အရည်အသွေး
တစ်ခုတည်းသော precompiled binary အဖြစ်ပေးပို့သောစကင်နာ။ SDK သည် ပါးလွှာသော ထုပ်ပိုးမှုတစ်ခုဖြစ်သည်။
ပထမဆုံးအသုံးပြုပါက GitHub မှ သင့်ပလပ်ဖောင်းအတွက် binary ကို ဒေါင်းလုဒ်လုပ်ပါ။
၎င်း၏ SHA-256 ကို စစ်ဆေးသည်။ compile လုပ်ရန်ဘာမျှ နှင့် ပြင်ပ runtime မရှိပါ။

## တပ်ဆင်ပါ။

```bash
pip install b4n1-audit
```

Python ≥ 3.8 လိုအပ်သည်။ ကြိုတင်စုစည်းထားသော ဒွိစုံကို ပထမဆုံးအသုံးပြုမှုတွင် (Linux x86_64/arm64/x86၊ macOS x86_64/arm64၊ Windows x86_64/x86) တွင် ဒေါင်းလုဒ်လုပ်ထားသည်။

## အမြန်စတင်ပါ။

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` တိုးသည် `AuditError` လုပ်ငန်းစဉ်ထွက်သည့်အခါ (binary's stderr နှင့်)
သုညမဟုတ်သော။ Binary ဖြေရှင်းမှု အမှာစာ- `B4N1_AUDIT_BIN` → ကက်ရှ်/ GitHub ကို ဒေါင်းလုဒ်လုပ်ရန် → `PATH`.

## အဲဒါကို scan ဖတ်ပါ။

SDK သည် အင်ဂျင်မျက်နှာပြင် အပြည့်အစုံကို ထုတ်ဖော်ပြသသည်၊ ဥပမာ-

| ကြိယာ | ရည်ရွယ်ချက် |
|------|---------|
| `scan` / `json` | လမ်းညွှန်စကင်န်၊ JSON အစီရင်ခံစာ |
| `sarif` | CI ပေါင်းစည်းမှုအတွက် SARIF အထွက် |
| `cve-check` | မှီခိုမှု CVE သည် ထည့်သွင်းထားသော ဒေတာဘေ့စ်ကို စစ်ဆေးသည်။ |
| `secrets` | ဖိုင်များနှင့် မှတ်တမ်းရှိ API သော့များ/တိုကင်များ |
| `scan-ai` | ချက်ခြင်းထိုးခြင်း၊ MCP နှင့် repo-အဆိပ်သင့်ခြင်းစစ်ဆေးမှုများ |
| `memory` | Memory-Safety ပြဿနာများ (ယိုစိမ့်ခြင်း၊ UB၊ လျှံထွက်ခြင်း) |
| `semgrep` | အမြန်လမ်းစည်းကမ်းအင်ဂျင် |
| `report` | ကိုယ်တိုင်ပါရှိသော HTML အစီရင်ခံစာ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## လိုင်စင်

Business Source License 1.1 (BUSL-1.1) နှင့် EULA တို့အတွက် ဖြန့်ဝေထားသည်။
အင်ဂျင် binary ။ အရင်းအမြစ်ကုဒ်သည် မူပိုင်ခွင့်ဖြစ်သည်။
