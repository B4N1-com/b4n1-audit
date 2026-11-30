# CLI Reference

```bash
b4n1-audit <verb> [arguments] [flags]
b4n1-audit --help        # every verb with its arguments
```

`--help` is the authoritative list; this chapter is the map.

## Global flags

| Flag | Effect |
|---|---|
| `--patterns-dir <dir>` | Where rule patterns live (default `./patterns`) |
| `--fail-on-severity <level>` | Exit `1` when any finding is at least this severe: `critical`, `high`, `medium`, `low`, `info` |
| `--max-findings <n>` | Exit `1` when the total exceeds `n` |
| `--triage-model` | Let the local model suppress findings the deterministic pass kept — only when it is confident (≥ 0.60). Off by default: it costs latency per finding |

## Demo and manual

| Verb | What it does |
|---|---|
| `demo` | One-click, offline demonstration; every number is measured on this machine |
| `docs --list` / `docs --section NAME` | The manual, embedded in the binary (works with no network) |

## Scanning

| Verb | What it does |
|---|---|
| `scan <target>` | Scan a directory and report findings |
| `json <target>` | Same scan, JSON on stdout |
| `sarif <target>` | Same scan, SARIF on stdout |
| `full <target>` / `full-json <target>` | Integrated audit across all scanners |
| `report <target>` | Self-contained HTML report (`--output`, `--open`) |
| `tui [target]` | Interactive terminal UI (exit `3` without a real terminal) |
| `observe <target>` | Run every scanner, emit a machine-readable run summary (`--format json\|text`) |
| `correlate <target>` | Merge findings from several scanners by fingerprint (`--format json\|text`) |

`scan`, `json`, `sarif` and `full` accept `--notarize` (write a Merkle-DAG proof
under `.b4n1/proofs/`) and `--identity <who>`. `scan` also accepts `--ignore
<dir>` (repeatable) and `--fix` (patch suggestions).

## Gating

| Verb | What it does |
|---|---|
| `baseline <report.json>` | Freeze current findings (default `.b4n1/audit-baseline.json`) |
| `ratchet <report.json> --baseline <file>` | Exit `1` on new security findings; `--strict` includes hygiene; `--format json` |
| `license` | Show the resolved license tier |

## Analysis

| Verb | Output |
|---|---|
| `describe <target>` | C4 + architecture + patterns + metrics + tech-stack + API in one call |
| `arch <target>` | Layers, coupling, SOLID violations, debt |
| `patterns <target>` | Design patterns and anti-patterns |
| `metrics <target>` | LOC, complexity, duplication, code smells |
| `tech-stack <target>` | Languages, frameworks, runtimes, databases |
| `api <target>` | REST endpoints, methods, schemas |
| `repo-map <target>` | Workspace dependency map: path deps, cycles, hotspots, orphans (`--calls`, `--dot`, `--persist`) |

## Symbol intelligence

| Verb | Output |
|---|---|
| `symbols <file>` | Outline of a source file |
| `references <file> <symbol>` | Every reference to a symbol in that file |
| `hover <file> --line <n> [--col <n>]` | What is at that position |
| `callers <file> <function>` | Who calls the function |
| `ast <file>` | Full tree-sitter AST as JSON |
| `diagnostics <target>` | Compiler diagnostics (`cargo check` for Rust) |

## Focused scanners

| Verb | Finds |
|---|---|
| `semgrep <target>` | Semgrep-style fast-path rules, language-filtered |
| `secrets <target>` | Keys and tokens in files and in git history |
| `cve-check <target>` | Dependencies against the embedded advisory database |
| `scan-ai <target>` | Prompt injection, MCP misconfiguration, repo poisoning |
| `memory <target>` | Leaks, undefined behaviour, buffer handling |
| `performance <target>` | Performance anti-patterns |
| `rust-dfg <target>` | Control-flow and data-flow analysis for Rust |
| `deep-graph <target>` | Multi-language CFG+DFG deep analysis |
| `decision-tree <target>` | Per-function decision points: entry → branch → sink |
| `bottlenecks <target>` | Bottleneck functions by fan-in |
| `missing-tests <target>` | Shipping functions with no referencing test |
| `testgen <target>` | Generate the three-case family (empty / boundary / hostile) for a type |
| `inventory <target>` | Registered-versus-active component inventory |

## Evidence

| Verb | What it does |
|---|---|
| `notarize <dir>` | Notarize a directory without scanning it |
| `seal`, `verify` | Seal a scan bundle, then verify it |
| `verify-finding`, `file-finding` | Check a written finding against the code, and record the verdict |
| `install-hook` | Install the git pre-commit hook |
| `test <dir>` | Run tests in a sandboxed environment |

## Exit codes

| Code | Meaning |
|---|---|
| `0` | Completed, no gate triggered |
| `1` | A gate triggered (severity level or finding count) |
| `2` | Usage error |
| `3` | The environment cannot support the verb (e.g. `tui` without a terminal) |
