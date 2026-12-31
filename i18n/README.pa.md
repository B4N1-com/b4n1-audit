<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

ਸੁਰੱਖਿਆ ਅਤੇ ਕੋਡ-ਗੁਣਵੱਤਾ ਸਕੈਨਰ — ਪਾਈਥਨ, JavaScript, Java, C#, Ruby, PHP ਅਤੇ Go ਲਈ ਇੱਕ ਮੂਲ ਕੋਰ, ਪਤਲੇ ਰੈਪਰ।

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

> **📖 ਪੂਰਾ ਮੈਨੂਅਲ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm ਮਾਲਵੇਅਰ ਸਲਾਹਕਾਰ ਬਾਰੇ (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ਇਹ ਇੱਕ ਹੈ
> **ਗਲਤ ਸਕਾਰਾਤਮਕ**। ਪੈਕੇਜ ਇੱਕ ਪਤਲਾ ਰੈਪਰ ਹੈ — ਨਹੀਂ `postinstall`'ਤੇ ਕੋਈ ਨੈੱਟਵਰਕ ਨਹੀਂ ਹੈ
> ਇੰਸਟਾਲ ਕਰਨ ਦਾ ਸਮਾਂ — ਅਤੇ ਬਾਈਨਰੀ ਵਿੱਚ ਸਕੈਨਰ ਖੋਜ ਨਿਯਮ ਸ਼ਾਮਲ ਹਨ (SQLi/XSS/OWASP
> ਪੈਟਰਨ) ਜੋ ਕਿ ਇੱਕ ਖੋਜੀ ਨੂੰ ਟ੍ਰਿਪ ਕੀਤਾ। ਵੇਰਵੇ, ਸਬੂਤ ਅਤੇ ਦਾਇਰ ਵਿਵਾਦ:
> [b4n1.com/en/ਬਲੌਗ/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


ਲਈ ਪਾਈਥਨ ਰੈਪਰ `b4n1-audit` ਇੰਜਣ - ਇੱਕ ਸੁਰੱਖਿਆ ਅਤੇ ਕੋਡ-ਗੁਣਵੱਤਾ
ਸਕੈਨਰ ਜੋ ਇੱਕ ਸਿੰਗਲ ਪ੍ਰੀ-ਕੰਪਾਈਲਡ ਬਾਈਨਰੀ ਵਜੋਂ ਭੇਜਦਾ ਹੈ। SDK ਇੱਕ ਪਤਲਾ ਰੈਪਰ ਹੈ:
ਪਹਿਲੀ ਵਰਤੋਂ 'ਤੇ ਇਹ GitHub ਰੀਲੀਜ਼ ਤੋਂ ਤੁਹਾਡੇ ਪਲੇਟਫਾਰਮ ਲਈ ਬਾਈਨਰੀ ਨੂੰ ਡਾਊਨਲੋਡ ਕਰਦਾ ਹੈ
ਅਤੇ ਇਸਦੇ SHA-256 ਦੀ ਪੁਸ਼ਟੀ ਕਰਦਾ ਹੈ। ਕੰਪਾਇਲ ਕਰਨ ਲਈ ਕੁਝ ਨਹੀਂ ਹੈ ਅਤੇ ਕੋਈ ਬਾਹਰੀ ਰਨਟਾਈਮ ਨਹੀਂ ਹੈ।

## ਇੰਸਟਾਲ ਕਰੋ

```bash
pip install b4n1-audit
```

Python ≥ 3.8 ਦੀ ਲੋੜ ਹੈ। ਪ੍ਰੀ-ਕੰਪਾਈਲਡ ਬਾਈਨਰੀ ਪਹਿਲੀ ਵਰਤੋਂ 'ਤੇ ਡਾਊਨਲੋਡ ਕੀਤੀ ਜਾਂਦੀ ਹੈ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)।

## ਤੇਜ਼ ਸ਼ੁਰੂਆਤ

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ਉਠਾਉਂਦਾ ਹੈ `AuditError` (ਬਾਈਨਰੀ ਦੇ stderr ਨਾਲ) ਜਦੋਂ ਪ੍ਰਕਿਰਿਆ ਬੰਦ ਹੋ ਜਾਂਦੀ ਹੈ
ਗੈਰ-ਜ਼ੀਰੋ। ਬਾਈਨਰੀ ਰੈਜ਼ੋਲਿਊਸ਼ਨ ਆਰਡਰ: `B4N1_AUDIT_BIN` → ਕੈਸ਼ / GitHub ਰੀਲੀਜ਼ ਡਾਊਨਲੋਡ → `PATH`.

## ਇਹ ਕੀ ਸਕੈਨ ਕਰਦਾ ਹੈ

SDK ਪੂਰੀ ਇੰਜਣ ਸਤ੍ਹਾ ਨੂੰ ਉਜਾਗਰ ਕਰਦਾ ਹੈ, ਉਦਾਹਰਨ ਲਈ:

| ਕਿਰਿਆ | ਉਦੇਸ਼ |
|------|---------|
| `scan` / `json` | ਡਾਇਰੈਕਟਰੀ ਸਕੈਨ, JSON ਰਿਪੋਰਟ |
| `sarif` | CI ਏਕੀਕਰਣ ਲਈ SARIF ਆਉਟਪੁੱਟ |
| `cve-check` | ਏਮਬੈਡਡ ਡੇਟਾਬੇਸ ਦੇ ਵਿਰੁੱਧ ਨਿਰਭਰਤਾ CVE ਜਾਂਚ |
| `secrets` | ਫਾਈਲਾਂ ਅਤੇ ਇਤਿਹਾਸ ਵਿੱਚ API ਕੁੰਜੀਆਂ / ਟੋਕਨ |
| `scan-ai` | ਤੁਰੰਤ ਟੀਕੇ, MCP ਅਤੇ ਰੇਪੋ-ਜ਼ਹਿਰ ਦੀ ਜਾਂਚ |
| `memory` | ਮੈਮੋਰੀ-ਸੁਰੱਖਿਆ ਮੁੱਦੇ (ਲੀਕ, UB, ਓਵਰਫਲੋਜ਼) |
| `semgrep` | ਫਾਸਟ-ਪਾਥ ਨਿਯਮ ਇੰਜਣ |
| `report` | ਸਵੈ-ਸੰਬੰਧਿਤ HTML ਰਿਪੋਰਟ |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## ਲਾਇਸੰਸ

ਵਪਾਰਕ ਸਰੋਤ ਲਾਇਸੰਸ 1.1 (BUSL-1.1) ਦੇ ਨਾਲ ਨਾਲ ਇੱਕ EULA ਦੇ ਅਧੀਨ ਵੰਡਿਆ ਗਿਆ
ਇੰਜਣ ਬਾਈਨਰੀ. ਸਰੋਤ ਕੋਡ ਮਲਕੀਅਤ ਹੈ।
