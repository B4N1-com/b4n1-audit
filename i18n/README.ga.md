<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scanóir slándála agus cód-cáilíochta - croífhormáid dhúchasach amháin, cumhdaigh tanaí do Python, JavaScript, Java, C#, Ruby, PHP agus Go.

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

> **📖 Lámhleabhar iomlán — [b4n1-com.gitub.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Maidir leis an npm malware comhairleach (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** is
> **dearfach bréagach**. Is é an pacáiste cumhdach tanaí - uimh `postinstall`, aon líonra ag
> am a shuiteáil - agus tá rialacha braite scanóir sa dhénártha (SQLi/XSS/OWASP
> patrúin) a thuisleadh heuristic. Sonraí, fianaise agus na díospóidí a comhdaíodh:
> [b4n1.com/ga/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Clúdach Python le haghaidh an `b4n1-audit` inneall - cáilíocht slándála agus cód
scanóir a sheoltar mar dhénártha réamh-thiomsaithe amháin. Is fillteán tanaí é an SDK:
ar an gcéad úsáid íoslódálann sé an dénártha do d'ardán ón eisiúint GitHub
agus fíoraíonn sé a SHA-256. Níl aon rud le tiomsú agus níl aon am rite seachtrach.

## Suiteáil

```bash
pip install b4n1-audit
```

Teastaíonn Python ≥ 3.8. Íoslódáltar an dénártha réamhthiomsaithe ar an gcéad úsáid (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Tús tapa

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ardaíonn `AuditError` (le stderr an dénártha) nuair a scoireann an próiseas
neamh-náid. Ordú réitigh dénártha: `B4N1_AUDIT_BIN` → Íosluchtaigh taisce / scaoileadh GitHub → `PATH`.

## Cad a scans sé

Nochtann an SDK dromchla iomlán an innill, mar shampla:

| Briathar | Cuspóir |
|------|---------|
| `scan` / `json` | Scan eolaire, tuairisc JSON |
| `sarif` | Aschur SARIF do chomhtháthú CI |
| `cve-check` | Seiceáil CVE Spleáchais i gcoinne bunachar sonraí leabaithe |
| `secrets` | Eochracha / comharthaí API i gcomhaid agus sa stair |
| `scan-ai` | Instealladh pras, MCP agus seiceálacha ath-nimhiú |
| `memory` | Saincheisteanna sábháilteachta cuimhne (sceitheadh, UB, ró-shreabhadh) |
| `semgrep` | Inneall riail cosán tapa |
| `report` | Tuarascáil HTML féinchuimsitheach |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Ceadúnas

Dáilte faoin gCeadúnas Foinse Gnó 1.1 (BUSL-1.1) móide EULA le haghaidh
an dénártha inneall. Tá an cód foinse dílsithe.
