---
title: "Catch Hardcoded Secrets Before They Ship — b4n1-audit"
slug: catch-hardcoded-secrets-with-b4n1-audit
summary: "b4n1-audit is a security and code-quality scanner you install with pip. On a small example project with a hardcoded API key and a shell call on input, a real run reported two critical findings (CMD-001 and SEM-detected-generic-api-key), printed them in text, JSON and SARIF, exited 1 on a severity gate, and then passed a baseline ratchet with zero new findings."
language: en
author: b4n1
status: published
date_posted: 2026-12-22
tags: [b4n1-audit, security, secrets, sarif, python]
---

# Catch Hardcoded Secrets Before They Ship

A secret committed by mistake is the cheapest breach there is. A shell call on unvalidated input is the next one. You do not need a paid platform to catch either: `b4n1-audit` scans a folder locally and returns a structured report.

```bash
pip install b4n1-audit
```

The package is a thin wrapper around a precompiled engine for your platform. The first call downloads it from the release and checks its SHA-256. There is nothing to compile. `binary_path()` prints the resolved engine path, and `B4N1_AUDIT_BIN` points it at a local copy if you keep one.

## A folder with the kind of line that leaks

Create a small project with one hardcoded key and one shell call on input:

```bash
mkdir -p demo-app/src
cat > demo-app/src/config.py <<'EOF'
API_KEY = "a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6"
EOF
cat > demo-app/src/app.py <<'EOF'
import os

def run(cmd):
    os.system("echo " + cmd)
EOF
```

Resolve the engine once and scan:

```bash
BIN=$(python -c "from b4n1audit import binary_path; print(binary_path())")
"$BIN" scan demo-app
```

Real output from this machine:

```text
[AUDIT] Found 2 findings

[Critical] CMD-001 (Command Injection)
  File: demo-app/src/app.py:4
  Fingerprint: csf_bed4ea9b05e4c7116b2d76d8

[Critical] SEM-detected-generic-api-key (Generic API Key detected)
  File: demo-app/src/config.py:1
  Fingerprint: csf_59313320a3f0572884c04dfa
```

Two planted problems, two critical findings, each with a rule id and a stable fingerprint.

## The same scan as JSON and SARIF

`json` gives you machine-readable findings. Each object carries the rule id, name, severity, description, remediation, file, line, matched text and fingerprint (the fields below are a subset):

```bash
"$BIN" json demo-app
```

```json
[
  {
    "id": "CMD-001",
    "name": "Command Injection",
    "severity": "Critical",
    "remediation": "Use parameterized APIs; never pass user input to shell commands",
    "file": "demo-app/src/app.py",
    "line": 4,
    "fingerprint": "csf_bed4ea9b05e4c7116b2d76d8"
  },
  {
    "id": "SEM-detected-generic-api-key",
    "name": "Generic API Key detected",
    "severity": "Critical",
    "remediation": "Category: security — review and fix per security best practices",
    "file": "demo-app/src/config.py",
    "line": 1,
    "fingerprint": "csf_59313320a3f0572884c04dfa"
  }
]
```

`sarif` returns a SARIF 2.1.0 document for a code-scanning tab, with the same two results as `error`:

```bash
"$BIN" sarif demo-app > audit.sarif
```

```json
{
  "version": "2.1.0",
  "runs": [
    {
      "tool": { "driver": { "name": "b4n1-audit", "version": "0.1.0" } },
      "results": [
        {
          "ruleId": "CMD-001",
          "level": "error",
          "locations": [{ "physicalLocation": { "artifactLocation": { "uri": "demo-app/src/app.py" }, "region": { "startLine": 4 } } }]
        },
        {
          "ruleId": "SEM-detected-generic-api-key",
          "level": "error",
          "locations": [{ "physicalLocation": { "artifactLocation": { "uri": "demo-app/src/config.py" }, "region": { "startLine": 1 } } }]
        }
      ]
    }
  ]
}
```

## Fail a build on severity

Put the global flag before the verb. `--fail-on-severity high` exits `1` when any finding is at least that severe:

```bash
"$BIN" --fail-on-severity high json demo-app
```

Real output on stderr (exit code `1`):

```text
[CI-BUDGET] FAILED (2 violations):
  - violation: severity=Critical (>= high) at demo-app/src/app.py:4 [CMD-001]
  - violation: severity=Critical (>= high) at demo-app/src/config.py:1 [SEM-detected-generic-api-key]
[CI-BUDGET] exit code 1
```

## Gate on new findings only

A scanner that reports the same old findings on every run teaches everyone to ignore it. Freeze the current state once, then gate on the difference:

```bash
"$BIN" json demo-app > report.json
"$BIN" baseline report.json
"$BIN" ratchet report.json --baseline .b4n1/audit-baseline.json
```

Real output from this machine:

```text
baseline: 2 fingerprint(s) -> .b4n1/audit-baseline.json
baseline: 2 finding(s)

SECURITY  new 0 · known 2   (clean)

HYGIENE   new 0 · known 0 · debt +0

verdict: PASS (nothing new)
```

`ratchet` exits `1` only when **new** security findings appear; `--strict` includes hygiene findings too.

## The same scan from Python

`run()` invokes the engine and parses JSON output for you:

```python
from b4n1audit import run

findings = run("json", "demo-app")
print(len(findings), [f["id"] for f in findings])
```

A non-zero exit from the engine raises `AuditError` with the engine's error text, so a broken run never looks green.

## The exact steps to copy

Install the SDK, build the example project, scan it in text, SARIF and JSON, and read the same result from Python:

```bash
set -e

python3 -m venv .venv && . .venv/bin/activate
pip install --quiet b4n1-audit

BIN=$(python -c "from b4n1audit import binary_path; print(binary_path())")

mkdir -p demo-app/src
cat > demo-app/src/config.py <<'EOF'
API_KEY = "a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6"
EOF
cat > demo-app/src/app.py <<'EOF'
import os

def run(cmd):
    os.system("echo " + cmd)
EOF

"$BIN" scan demo-app
"$BIN" sarif demo-app > audit.sarif
"$BIN" json demo-app > audit.json
python -c "import json; r=json.load(open('audit.json')); print(len(r),'findings:',[f['id'] for f in r])"
python -c "from b4n1audit import run; print('from python:', len(run('json','demo-app')), 'findings')"
```

What this run printed on this machine (exit code `0`):

```text
[AUDIT] Found 2 findings

[Critical] CMD-001 (Command Injection)
  File: demo-app/src/app.py:4
  Fingerprint: csf_bed4ea9b05e4c7116b2d76d8

[Critical] SEM-detected-generic-api-key (Generic API Key detected)
  File: demo-app/src/config.py:1
  Fingerprint: csf_59313320a3f0572884c04dfa

2 findings: ['CMD-001', 'SEM-detected-generic-api-key']
from python: 2 findings
```

The engine also carries a one-click offline demo (the second command below). It runs synthetic, deliberately unsafe samples and prints each count and time it measured on your machine:

```bash
"$BIN" demo
```

## Why it is better

- **One install, many checks.** The same engine exposes `scan`/`json`/`sarif` for scanning, `cve-check` for dependencies against a built-in advisory database, `secrets` for keys in files, `scan-ai` for prompt injection and repository poisoning in agent-read files, `memory` for leaks and overflows, `report` for a self-contained HTML file, and `baseline`/`ratchet` for new-findings-only gating.
- **A typed result, not a wall of text.** `json` returns a list of objects with severity, location, remediation and a stable fingerprint; `sarif` returns SARIF 2.1.0.
- **Stable fingerprints.** The same tree produces the same findings, in the same order, with the same fingerprints, on any machine. That is what makes "fixed" versus "new" a real measurement.
- **Fail loud.** A severity gate exits `1` with the exact violation; `AuditError` carries the engine's own error text, never an empty report.
- **Nothing leaves your machine.** The scan runs locally; there is no account and no upload.

## How to check it yourself

```bash
python3 -m venv .venv && . .venv/bin/activate
pip install b4n1-audit
"$(python -c 'from b4n1audit import binary_path; print(binary_path())')" --help
```

What to expect: the help lists every verb, and the copy block above finishes with two findings and exit code `0`. Run it on your own repository instead of the demo folder and you get the real list. The manual ships inside the engine and works offline:

```bash
"$BIN" docs --list
"$BIN" docs --section quickstart
```

Exit codes: `0` completed with no gate triggered, `1` a gate triggered, `2` usage error, `3` the environment cannot support the verb.

The full manual lives at [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/).

## License

Distributed under the Business Source License 1.1 (BUSL-1.1) plus an EULA for the engine binary. Free for development, testing and organizations under USD 100K annual revenue; commercial license at [b4n1.com/licensing](https://b4n1.com/licensing).
