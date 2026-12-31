<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Trình quét bảo mật và chất lượng mã — một lõi gốc, các trình bao bọc mỏng cho Python, JavaScript, Java, C#, Ruby, PHP và Go.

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

> **📖 Hướng dẫn sử dụng đầy đủ — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Giới thiệu về lời khuyên về phần mềm độc hại npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** đây là một
> **dương tính giả**. Gói hàng là một lớp bọc mỏng — không `postinstall`, không có mạng tại
> thời gian cài đặt — và tệp nhị phân chứa các quy tắc phát hiện máy quét (SQLi/XSS/OWASP
> mẫu) đã vấp phải một phương pháp phỏng đoán. Chi tiết, bằng chứng và các tranh chấp được đệ trình:
> [b4n1.com/vi/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Trình bao bọc Python cho `b4n1-audit` công cụ - bảo mật và chất lượng mã
máy quét được gửi dưới dạng một tệp nhị phân được biên dịch trước. SDK là một trình bao bọc mỏng:
trong lần sử dụng đầu tiên, nó sẽ tải xuống tệp nhị phân cho nền tảng của bạn từ bản phát hành GitHub
và xác minh SHA-256 của nó. Không có gì để biên dịch và không có thời gian chạy bên ngoài.

## Cài đặt

```bash
pip install b4n1-audit
```

Yêu cầu Python ≥ 3.8. Tệp nhị phân được biên dịch trước được tải xuống trong lần sử dụng đầu tiên (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Bắt đầu nhanh

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` tăng `AuditError` (với stderr của nhị phân) khi quá trình thoát
khác không. Thứ tự phân giải nhị phân: `B4N1_AUDIT_BIN` → tải xuống bộ đệm / bản phát hành GitHub → `PATH`.

## Những gì nó quét

SDK hiển thị toàn bộ bề mặt công cụ, ví dụ:

| Động từ | Mục đích |
|------|---------|
| `scan` / `json` | Quét thư mục, báo cáo JSON |
| `sarif` | Đầu ra SARIF để tích hợp CI |
| `cve-check` | Kiểm tra CVE phụ thuộc dựa trên cơ sở dữ liệu được nhúng |
| `secrets` | Khóa API/mã thông báo trong tệp và lịch sử |
| `scan-ai` | Kiểm tra kịp thời việc tiêm, MCP và tái nhiễm độc |
| `memory` | Các vấn đề về an toàn bộ nhớ (rò rỉ, UB, tràn) |
| `semgrep` | Công cụ quy tắc đường đi nhanh |
| `report` | Báo cáo HTML độc lập |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Giấy phép

Được phân phối theo Giấy phép Nguồn Kinh doanh 1.1 (BUSL-1.1) cộng với EULA cho
động cơ nhị phân. Mã nguồn là độc quyền.
