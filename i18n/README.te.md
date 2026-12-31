<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

భద్రత మరియు కోడ్-నాణ్యత స్కానర్ — పైథాన్, జావాస్క్రిప్ట్, జావా, C#, రూబీ, PHP మరియు గో కోసం ఒక స్థానిక కోర్, సన్నని రేపర్‌లు.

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

> **📖 పూర్తి మాన్యువల్ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm మాల్వేర్ అడ్వైజరీ (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ఇది ఒక
> **తప్పుడు పాజిటివ్**. ప్యాకేజీ ఒక సన్నని రేపర్ - లేదు `postinstall`, వద్ద నెట్‌వర్క్ లేదు
> ఇన్‌స్టాల్ సమయం — మరియు బైనరీలో స్కానర్ గుర్తింపు నియమాలు ఉన్నాయి (SQLi/XSS/OWASP
> నమూనాలు) ఇది హ్యూరిస్టిక్‌ను ట్రిప్ చేసింది. వివరాలు, సాక్ష్యం మరియు దాఖలు చేసిన వివాదాలు:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


కోసం పైథాన్ రేపర్ `b4n1-audit` ఇంజిన్ - భద్రత మరియు కోడ్-నాణ్యత
స్కానర్ ఒకే ప్రీకంపైల్డ్ బైనరీగా రవాణా చేయబడుతుంది. SDK ఒక సన్నని రేపర్:
మొదటి ఉపయోగంలో ఇది GitHub విడుదల నుండి మీ ప్లాట్‌ఫారమ్ కోసం బైనరీని డౌన్‌లోడ్ చేస్తుంది
మరియు దాని SHA-256ని ధృవీకరిస్తుంది. కంపైల్ చేయడానికి ఏమీ లేదు మరియు బాహ్య రన్‌టైమ్ లేదు.

## ఇన్‌స్టాల్ చేయండి

```bash
pip install b4n1-audit
```

పైథాన్ ≥ 3.8 అవసరం. ముందుగా కంపైల్ చేయబడిన బైనరీ మొదటి ఉపయోగంలో డౌన్‌లోడ్ చేయబడింది (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## త్వరిత ప్రారంభం

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` పెంచుతుంది `AuditError` (బైనరీ యొక్క stderrతో) ప్రక్రియ నిష్క్రమించినప్పుడు
సున్నా కాని. బైనరీ రిజల్యూషన్ ఆర్డర్: `B4N1_AUDIT_BIN` → కాష్ / GitHub విడుదల డౌన్‌లోడ్ → `PATH`.

## ఇది ఏమి స్కాన్ చేస్తుంది

SDK పూర్తి ఇంజిన్ ఉపరితలాన్ని బహిర్గతం చేస్తుంది, ఉదాహరణకు:

| క్రియ | ప్రయోజనం |
|------|---------|
| `scan` / `json` | డైరెక్టరీ స్కాన్, JSON నివేదిక |
| `sarif` | CI ఇంటిగ్రేషన్ కోసం SARIF అవుట్‌పుట్ |
| `cve-check` | పొందుపరిచిన డేటాబేస్కు వ్యతిరేకంగా డిపెండెన్సీ CVE తనిఖీ |
| `secrets` | ఫైల్‌లు మరియు చరిత్రలో API కీలు / టోకెన్‌లు |
| `scan-ai` | తక్షణ ఇంజెక్షన్, MCP మరియు రెపో-పాయిజనింగ్ తనిఖీలు |
| `memory` | మెమరీ-భద్రతా సమస్యలు (లీక్‌లు, UB, ఓవర్‌ఫ్లోలు) |
| `semgrep` | ఫాస్ట్-పాత్ రూల్ ఇంజిన్ |
| `report` | స్వీయ-నియంత్రణ HTML నివేదిక |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## లైసెన్స్

బిజినెస్ సోర్స్ లైసెన్స్ 1.1 (BUSL-1.1)తో పాటు EULA కింద పంపిణీ చేయబడింది
ఇంజిన్ బైనరీ. సోర్స్ కోడ్ యాజమాన్యం.
