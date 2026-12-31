<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Segurtasun eta kode-kalitatezko eskanerra: jatorrizko nukleo bat, bilgarri meheak Python, JavaScript, Java, C#, Ruby, PHP eta Gorako.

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

> **📖 Eskuliburu osoa — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm malwarearen aholkuari buruz (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** bat da
> **positibo faltsu**. Paketea bilgarri mehe bat da - ez `postinstall`, sarerik ez at
> instalatzeko denbora — eta bitarrak eskanerra hautemateko arauak ditu (SQLi/XSS/OWASP
> ereduak) heuristiko bat estropezu egin zuten. Xehetasunak, frogak eta aurkeztutako gatazkak:
> [b4n1.com/eu/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python bilgarrirako `b4n1-audit` motorra - segurtasuna eta kode kalitatea
aldez aurretik konpilatutako bitar bakar gisa bidaltzen duen eskanerra. SDK bilgarri mehe bat da:
lehen erabileran, zure plataformarako bitarra deskargatzen du GitHub bertsiotik
eta bere SHA-256 egiaztatzen du. Ez dago ezer konpilatzeko eta kanpoko exekuzio-denborarik.

## Instalatu

```bash
pip install b4n1-audit
```

Python ≥ 3.8 behar du. Aurrez konpilatutako bitarra lehen erabileran deskargatzen da (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Hasiera azkarra

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` altxatzen `AuditError` (bitarren stderr-arekin) prozesua irteten denean
ez-zero. Ebazpen ordena bitarra: `B4N1_AUDIT_BIN` → cachea / GitHub bertsioa deskargatu → `PATH`.

## Eskaneatzen duena

SDK-k motorraren azalera osoa erakusten du, adibidez:

| Aditza | Helburua |
|------|---------|
| `scan` / `json` | Direktorioaren bilaketa, JSON txostena |
| `sarif` | SARIF irteera CI integratzeko |
| `cve-check` | Mendekotasuna CVE egiaztatzea kapsulatutako datu-base batekin |
| `secrets` | API gakoak / tokenak fitxategietan eta historian |
| `scan-ai` | Injekzio azkarra, MCP eta pozoitze-kontrolak |
| `memory` | Memoria-segurtasun arazoak (ihesak, UB, gainezkatzea) |
| `semgrep` | Bide azkarreko arauen motorra |
| `report` | HTML txosten autonomoa |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Lizentzia

Business Source License 1.1 (BUSL-1.1) gehi EULA baten arabera banatuta
motor bitarra. Iturburu kodea jabeduna da.
