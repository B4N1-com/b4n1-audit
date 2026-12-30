<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scanner di sicurezza e qualità del codice: un core nativo, wrapper sottili per Python, JavaScript, Java, C#, Ruby, PHP E Go.

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](../LICENSE)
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

> **📖 Manuale completo — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Riguardo all'avviso di malware npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** è un
> **falso positivo**. Il pacchetto è un thin wrapper — nessun `postinstall`, nessuna rete al
> momento dell'installazione — e il binario contiene regole di rilevamento dello scanner
> (pattern SQLi/XSS/OWASP) che hanno attivato un'euristica. Dettagli, prove e le dispute presentate:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python involucro per il `b4n1-audit` motore: sicurezza e qualità del codice
scanner fornito come singolo file binario precompilato. IL SDK è un involucro sottile:
al primo utilizzo scarica il binario per la tua piattaforma dal file GitHub pubblicazione
e ne verifica SHA-256. Non c'è niente da compilare e nessun runtime esterno.

## Installare

```bash
pip install b4n1-audit
```

Richiede Python ≥ 3.8. Il binario precompilato viene scaricato al primo utilizzo (Linux x86_64/braccio64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Avvio rapido

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` rilanci `AuditError` (con lo stderr del binario) quando il processo termina
diverso da zero. Ordine di risoluzione binaria: `B4N1_AUDIT_BIN` → cache / GitHub rilasciare il download → `PATH`.

## Cosa scansiona

IL SDK espone l'intera superficie del motore, ad esempio:

| Verbo | Scopo |
|------|---------|
| `scan` / `json` | Scansione della directory, JSON rapporto |
| `sarif` | Uscita SARIF per l'integrazione CI |
| `cve-check` | Controllo CVE delle dipendenze rispetto a un database incorporato |
| `secrets` | API chiavi/token nei file e nella cronologia |
| `scan-ai` | Iniezione immediata, MCP e controlli sull'avvelenamento da repo |
| `memory` | Problemi di sicurezza della memoria (perdite, UB, overflow) |
| `semgrep` | Motore di regole del percorso rapido |
| `report` | Report HTML autonomo |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licenza

Distribuito sotto la licenza Business Source 1.1 (BUSL-1.1) più un EULA per
il motore binario. Il codice sorgente è proprietario.
