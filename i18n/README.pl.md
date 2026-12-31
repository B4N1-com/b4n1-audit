<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Skaner bezpieczeństwa i jakości kodu — jeden natywny rdzeń, cienkie opakowania dla Pythona, JavaScript, Java, C#, Ruby, PHP i Go.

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

> **📖 Pełna instrukcja — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Informacje o poradniku dotyczącym złośliwego oprogramowania npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** jest to
> **fałszywie pozytywny**. Opakowanie jest cienkie – nie `postinstall`, brak sieci pod adresem
> czas instalacji — a plik binarny zawiera reguły wykrywania skanera (SQLi/XSS/OWASP
> wzorce), które uruchomiły heurystykę. Szczegóły, dowody i złożone spory:
> [b4n1.com/pl/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Opakowanie Pythona dla `b4n1-audit` silnik — bezpieczeństwo i jakość kodu
skaner dostarczany jako pojedynczy, prekompilowany plik binarny. SDK to cienkie opakowanie:
przy pierwszym użyciu pobiera plik binarny dla Twojej platformy z wersji GitHub
i weryfikuje swój SHA-256. Nie ma nic do kompilacji ani zewnętrznego środowiska wykonawczego.

## Zainstalować

```bash
pip install b4n1-audit
```

Wymaga Pythona ≥ 3.8. Prekompilowany plik binarny jest pobierany przy pierwszym użyciu (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Szybki start

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` podnosi `AuditError` (ze stderr pliku binarnego), gdy proces kończy się
niezerowy. Binarna kolejność rozstrzygania: `B4N1_AUDIT_BIN` → pamięć podręczna / pobierz wersję GitHub → `PATH`.

## Co skanuje

SDK udostępnia pełną powierzchnię silnika, na przykład:

| Czasownik | Zamiar |
|------|---------|
| `scan` / `json` | Skanowanie katalogów, raport JSON |
| `sarif` | Dane wyjściowe SARIF do integracji CI |
| `cve-check` | Sprawdzanie zależności CVE względem wbudowanej bazy danych |
| `secrets` | Klucze/tokeny API w plikach i historii |
| `scan-ai` | Natychmiastowe kontrole wstrzyknięć, MCP i ponownego zatrucia |
| `memory` | Problemy z bezpieczeństwem pamięci (wycieki, UB, przepełnienia) |
| `semgrep` | Silnik reguł szybkiej ścieżki |
| `report` | Samodzielny raport HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licencja

Dystrybucja na podstawie licencji Business Source 1.1 (BUSL-1.1) plus umowy EULA na
plik binarny silnika. Kod źródłowy jest zastrzeżony.
