<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

安全性和程式碼品質掃描器 - 一個本機核心，適用於 Python、JavaScript、Java、C#、Ruby、PHP 和 Go 的瘦包裝器。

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

> **📖 完整手冊 — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **關於 npm 惡意軟體通報 (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748)：** 這是一個
> **誤報**。包裝是薄包裝紙——沒有 `postinstall`, 無網路
> 安裝時間 — 且二進位檔案包含掃描器偵測規則 (SQLi/XSS/OWASP
> 模式）觸發了啟發式。詳情、證據和提起的爭議：
> [b4n1.com/en/部落格/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/)。


Python 包裝器 `b4n1-audit` 引擎——安全性和程式碼質量
作為單一預編譯二進位提供的掃描器。 SDK 是一個薄包裝：
首次使用時，它會從 GitHub 版本下載適合您平台的二進位文件
並驗證其 SHA-256。無需編譯任何內容，也無需外部執行時間。

## 安裝

```bash
pip install b4n1-audit
```

需 Python ≥ 3.8。首次使用时会下载预编译的二进制文件（Linux x86_64/arm64/x86、macOS x86_64/arm64、Windows x86_64/x86）。

## 快速啟動

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` 提高 `AuditError` （使用二進位檔案的 stderr）當進程退出時
非零。二進位解析順序： `B4N1_AUDIT_BIN` → 快取/GitHub 發佈下載 → `PATH`。

## 它掃描什麼

SDK 公開了完整的引擎表面，例如：

| 動詞 | 目的 |
|------|---------|
| `scan` / `json` | 目錄掃描，JSON報告 |
| `sarif` | 用於 CI 整合的 SARIF 輸出 |
| `cve-check` | 針對嵌入式資料庫的依賴性 CVE 檢查 |
| `secrets` | 文件和歷史記錄中的 API 金鑰/令牌 |
| `scan-ai` | 及時注射、MCP 和再次中毒檢查 |
| `memory` | 記憶體安全問題（洩漏、UB、溢位） |
| `semgrep` | 快速路徑規則引擎 |
| `report` | 獨立的 HTML 報告 |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## 執照

根據業務源許可證 1.1 (BUSL-1.1) 以及 EULA 分發
引擎二進位檔案。原始碼是專有的。
