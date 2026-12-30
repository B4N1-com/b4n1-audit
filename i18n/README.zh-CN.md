<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

安全性和代码质量扫描器 — 一个本机核心，薄包装器 Python, JavaScript, Java, C#, Ruby, PHP 和 Go。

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

> **📖 完整手册 — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **关于 npm 恶意软件公告 (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** 这是一个
> **误报**。该包是一个薄封装 —— 没有 `postinstall`，安装时没有网络 —— 且二进制文件包含扫描器
> 检测规则 (SQLi/XSS/OWASP 模式)，触发了启发式判断。详情、证据及已提交的争议:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python 包装纸 `b4n1-audit` 引擎——安全性和代码质量
作为单个预编译二进制文件提供的扫描器。这 SDK 是一个薄包装纸：
第一次使用时，它会从以下位置下载适合您平台的二进制文件： GitHub 发布
并验证其 SHA-256。无需编译任何内容，也无需外部运行时。

## 安装

```bash
pip install b4n1-audit
```

需要 Python ≥3.8。首次使用时下载预编译的二进制文件（Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86）。

## 快速启动

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` 提高 `AuditError` （使用二进制文件的 stderr）当进程退出时
非零。二进制解析顺序： `B4N1_AUDIT_BIN` → 缓存/ GitHub 发布下载 → `PATH`。

## 它扫描什么

这 SDK 暴露整个发动机表面，例如：

| 动词 | 目的 |
|------|---------|
| `scan` / `json` | 目录扫描， JSON 报告 |
| `sarif` | 用于 CI 集成的 SARIF 输出 |
| `cve-check` | 针对嵌入式数据库的依赖性 CVE 检查 |
| `secrets` | API 文件和历史记录中的键/令牌 |
| `scan-ai` | 及时注射， MCP 和重新中毒检查 |
| `memory` | 内存安全问题（泄漏、UB、溢出） |
| `semgrep` | 快速路径规则引擎 |
| `report` | 独立的 HTML 报告 |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## 执照

根据商业源许可证 1.1 分发（BUSL-1.1）加上一个 EULA 为了
引擎二进制文件。源代码是专有的。
