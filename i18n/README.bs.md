<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Sigurnosni i kvalitetni skener koda — jedno izvorno jezgro, tanki omoti za Python, JavaScript, Java, C#, Ruby, PHP i Go.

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

> **📖 Cijeli priručnik — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **O npm upozorenju o zlonamjernom softveru (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** to je
> **lažno pozitivan**. Pakovanje je tanak omot — ne `postinstall`, nema mreže na
> vrijeme instalacije — a binarni fajl sadrži pravila detekcije skenera (SQLi/XSS/OWASP
> uzorci) koji su aktivirali heuristiku. Detalji, dokazi i pokrenuti sporovi:
> [b4n1.com/hr/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python omotač za `b4n1-audit` motor — sigurnost i kvaliteta koda
skener koji se isporučuje kao jedna unaprijed kompajlirana binarna datoteka. SDK je tanak omot:
pri prvoj upotrebi preuzima binarni fajl za vašu platformu iz GitHub izdanja
i provjerava svoj SHA-256. Nema ništa za kompajliranje i nema vanjskog vremena izvođenja.

## Instaliraj

```bash
pip install b4n1-audit
```

Zahtijeva Python ≥ 3.8. Prethodno kompajlirani binarni fajl se preuzima prilikom prve upotrebe (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Brzi početak

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` podiže `AuditError` (sa binarnim stderr) kada proces izađe
ne-nula. Redoslijed binarne rezolucije: `B4N1_AUDIT_BIN` → preuzimanje keš memorije / GitHub izdanja → `PATH`.

## Šta skenira

SDK otkriva cijelu površinu motora, na primjer:

| Glagol | Svrha |
|------|---------|
| `scan` / `json` | Skeniranje direktorija, JSON izvještaj |
| `sarif` | SARIF izlaz za CI integraciju |
| `cve-check` | CVE provjera zavisnosti u odnosu na ugrađenu bazu podataka |
| `secrets` | API ključevi / tokeni u fajlovima i istoriji |
| `scan-ai` | Promptne provjere ubrizgavanja, MCP i repo-trovanja |
| `memory` | Problemi sa sigurnošću memorije (curenje, UB, preljevi) |
| `semgrep` | Motor pravila brze putanje |
| `report` | Samostalni HTML izvještaj |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenca

Distribuirano pod licencom Business Source 1.1 (BUSL-1.1) plus EULA za
binarni motor. Izvorni kod je vlasnički.
