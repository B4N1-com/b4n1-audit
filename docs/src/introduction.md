# Introduction

b4n1-audit is a security and code-quality scanner that understands **how data
moves** through a repository, not just which strings appear in which files. It
builds a call graph over the whole target and reports source→sink flows —
user-controlled input reaching a dangerous call — across files, with
sanitizer-aware cuts.

One portable binary. No runtime dependencies, no service, no model in the
default path.

## Why data flow instead of pattern matching

A grep-based scanner flags `exec(` in a file and calls it a vulnerability, then
flags the same line in a test fixture, and misses the case where the dangerous
call is three files away from the input. Every one of those mistakes costs the
same thing: the team stops reading the output.

b4n1-audit answers a narrower, answerable question — *can data from here reach
there?* — and gives each answer a stable fingerprint, so "this was fixed" and
"this is new" are diffable facts instead of a wall of repeated text.

## Deterministic by default

Scoring, triage and correlation are reachability math over a call graph, not a
model's opinion. A model can be layered on top (`--triage-model`), but it only
ever **suppresses** a finding the deterministic pass kept, and only when it is
confident. Two runs over the same tree produce the same findings, in the same
order, with the same fingerprints — which is the property that makes a scanner
usable as a gate.

## What you get out of it

| Output | For |
|---|---|
| text | a person reading a terminal |
| `--json` | a script, a dashboard, another tool |
| SARIF | a code-scanning tab or an existing CI pipeline |
| a sealed bundle + Merkle proof | evidence that a scan happened and what it saw |
| an HTML report | a self-contained artifact to hand to someone else |

## Next

- [Quick Start](quickstart.md) — first scan in one command.
- [What It Finds](findings.md) — the finding families.
- [CI Integration](ci.md) — severity gates, baselines and ratchets.
