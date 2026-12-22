#!/usr/bin/env python3
"""Leak Watch: find leaked credentials, vault a rotated key and record telemetry.

Uses three published SDKs (thin wrappers around precompiled binaries):

  b4n1-audit     0.3.6  scans a folder and returns findings as JSON
  b4n1-secrets   0.1.8  creates an encrypted vault and round-trips one secret
  b4n1-telemetry 0.1.4  sends one event per finding and reads them back

On first use each SDK downloads the binary for this platform from its GitHub
release, verifies its SHA-256 against SHA256SUMS and caches it.
"""

from __future__ import annotations

import argparse
import json
import os
import time
import urllib.parse
import urllib.request
import uuid

import b4n1_telemetry
import b4n1audit
from b4n1secrets import SecretsClient


def scan_repo(repo: str) -> list:
    findings = b4n1audit.run("json", repo)
    if not isinstance(findings, list):
        raise SystemExit("b4n1-audit did not return a JSON list")
    return findings


def vault_roundtrip(vault_dir: str, passphrase: str, key: str, value: str) -> dict:
    os.makedirs(vault_dir, exist_ok=True)
    client = SecretsClient()
    steps = {}
    for name, call in (
        ("init", lambda: client.init(vault_dir, passphrase)),
        ("unlock", lambda: client.unlock(vault_dir, passphrase)),
        ("set", lambda: client.set(vault_dir, key, value, tags=["leak-watch"])),
    ):
        result = call()
        steps[name] = result.returncode
        if result.returncode != 0:
            raise SystemExit(
                "b4n1-secrets %s failed rc=%s: %s"
                % (name, result.returncode, result.stderr)
            )
    read_back = client.get(vault_dir, key)
    steps["get_match"] = read_back == value
    closed = client.close(vault_dir)
    steps["close"] = closed.returncode
    if closed.returncode != 0:
        raise SystemExit("b4n1-secrets close failed rc=%s" % closed.returncode)
    return {"steps": steps, "match": read_back == value, "value_length": len(value)}


def send_events(app: str, findings: list, correlation_id: str) -> dict:
    client = b4n1_telemetry.init(app=app)
    for finding in findings:
        b4n1_telemetry.capture(
            "leaked credential detected: %s %s" % (finding["id"], finding["name"]),
            level="error",
            module="leak-watch",
            data={
                "rule": finding["id"],
                "severity": finding["severity"],
                "file": finding["file"],
                "line": finding["line"],
                "fingerprint": finding["fingerprint"],
            },
            correlation_id=correlation_id,
        )
    flushed = b4n1_telemetry.flush(5.0)
    stats = client.stats
    query = urllib.parse.urlencode(
        {"app": app, "correlation_id": correlation_id, "limit": 100}
    )
    with urllib.request.urlopen("%s/api/v1/events?%s" % (client.url, query), timeout=5) as resp:
        body = json.load(resp)
    return {
        "flushed": flushed,
        "sent": stats["sent"],
        "failed": stats["failed"],
        "dropped": stats["dropped"],
        "stored": body.get("count", 0),
        "collector_url": client.url,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description="Leak Watch demo")
    parser.add_argument("--repo", required=True, help="folder to scan")
    parser.add_argument("--vault", required=True, help="vault directory")
    parser.add_argument("--app", default="leak-watch-demo")
    parser.add_argument(
        "--passphrase",
        default=os.environ.get("LEAKWATCH_VAULT_PASSPHRASE", "demo-passphrase"),
    )
    parser.add_argument(
        "--rotated-key",
        default=os.environ.get("LEAKWATCH_ROTATED_KEY", "rotated-demo-key-0001"),
    )
    args = parser.parse_args()

    t0 = time.perf_counter()
    findings = scan_repo(args.repo)
    scan_s = round(time.perf_counter() - t0, 3)

    t0 = time.perf_counter()
    vault = vault_roundtrip(
        args.vault, args.passphrase, "LEAKWATCH_ROTATED_KEY", args.rotated_key
    )
    vault_s = round(time.perf_counter() - t0, 3)

    correlation_id = "leak-watch-" + uuid.uuid4().hex[:8]
    t0 = time.perf_counter()
    telemetry = send_events(args.app, findings, correlation_id)
    telemetry_s = round(time.perf_counter() - t0, 3)

    summary = {
        "findings": len(findings),
        "critical": sum(1 for f in findings if f.get("severity") == "Critical"),
        "rules": sorted(f["id"] for f in findings),
        "vault_roundtrip": vault["match"],
        "vault_value_length": vault["value_length"],
        "events_stored": telemetry["stored"],
        "events_sent": telemetry["sent"],
        "correlation_id": correlation_id,
        "timings_s": {
            "scan": scan_s,
            "vault": vault_s,
            "telemetry": telemetry_s,
        },
    }
    print(json.dumps(summary, indent=2))
    ok = (
        summary["findings"] >= 1
        and summary["critical"] >= 1
        and summary["vault_roundtrip"]
        and telemetry["flushed"]
        and telemetry["stored"] == len(findings)
    )
    return 0 if ok else 1


if __name__ == "__main__":
    raise SystemExit(main())
