<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Sicherheits- und Codequalitätsscanner – ein nativer Kern, dünne Wrapper für Python, JavaScript, Java, C#, Ruby, PHP Und Go.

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

> **📖 Vollständiges Handbuch — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Zum npm-Malware-Hinweis (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** es handelt sich um
> einen **Fehlalarm**. Das Paket ist ein dünner Wrapper — kein `postinstall`, keine
> Netzwerkverbindung zur Installationszeit — und die Binärdatei enthält Erkennungsregeln des
> Scanners (SQLi/XSS/OWASP-Muster), die eine Heuristik ausgelöst haben. Details, Belege und
> die eingereichten Einsprüche:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python Wrapper für die `b4n1-audit` Engine – eine Sicherheit und Codequalität
Scanner, der als einzelne vorkompilierte Binärdatei geliefert wird. Der SDK ist eine dünne Hülle:
Bei der ersten Verwendung lädt es die Binärdatei für Ihre Plattform von herunter GitHub freigeben
und überprüft es SHA-256. Es gibt nichts zu kompilieren und keine externe Laufzeit.

## Installieren

```bash
pip install b4n1-audit
```

Erfordert Python ≥ 3.8. Die vorkompilierte Binärdatei wird bei der ersten Verwendung heruntergeladen (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Schnellstart

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` erhöht `AuditError` (mit dem stderr der Binärdatei), wenn der Prozess beendet wird
ungleich Null. Binäre Auflösungsreihenfolge: `B4N1_AUDIT_BIN` → zwischenspeichern / GitHub Release-Download → `PATH`.

## Was es scannt

Der SDK legt die gesamte Motoroberfläche frei, zum Beispiel:

| Verb | Zweck |
|------|---------|
| `scan` / `json` | Verzeichnisscan, JSON Bericht |
| `sarif` | SARIF-Ausgabe für CI-Integration |
| `cve-check` | Abhängigkeits-CVE-Prüfung anhand einer eingebetteten Datenbank |
| `secrets` | API Schlüssel/Tokens in Dateien und Verlauf |
| `scan-ai` | Schnelle Injektion, MCP und Repo-Vergiftungskontrollen |
| `memory` | Probleme mit der Speichersicherheit (Lecks, UB, Überläufe) |
| `semgrep` | Fast-Path-Regel-Engine |
| `report` | Eigenständiger HTML-Bericht |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Lizenz

Verteilt unter der Business Source License 1.1 (BUSL-1.1) plus ein EULA für
die Engine-Binärdatei. Der Quellcode ist proprietär.
