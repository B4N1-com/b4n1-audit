<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Güvenlik ve kod kalitesinde tarayıcı — Python, JavaScript, Java, C#, Ruby, PHP ve Go için tek yerel çekirdek ve ince sarmalayıcılar.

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

> **📖 Kılavuzun tamamı — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **NPM kötü amaçlı yazılım tavsiyesi hakkında (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** bu bir
> **yanlış pozitif**. Paket ince bir ambalajdır - hayır `postinstall`, şu adreste ağ yok
> yükleme süresi — ve ikili dosya, tarayıcı algılama kurallarını içerir (SQLi/XSS/OWASP
> desenler) buluşsal yöntemi tetikledi. Ayrıntılar, deliller ve açılan uyuşmazlıklar:
> [b4n1.com/tr/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Python sarmalayıcısı `b4n1-audit` motor — güvenlik ve kod kalitesi
Önceden derlenmiş tek bir ikili dosya olarak gönderilen tarayıcı. SDK ince bir sarmalayıcıdır:
ilk kullanımda platformunuz için ikili dosyayı GitHub sürümünden indirir
ve SHA-256'sını doğrular. Derlenecek hiçbir şey yok ve harici çalışma zamanı yok.

## Düzenlemek

```bash
pip install b4n1-audit
```

Python ≥ 3.8 gerektirir. Önceden derlenmiş ikili dosya ilk kullanımda indirilir (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Hızlı başlangıç

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` yükseltir `AuditError` (ikili dosyanın stderr'iyle) işlemden çıkıldığında
sıfır olmayan. İkili çözünürlük sırası: `B4N1_AUDIT_BIN` → önbellek / GitHub sürümünü indirme → `PATH`.

## Taradığı şey

SDK, motor yüzeyinin tamamını ortaya çıkarır, örneğin:

| Fiil | Amaç |
|------|---------|
| `scan` / `json` | Dizin taraması, JSON raporu |
| `sarif` | CI entegrasyonu için SARIF çıkışı |
| `cve-check` | Gömülü bir veritabanına karşı bağımlılık CVE kontrolü |
| `secrets` | Dosyalarda ve geçmişteki API anahtarları/belirteçleri |
| `scan-ai` | Hızlı enjeksiyon, MCP ve yeniden zehirlenme kontrolleri |
| `memory` | Bellek güvenliği sorunları (sızıntılar, UB, taşmalar) |
| `semgrep` | Hızlı yol kural motoru |
| `report` | Bağımsız HTML raporu |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Lisans

İş Kaynağı Lisansı 1.1 (BUSL-1.1) artı bir EULA kapsamında dağıtılmaktadır.
motor ikilisi. Kaynak kodu tescillidir.
