<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Nyocha nchekwa na koodu - otu isi ala, ihe mkpuchi dị mkpa maka Python, JavaScript, Java, C #, Ruby, PHP na Go.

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

> **📖 Akwụkwọ ntuziaka zuru oke - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> ** Banyere ndụmọdụ npm malware (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ọ bụ
> ** ihe ziri ezi ụgha **. Ihe ngwugwu bụ ihe mkpuchi dị mkpa - mba `postinstall`, enweghị netwọk na
> tinye oge - na ọnụọgụ abụọ nwere iwu nchọpụta nyocha (SQLi/XSS/OWASP
> ụkpụrụ) nke mere ka ọ dị elu. Nkọwa, ihe akaebe na esemokwu etinyere:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper maka `b4n1-audit` engine - a nche na koodu-mma
nyocha nke na-ebuga dị ka otu ọnụọgụ abụọ ekpokọtara. SDK bụ ihe mkpuchi dị mkpa:
na nke mbụ, ọ na-ebudata ọnụọgụ abụọ maka ikpo okwu gị site na ntọhapụ GitHub
ma nyochaa SHA-256 ya. Ọ dịghị ihe na-achịkọta na ọ dịghị mpụga runtime.

## Wụnye

```bash
pip install b4n1-audit
```

Python chọrọ ≥ 3.8. A na-ebudata ọnụọgụ abụọ agbakwunyere na ojiji mbụ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Mmalite ngwa ngwa

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` na-ebuli elu `AuditError` (ya na ọnụọgụ abụọ's stderr) mgbe usoro apụ
na-abụghị efu. Usoro mkpebi ọnụọgụ abụọ: `B4N1_AUDIT_BIN` → cache / nbudata nbudata GitHub → `PATH`.

## Ihe ọ na-enyocha

SDK na-ekpughe elu igwe zuru oke, dịka ọmụmaatụ:

| Ngwaa | Ebumnuche |
|------|---------|
| `scan` / `json` | Nyocha ndekọ aha, akụkọ JSON |
| `sarif` | Mmepụta SARIF maka ntinye CI |
| `cve-check` | Nyochaa ndabere CVE megide nchekwa data agbakwunyere |
| `secrets` | Igodo API / akara n'ime faịlụ na akụkọ ihe mere eme |
| `scan-ai` | Ịgba ogwu ngwa ngwa, MCP na ndenye nsi |
| `memory` | Nsogbu nchekwa-nchekwa (ntupu, UB, njupụta) |
| `semgrep` | Njin iwu ụzọ ngwa ngwa |
| `report` | Akụkọ HTML nwere onwe ya |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Ikikere

Kesara n'okpuru ikikere Isi mmalite azụmahịa 1.1 (BUSL-1.1) gbakwunyere EULA maka
ọnụọgụ abụọ nke engine. Koodu isi mmalite bụ nke nwe ya.
