# Quick Start

## First scan

```bash
b4n1-audit scan ./my-repo
```

The default scan reports findings grouped by severity. Nothing leaves the
machine and no account is needed.

## Machine-readable output

```bash
b4n1-audit json ./my-repo > audit.json      # findings as JSON
b4n1-audit sarif ./my-repo > audit.sarif    # SARIF for a code-scanning tab
```

Both accept `--notarize` to write a Merkle-DAG proof of what was scanned under
`.b4n1/proofs/`, and `--identity <who>` to attach an identity to that proof.

## Fail a build on severity

```bash
b4n1-audit json ./my-repo --fail-on-severity high
```

Exit code `1` when any finding is `critical`, `high`, `medium`, `low` or `info`
— whichever level you name. `--max-findings N` adds a second, coarser gate.

## Only what is new

A scanner that reports the same 300 old findings on every run teaches everyone
to ignore it. Freeze the current state once and gate on the difference:

```bash
b4n1-audit json ./my-repo > report.json
b4n1-audit baseline report.json                    # writes .b4n1/audit-baseline.json
b4n1-audit ratchet report.json --baseline .b4n1/audit-baseline.json
```

`ratchet` exits `1` only when **new** security findings appear. Add `--strict`
to fail on new hygiene findings too.

## Look at one file without a full scan

```bash
b4n1-audit symbols src/lib.rs          # outline
b4n1-audit callers src/lib.rs my_fn    # who calls this function
b4n1-audit ast src/lib.rs              # full tree-sitter AST as JSON
```

## Everything in one call

```bash
b4n1-audit describe ./my-repo
```

`describe` runs C4, architecture, patterns, metrics, tech-stack and API
extraction together — the fastest way to see what the tool knows about a
repository you have never opened.

## A report to hand to someone

```bash
b4n1-audit report ./my-repo
```

Writes `<target>/.b4n1_audit_reports/report.html` by default (`--output` picks
another path): one self-contained file, no CDN, no external request, opens on
an air-gapped machine.
