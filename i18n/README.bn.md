<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

নিরাপত্তা এবং কোড-গুণমানের স্ক্যানার — একটি নেটিভ কোর, পাইথন, জাভাস্ক্রিপ্ট, জাভা, সি#, রুবি, পিএইচপি এবং গো-এর জন্য পাতলা মোড়ক।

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

> **📖 সম্পূর্ণ ম্যানুয়াল — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **এনপিএম ম্যালওয়্যার পরামর্শ সম্পর্কে (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** এটি একটি
> **মিথ্যা ইতিবাচক**। প্যাকেজটি একটি পাতলা মোড়ক — না `postinstall`, এ কোন নেটওয়ার্ক নেই
> ইনস্টল করার সময় — এবং বাইনারিতে স্ক্যানার সনাক্তকরণের নিয়ম রয়েছে (SQLi/XSS/OWASP
> নিদর্শন) যে একটি হিউরিস্টিক tripped. বিশদ বিবরণ, প্রমাণ এবং দায়েরকৃত বিরোধ:
> [b4n1.com/en/ব্লগ/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


জন্য পাইথন মোড়ক `b4n1-audit` ইঞ্জিন - একটি নিরাপত্তা এবং কোড-গুণমান
স্ক্যানার যা একটি একক প্রি-কম্পাইল করা বাইনারি হিসাবে পাঠানো হয়। SDK হল একটি পাতলা মোড়ক:
প্রথম ব্যবহারে এটি গিটহাব রিলিজ থেকে আপনার প্ল্যাটফর্মের জন্য বাইনারি ডাউনলোড করে
এবং এর SHA-256 যাচাই করে। কম্পাইল করার মতো কিছুই নেই এবং বাহ্যিক রানটাইম নেই।

## ইনস্টল করুন

```bash
pip install b4n1-audit
```

Python ≥ 3.8 প্রয়োজন। প্রি-কম্পাইল করা বাইনারি প্রথম ব্যবহারে ডাউনলোড করা হয় (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)।

## দ্রুত শুরু

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` বাড়ায় `AuditError` (বাইনারির stderr সহ) যখন প্রক্রিয়াটি প্রস্থান করে
অ-শূন্য বাইনারি রেজোলিউশন অর্ডার: `B4N1_AUDIT_BIN` → ক্যাশে / গিটহাব রিলিজ ডাউনলোড → `PATH`.

## এটা কি স্ক্যান করে

SDK সম্পূর্ণ ইঞ্জিন পৃষ্ঠকে প্রকাশ করে, উদাহরণস্বরূপ:

| ক্রিয়া | উদ্দেশ্য |
|------|---------|
| `scan` / `json` | ডিরেক্টরি স্ক্যান, JSON রিপোর্ট |
| `sarif` | CI ইন্টিগ্রেশনের জন্য SARIF আউটপুট |
| `cve-check` | একটি এমবেডেড ডাটাবেসের বিরুদ্ধে নির্ভরতা CVE চেক করুন |
| `secrets` | ফাইল এবং ইতিহাসে API কী/টোকেন |
| `scan-ai` | প্রম্পট ইনজেকশন, MCP এবং রেপো-বিষাক্ত পরীক্ষা |
| `memory` | মেমরি-নিরাপত্তা সমস্যা (লিক, ইউবি, ওভারফ্লো) |
| `semgrep` | দ্রুত-পথের নিয়ম ইঞ্জিন |
| `report` | স্বয়ংসম্পূর্ণ HTML রিপোর্ট |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## লাইসেন্স

বিজনেস সোর্স লাইসেন্স 1.1 (BUSL-1.1) প্লাস একটি EULA এর অধীনে বিতরণ করা হয়েছে
ইঞ্জিন বাইনারি। সোর্স কোড মালিকানাধীন।
