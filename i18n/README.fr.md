<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scanner de sécurité et de qualité du code : un noyau natif, des wrappers fins pour Python, JavaScript, Java, C#, Ruby, PHP et Go.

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

> **📖 Manuel complet — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **À propos de l'avis sur les logiciels malveillants npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748) :** il s'agit d'un
> **faux positif**. Le paquet est un emballage fin — non `postinstall`, pas de réseau à
> heure d'installation — et le binaire contient des règles de détection du scanner (SQLi/XSS/OWASP
> modèles) qui ont déclenché une heuristique. Détails, preuves et litiges déposés :
> [b4n1.com/fr/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Wrapper Python pour le `b4n1-audit` moteur - une sécurité et une qualité de code
scanner livré sous la forme d'un seul binaire précompilé. Le SDK est un mince wrapper :
lors de la première utilisation, il télécharge le binaire de votre plate-forme à partir de la version GitHub
et vérifie son SHA-256. Il n'y a rien à compiler ni aucun runtime externe.

## Installer

```bash
pip install b4n1-audit
```

Nécessite Python ≥ 3.8. Le binaire précompilé est téléchargé lors de la première utilisation (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Démarrage rapide

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` soulève `AuditError` (avec le stderr du binaire) lorsque le processus se termine
non nul. Ordre de résolution binaire : `B4N1_AUDIT_BIN` → cache / téléchargement de la version GitHub → `PATH`.

## Ce qu'il scanne

Le SDK expose la surface complète du moteur, par exemple :

| Verbe | But |
|------|---------|
| `scan` / `json` | Analyse de répertoire, rapport JSON |
| `sarif` | Sortie SARIF pour l'intégration CI |
| `cve-check` | Vérification CVE des dépendances par rapport à une base de données intégrée |
| `secrets` | Clés/jetons API dans les fichiers et l'historique |
| `scan-ai` | Contrôles d'injection rapide, de MCP et de repo-empoisonnement |
| `memory` | Problèmes de sécurité mémoire (fuites, UB, débordements) |
| `semgrep` | Moteur de règles accélérées |
| `report` | Rapport HTML autonome |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licence

Distribué sous la licence Business Source 1.1 (BUSL-1.1) plus un CLUF pour
le binaire du moteur. Le code source est propriétaire.
