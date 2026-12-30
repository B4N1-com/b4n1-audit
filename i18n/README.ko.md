<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

보안 및 코드 품질 스캐너 - 하나의 기본 코어, 얇은 래퍼 Python, JavaScript, Java, C#, Ruby, PHP 그리고 Go.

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

> **📖 전체 매뉴얼 — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **npm 멀웨어 권고 (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748)에 대하여:** 이것은
> **오탐**입니다. 패키지는 얇은 래퍼로, `postinstall`도 설치 시 네트워크도 없으며, 바이너리에는
> 스캐너 탐지 규칙 (SQLi/XSS/OWASP 패턴)이 포함되어 휴리스틱을 오작동시켰습니다. 세부 사항, 증거, 제출된 이의:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python 포장지 `b4n1-audit` 엔진 — 보안 및 코드 품질
단일 사전 컴파일된 바이너리로 제공되는 스캐너입니다. 그만큼 SDK 얇은 래퍼입니다.
처음 사용할 때 플랫폼에 대한 바이너리를 다음에서 다운로드합니다. GitHub 풀어 주다
그리고 그것을 확인한다 SHA-256. 컴파일할 것도 없고 외부 런타임도 없습니다.

## 설치하다

```bash
pip install b4n1-audit
```

필요하다 Python ≥ 3.8. 미리 컴파일된 바이너리는 처음 사용할 때 다운로드됩니다(Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## 빠른 시작

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` 인상 `AuditError` (바이너리의 stderr 사용) 프로세스가 종료될 때
0이 아닙니다. 바이너리 해결 순서: `B4N1_AUDIT_BIN` → 캐시 / GitHub 릴리스 다운로드 → `PATH`.

## 검사 내용

그만큼 SDK 예를 들어, 전체 엔진 표면을 노출합니다.

| 동사 | 목적 |
|------|---------|
| `scan` / `json` | 디렉토리 스캔, JSON 보고서 |
| `sarif` | CI 통합을 위한 SARIF 출력 |
| `cve-check` | 내장형 데이터베이스에 대한 종속성 CVE 검사 |
| `secrets` | API 파일 및 기록의 키/토큰 |
| `scan-ai` | 신속한 주사, MCP 및 재포중독 검사 |
| `memory` | 메모리 안전 문제(누수, UB, 오버플로) |
| `semgrep` | 빠른 경로 규칙 엔진 |
| `report` | 자체 포함된 HTML 보고서 |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## 특허

Business Source License 1.1(BUSL-1.1) 플러스 EULA ~을 위한
엔진 바이너리. 소스 코드는 독점적입니다.
