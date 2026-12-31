<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Seguridad at code-quality scanner — isang katutubong core, manipis na wrapper para sa Python, JavaScript, Java, C#, Ruby, PHP at Go.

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

> **📖 Buong manual — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Tungkol sa npm malware advisory (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** ito ay isang
> **false positive**. Ang pakete ay isang manipis na pambalot - hindi `postinstall`, walang network sa
> oras ng pag-install — at ang binary ay naglalaman ng mga panuntunan sa pagtuklas ng scanner (SQLi/XSS/OWASP
> pattern) na nag-trip sa isang heuristic. Mga detalye, ebidensya at ang isinampa na mga hindi pagkakaunawaan:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python wrapper para sa `b4n1-audit` engine — isang seguridad at kalidad ng code
scanner na nagpapadala bilang isang solong precompiled binary. Ang SDK ay isang manipis na wrapper:
sa unang paggamit, dina-download nito ang binary para sa iyong platform mula sa paglabas ng GitHub
at bini-verify ang SHA-256 nito. Walang dapat i-compile at walang panlabas na runtime.

## I-install

```bash
pip install b4n1-audit
```

Nangangailangan ng Python ≥ 3.8. Ang precompiled binary ay dina-download sa unang paggamit (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Mabilis na pagsisimula

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` nagtataas `AuditError` (kasama ang stderr ng binary) kapag lumabas ang proseso
hindi zero. pagkakasunud-sunod ng binary resolution: `B4N1_AUDIT_BIN` → pag-download ng paglabas ng cache / GitHub → `PATH`.

## Kung ano ang ini-scan nito

Inilalantad ng SDK ang buong ibabaw ng makina, halimbawa:

| Pandiwa | Layunin |
|------|---------|
| `scan` / `json` | Pag-scan sa direktoryo, ulat ng JSON |
| `sarif` | SARIF output para sa CI integration |
| `cve-check` | Pagsusuri ng dependency CVE laban sa isang naka-embed na database |
| `secrets` | Mga API key / token sa mga file at history |
| `scan-ai` | Maagap na pag-iniksyon, mga pagsusuri sa MCP at repo-poisoning |
| `memory` | Mga isyu sa memory-safety (leak, UB, overflows) |
| `semgrep` | Mabilis na landas na rule engine |
| `report` | Self-contained HTML na ulat |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Lisensya

Ibinahagi sa ilalim ng Business Source License 1.1 (BUSL-1.1) at isang EULA para sa
ang binary ng makina. Ang source code ay pagmamay-ari.
