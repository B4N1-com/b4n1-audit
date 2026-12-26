# Leak Watch

A small runnable example that combines three published SDKs:

- **b4n1-audit** (0.3.7) scans a folder and returns the findings as JSON.
- **b4n1-secrets** (0.1.8) creates an encrypted vault and round-trips a rotated key.
- **b4n1-telemetry** (0.1.4) sends one event per finding and reads them back from the local collector.

Each SDK is a thin package: on first use it downloads the precompiled binary for
the platform from its GitHub release, checks the SHA-256 against `SHA256SUMS` and
caches it.

## Install

```bash
python3 -m venv .venv
. .venv/bin/activate
pip install b4n1-audit==0.3.7 b4n1-secrets==0.1.8 b4n1-telemetry==0.1.4
```

## Run

```bash
mkdir -p demo-app/src
cat > demo-app/src/settings.py <<'EOF'
STRIPE_SECRET = "sk_live_51H8xQ2eZvKYlo2C9fakeExampleKey0001"
GITHUB_TOKEN = "ghp_fakeExampleToken000000000000000000000000"
api_key = "demo-hardcoded-api-key-1234567890"
EOF
python leak_watch.py --repo demo-app --vault vault-demo --app leak-watch-demo
```

The last line is a JSON summary with the findings, the vault round-trip result
and the events stored by the collector.

## Verify everything live

`verify.sh` creates a clean virtual environment, installs the three SDKs from
PyPI, downloads the GitHub release assets and checks `SHA256SUMS`, runs the demo
with cold and warm caches, and asserts the measured results:

```bash
bash verify.sh
```

Exit code `0` and `ALL_CHECKS_PASSED` mean every check passed.
