<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Sganiwr diogelwch ac ansawdd cod - un craidd brodorol, deunydd lapio tenau ar gyfer Python, JavaScript, Java, C#, Ruby, PHP a Go.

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

> **📖 Llawlyfr llawn — [b4n1-com.gitub.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Ynglŷn â chynghorydd malware npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** mae'n
> **cadarnhaol ffug**. Mae'r pecyn yn ddeunydd lapio tenau—na `postinstall`, dim rhwydwaith yn
> gosod amser - ac mae'r deuaidd yn cynnwys rheolau canfod sganiwr (SQLi/XSS/OWASP
> patrymau) a faglodd hewristig. Manylion, tystiolaeth a'r anghydfodau a ffeiliwyd:
> [b4n1.com/en/ blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Deunydd lapio Python ar gyfer y `b4n1-audit` injan - diogelwch ac ansawdd cod
sganiwr sy'n cael ei anfon fel un deuaidd wedi'i lunio ymlaen llaw. Mae'r SDK yn ddeunydd lapio tenau:
wrth ei ddefnyddio gyntaf mae'n lawrlwytho'r deuaidd ar gyfer eich platfform o'r datganiad GitHub
ac yn gwirio ei SHA-256. Nid oes dim i'w lunio a dim amser rhedeg allanol.

## Gosod

```bash
pip install b4n1-audit
```

Angen Python ≥ 3.8. Mae'r deuaidd wedi'i lunio ymlaen llaw yn cael ei lawrlwytho pan gaiff ei ddefnyddio am y tro cyntaf (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Cychwyn cyflym

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` yn codi `AuditError` (gyda stderr y deuaidd) pan fydd y broses yn dod i ben
di-sero. Gorchymyn datrys deuaidd: `B4N1_AUDIT_BIN` → cache / rhyddhau rhyddhau GitHub → `PATH`.

## Beth mae'n ei sganio

Mae'r SDK yn datgelu wyneb llawn yr injan, er enghraifft:

| Berf | Pwrpas |
|------|---------|
| `scan` / `json` | Sgan cyfeiriadur, adroddiad JSON |
| `sarif` | Allbwn SARIF ar gyfer integreiddio CI |
| `cve-check` | Gwiriad CVE dibyniaeth yn erbyn cronfa ddata wedi'i hymgorffori |
| `secrets` | Allweddi / tocynnau API mewn ffeiliau a hanes |
| `scan-ai` | Chwistrelliad prydlon, MCP a gwiriadau ail-wenwyno |
| `memory` | Materion diogelwch cof (gollyngiadau, UB, gorlifoedd) |
| `semgrep` | Peiriant rheol llwybr cyflym |
| `report` | Adroddiad HTML hunangynhwysol |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Trwydded

Wedi'i ddosbarthu o dan Drwydded Ffynhonnell Busnes 1.1 (BUSL-1.1) ynghyd ag EULA ar gyfer
deuaidd yr injan. Mae'r cod ffynhonnell yn berchnogol.
