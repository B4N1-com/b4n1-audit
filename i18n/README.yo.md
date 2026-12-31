<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Aabo ati ọlọjẹ didara koodu — ọkan abinibi mojuto, tinrin wrappers fun Python, JavaScript, Java, C #, Ruby, PHP ati Go.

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

> ** 📖 Ilana kikun - [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> ** Nipa imọran npm malware (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** o jẹ
> ** rere rere **. Awọn package ni kan tinrin wrapper - ko si `postinstall`, ko si nẹtiwọki ni
> akoko fifi sori ẹrọ - ati alakomeji ni awọn ofin wiwa ọlọjẹ (SQLi/XSS/OWASP
> ilana) ti o tripped a heuristic. Awọn alaye, ẹri ati awọn ariyanjiyan ti a fiweranṣẹ:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper fun awọn `b4n1-audit` engine - aabo ati didara koodu
scanner ti o firanṣẹ bi alakomeji ti a ṣajọ tẹlẹ. SDK jẹ apẹja tinrin:
ni akọkọ lo o ṣe igbasilẹ alakomeji fun pẹpẹ rẹ lati itusilẹ GitHub
ati ki o mọ daju awọn oniwe-SHA-256. Ko si nkankan lati ṣe akopọ ati pe ko si akoko asiko ita.

## Fi sori ẹrọ

```bash
pip install b4n1-audit
```

Nbeere Python ≥ 3.8. Alakomeji ti a ṣajọ tẹlẹ jẹ igbasilẹ ni lilo akọkọ (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Ibẹrẹ kiakia

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` gbe soke `AuditError` (pẹlu alakomeji stderr) nigbati awọn ilana jade
ti kii-odo. Ilana ipinnu alakomeji: `B4N1_AUDIT_BIN` → kaṣe / igbasilẹ itusilẹ GitHub → `PATH`.

## Ohun ti o léraléra

SDK ṣe afihan oju ẹrọ kikun, fun apẹẹrẹ:

| Ọrọ-ìse | Idi |
|------|---------|
| `scan` / `json` | Ayẹwo itọsọna, ijabọ JSON |
| `sarif` | SARIF o wu fun CI Integration |
| `cve-check` | Ayẹwo CVE igbẹkẹle lodi si ibi ipamọ data ifibọ |
| `secrets` | Awọn bọtini API / awọn ami-ami ninu awọn faili ati itan-akọọlẹ |
| `scan-ai` | Abẹrẹ kiakia, MCP ati awọn sọwedowo-majele ti repo |
| `memory` | Awọn ọran aabo-iranti (awọn n jo, UB, iṣan omi) |
| `semgrep` | Sare-ona ofin engine |
| `report` | Iroyin HTML ti ara ẹni |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Iwe-aṣẹ

Pinpin labẹ Iwe-aṣẹ Orisun Iṣowo 1.1 (BUSL-1.1) pẹlu EULA kan fun
alakomeji engine. Koodu orisun jẹ ohun-ini.
