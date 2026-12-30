<p align="center">
  <img src="../b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Scanner de segurança e qualidade de código — um núcleo nativo, wrappers finos para Python, JavaScript, Java, C#, Ruby, PHP e Go.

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

> **📖 Manual completo — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Sobre o aviso de malware do npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** é um
> **falso positivo**. O pacote é um wrapper fino — sem `postinstall`, sem rede no momento da
> instalação — e o binário contém regras de detecção do scanner (padrões SQLi/XSS/OWASP)
> que dispararam uma heurística. Detalhes, evidências e as disputas apresentadas:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).

Python invólucro para o `b4n1-audit` mecanismo - uma segurança e qualidade de código
scanner que é fornecido como um único binário pré-compilado. O SDK é um invólucro fino:
na primeira utilização, ele baixa o binário para sua plataforma do GitHub liberar
e verifica seu SHA-256. Não há nada para compilar e nenhum tempo de execução externo.

## Instalar

```bash
pip install b4n1-audit
```

Requer Python ≥ 3.8. O binário pré-compilado é baixado na primeira utilização (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Início rápido

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` aumenta `AuditError` (com o stderr do binário) quando o processo termina
diferente de zero. Ordem de resolução binária: `B4N1_AUDIT_BIN` → cache / GitHub liberar download → `PATH`.

## O que verifica

O SDK expõe toda a superfície do motor, por exemplo:

| Verbo | Propósito |
|------|---------|
| `scan` / `json` | Varredura de diretório, JSON relatório |
| `sarif` | Saída SARIF para integração de CI |
| `cve-check` | Verificação de CVE de dependência em um banco de dados incorporado |
| `secrets` | API chaves/tokens em arquivos e histórico |
| `scan-ai` | Injeção imediata, MCP e verificações de envenenamento por recompra |
| `memory` | Problemas de segurança de memória (vazamentos, UB, estouros) |
| `semgrep` | Mecanismo de regras de caminho rápido |
| `report` | Relatório HTML independente |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Licença

Distribuído sob a Business Source License 1.1 (BUSL-1.1) mais um EULA para
o motor binário. O código-fonte é proprietário.
