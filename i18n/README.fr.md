<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scanner de sécurité et de qualité du code : un noyau natif, des enveloppes fines pour Python, JavaScript, Java, C#, Ruby, PHP et Go.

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

> **📖 Manuel complet — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Au sujet de l'avis de malware npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748) :** il s'agit
> d'un **faux positif**. Le paquet est un fin wrapper — pas de `postinstall`, pas de réseau à
> l'installation — et le binaire contient des règles de détection du scanner (motifs SQLi/XSS/OWASP)
> qui ont déclenché une heuristique. Détails, preuves et les contestations déposées :
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python emballage pour le `b4n1-audit` moteur - une sécurité et une qualité de code
scanner livré sous la forme d'un seul binaire précompilé. Le SDK est une fine enveloppe :
lors de la première utilisation, il télécharge le binaire de votre plate-forme à partir du GitHub libérer
et vérifie son SHA-256. Il n'y a rien à compiler ni aucun runtime externe.

## Installer

```bash
pip install b4n1-audit
```

Nécessite Python ≥ 3.8. Le binaire précompilé est téléchargé lors de la première utilisation (Linux x86_64/bras64/x86, macOS x86_64/bras64, Windows x86_64/x86).

## Démarrage rapide

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` soulève `AuditError` (avec le stderr du binaire) lorsque le processus se termine
non nul. Ordre de résolution binaire : `B4N1_AUDIT_BIN` → cache / GitHub télécharger la version → `PATH`.

## Ce qu'il scanne

Le SDK expose toute la surface du moteur, par exemple :

| Verbe | But |
|------|---------|
| `scan` / `json` | Analyse de répertoire, JSON rapport |
| `sarif` | Sortie SARIF pour l'intégration CI |
| `cve-check` | Vérification CVE des dépendances par rapport à une base de données intégrée |
| `secrets` | API clés/jetons dans les fichiers et l'historique |
| `scan-ai` | Injection rapide, MCP et contrôles de repo-empoisonnement |
| `memory` | Problèmes de sécurité mémoire (fuites, UB, débordements) |
| `semgrep` | Moteur de règles accélérées |
| `report` | Rapport HTML autonome |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licence

Distribué sous la licence Business Source 1.1 (BUSL-1.1) plus un EULA pour
le binaire du moteur. Le code source est propriétaire.
