<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

เครื่องสแกนความปลอดภัยและคุณภาพโค้ด — หนึ่งเนทีฟคอร์, แผ่นบางสำหรับ Python, JavaScript, Java, C#, Ruby, PHP และ Go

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

> **📖 คู่มือฉบับเต็ม — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **เกี่ยวกับคำแนะนำเกี่ยวกับมัลแวร์ NPM (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** เป็น
> **ผลบวกลวง** แพคเกจเป็นกระดาษห่อบางๆ — ไม่ใช่ `postinstall`, ไม่มีเครือข่ายที่
> เวลาติดตั้ง — และไบนารี่ประกอบด้วยกฎการตรวจจับสแกนเนอร์ (SQLi/XSS/OWASP
> รูปแบบ) ที่สะดุดฮิวริสติก รายละเอียด หลักฐาน และข้อโต้แย้งที่ยื่น:
> [b4n1.com/th/บล็อก/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Wrapper Python สำหรับ `b4n1-audit` เครื่องยนต์ — ความปลอดภัยและคุณภาพโค้ด
เครื่องสแกนที่จัดส่งเป็นไบนารีที่คอมไพล์แล้วเดี่ยว SDK เป็น wrapper แบบบาง:
ในการใช้งานครั้งแรกจะเป็นการดาวน์โหลดไบนารี่สำหรับแพลตฟอร์มของคุณจากรุ่น GitHub
และยืนยัน SHA-256 ไม่มีอะไรให้คอมไพล์และไม่มีรันไทม์ภายนอก

## ติดตั้ง

```bash
pip install b4n1-audit
```

ต้องใช้ Python ≥ 3.8 ไบนารีที่คอมไพล์แล้วจะถูกดาวน์โหลดในการใช้งานครั้งแรก (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86)

## เริ่มต้นอย่างรวดเร็ว

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` ยก `AuditError` (พร้อมกับ stderr ของไบนารี) เมื่อกระบวนการออก
ไม่ใช่ศูนย์ ลำดับการแก้ปัญหาแบบไบนารี: `B4N1_AUDIT_BIN` → ดาวน์โหลดแคช / GitHub รีลีส → `PATH`.

## มันสแกนอะไร.

SDK เปิดเผยพื้นผิวเครื่องยนต์ทั้งหมด เช่น:

| กริยา | วัตถุประสงค์ |
|------|---------|
| `scan` / `json` | การสแกนไดเรกทอรี รายงาน JSON |
| `sarif` | เอาต์พุต SARIF สำหรับการรวม CI |
| `cve-check` | ตรวจสอบการพึ่งพา CVE กับฐานข้อมูลแบบฝัง |
| `secrets` | คีย์ API / โทเค็นในไฟล์และประวัติ |
| `scan-ai` | การตรวจสอบการฉีด MCP และการวางยาพิษทันที |
| `memory` | ปัญหาด้านความปลอดภัยของหน่วยความจำ (การรั่วไหล, UB, โอเวอร์โฟลว์) |
| `semgrep` | กลไกกฎเส้นทางด่วน |
| `report` | รายงาน HTML ที่มีอยู่ในตัวเอง |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## ใบอนุญาต

เผยแพร่ภายใต้ Business Source License 1.1 (BUSL-1.1) พร้อม EULA สำหรับ
ไบนารีของเครื่องยนต์ ซอร์สโค้ดเป็นกรรมสิทธิ์
