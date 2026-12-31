<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

ម៉ាស៊ីនស្កេនសុវត្ថិភាព និងគុណភាពកូដ — ស្នូលដើមមួយ កញ្ចប់ស្តើងសម្រាប់ Python, JavaScript, Java, C#, Ruby, PHP និង Go ។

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

> **📖 សៀវភៅណែនាំពេញលេញ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> ** អំពីការណែនាំអំពីមេរោគ npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748): ** វាគឺជា
> ** វិជ្ជមានមិនពិត ** ។ កញ្ចប់​គឺ​ជា​កញ្ចប់​ស្តើង​មួយ - ទេ។ `postinstall`, គ្មានបណ្តាញនៅ
> ដំឡើងពេលវេលា — ហើយប្រព័ន្ធគោលពីរមានច្បាប់រកឃើញម៉ាស៊ីនស្កេន (SQLi/XSS/OWASP
> លំនាំ) ដែល​បាន​ធ្វើ​ឲ្យ​មាន​ការ​ជឿនលឿន។ ព័ត៌មានលម្អិត ភស្តុតាង និងវិវាទដែលបានប្តឹង៖
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper សម្រាប់ `b4n1-audit` ម៉ាស៊ីន - សុវត្ថិភាព និងគុណភាពកូដ
ម៉ាស៊ីនស្កេនដែលបញ្ជូនជាគោលពីរដែលបានចងក្រងជាមុនតែមួយ។ SDK គឺជារុំស្តើង៖
នៅពេលប្រើដំបូង វាទាញយកប្រព័ន្ធគោលពីរសម្រាប់វេទិការបស់អ្នកពីការចេញផ្សាយ GitHub
និងផ្ទៀងផ្ទាត់ SHA-256 របស់វា។ មិនមានអ្វីត្រូវចងក្រង និងគ្មានពេលដំណើរការខាងក្រៅទេ។

## ដំឡើង

```bash
pip install b4n1-audit
```

ទាមទារ Python ≥ 3.8 ។ ប្រព័ន្ធគោលពីរដែលបានចងក្រងជាមុនត្រូវបានទាញយកនៅពេលប្រើលើកដំបូង (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86) ។

## ការចាប់ផ្តើមរហ័ស

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` កើនឡើង `AuditError` (ជាមួយ stderr របស់ប្រព័ន្ធគោលពីរ) នៅពេលដំណើរការចេញ
មិនមែនសូន្យ។ លំដាប់ដំណោះស្រាយគោលពីរ៖ `B4N1_AUDIT_BIN` →ឃ្លាំងសម្ងាត់ / ការទាញយកការចេញផ្សាយ GitHub → `PATH`.

## អ្វីដែលវាស្កេន

SDK លាតត្រដាងផ្ទៃម៉ាស៊ីនពេញលេញ ឧទាហរណ៍៖

| កិរិយាស័ព្ទ | គោលបំណង |
|------|---------|
| `scan` / `json` | ការស្កេនថតឯកសារ របាយការណ៍ JSON |
| `sarif` | ទិន្នផល SARIF សម្រាប់ការរួមបញ្ចូល CI |
| `cve-check` | ភាពអាស្រ័យ CVE ពិនិត្យលើមូលដ្ឋានទិន្នន័យដែលបានបង្កប់ |
| `secrets` | API keys/tokens ក្នុងឯកសារ និងប្រវត្តិ |
| `scan-ai` | ការចាក់បញ្ចូលភ្លាមៗ MCP និងការត្រួតពិនិត្យការពុលឡើងវិញ |
| `memory` | បញ្ហាសុវត្ថិភាពនៃការចងចាំ (លេចធ្លាយ UB ហៀរទឹក) |
| `semgrep` | ម៉ាស៊ីនគ្រប់គ្រងផ្លូវលឿន |
| `report` | របាយការណ៍ HTML ដែលមានផ្ទុកដោយខ្លួនឯង។ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## អាជ្ញាប័ណ្ណ

ចែកចាយក្រោមអាជ្ញាប័ណ្ណប្រភពអាជីវកម្ម 1.1 (BUSL-1.1) បូកនឹង EULA សម្រាប់
ម៉ាស៊ីនគោលពីរ។ កូដប្រភពគឺជាកម្មសិទ្ធិ។
