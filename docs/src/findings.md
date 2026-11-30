# What It Finds

Findings are grouped by the question they answer. Each one carries a severity, a
location (`file:line`), a rule identifier and a **stable fingerprint**.

## Data-flow vulnerabilities

The core of the tool. A call graph is built over the repository — Rust through
its own parser, Python, JavaScript, TypeScript, Go, PHP and C through
tree-sitter — and the scanner looks for paths from a **source** (user input,
environment, file, network) to a **sink** (command execution, SQL, path
building, deserialization). Sanitizers cut the path, so a value that passed
through an escaping function does not raise a finding.

Both directions are followed: input reaching a sink, and a function's return
value carrying tainted data back to a caller.

## Secrets

API keys, tokens and private keys in the working tree **and in git history** —
because a key deleted in the last commit is still readable in the commit before
it.

## Dependencies

`cve-check` matches the dependency set against an embedded advisory database, so
the check works offline; `sync-cve` refreshes that database when you want it
newer than the binary.

## AI and agent surfaces

`scan-ai` looks for the failure modes that appear when a repository is consumed
by an agent: prompt injection in files the agent will read, MCP server
misconfiguration, and repository poisoning — instructions hidden in
documentation that a model would follow.

## Memory safety and performance

Leaks, undefined behaviour and buffer handling; and performance anti-patterns
(accidental quadratic loops, repeated allocation in hot paths, blocking calls in
async code).

## Architecture and code quality

The `arch`, `patterns`, `metrics`, `tech-stack` and `api` verbs answer a
different question — is this codebase getting harder to change? Layers,
coupling, SOLID violations, duplication, complexity hotspots, and the REST
surface it exposes.

This is why the tool reports **hygiene** findings separately from **security**
findings: `ratchet --strict` is the only place they become a gate.

## Correlation and deduplication

Several scanners can report the same defect. `correlate` merges them by
fingerprint and keeps the provenance, so one problem is one line in the report
with a list of who saw it — not five lines that look like five problems.

## Determinism

The same tree produces the same findings, in the same order, with the same
fingerprints, on any machine. Fingerprints are anchored to the sink's relative
path, line and rule, so a checkout in a different directory does not change
them — that is what makes "fixed" versus "new" a real measurement.
