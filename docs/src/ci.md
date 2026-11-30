# CI Integration

A scanner is only worth its runtime if it can fail a build for the right reason
and stay quiet otherwise. Three flags and one file do that.

## The gate

```bash
b4n1-audit json . --fail-on-severity high --max-findings 50
```

Exit `1` when the worst finding is at least `high`, or when there are more than
50 findings of any severity. If the job should publish results as well, write
the JSON to a file and keep the exit code:

```bash
b4n1-audit json . --fail-on-severity high > audit.json
status=$?
# upload audit.json, then:
exit $status
```

## The ratchet (recommended for an existing codebase)

A codebase with years of history will not pass a strict gate on day one, and a
gate nobody can pass is a gate everybody disables. Freeze today, compare
tomorrow:

```bash
# once, on the current state
b4n1-audit json . > audit.json
b4n1-audit baseline audit.json

# every run after that
b4n1-audit json . > audit.json
b4n1-audit ratchet audit.json --baseline .b4n1/audit-baseline.json
```

Exit `1` only for findings that are **new**. Commit the baseline file: it is the
record of the debt you accepted, and it makes every later increase visible in a
diff.

## SARIF

```bash
b4n1-audit sarif . > audit.sarif
```

SARIF puts the findings in a code-scanning view with the right file and line, so
a reviewer sees the problem where it lives instead of in a log.

## Evidence that the scan happened

```bash
b4n1-audit json . --notarize --identity ci@example.com
```

Writes a Merkle-DAG proof under `.b4n1/proofs/`: what was scanned, when, by
whom, and a root hash that changes if the result changes. Keep it as the
artifact of the run — `seal` and `verify` check a bundle later, on any machine.

## Enforcing consistency over time

`ratchet` compares runs; `correlate` merges scanners; `inventory` answers a
different question — is everything that should be registered actually active?
Run it on a schedule so a component that quietly stops being audited shows up as
a mismatch instead of as silence.

## A full pipeline in one binary

There is no service to start, no database to seed and no network to reach: the
job is one binary invocation, which is why it fits in a pre-commit hook
(`install-hook`) as well as in a pipeline.
