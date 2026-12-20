#!/usr/bin/env bash
# Live verification of the Leak Watch demo and of every install command in the
# post. It installs the three SDKs from PyPI in a clean venv, verifies the
# GitHub release assets against SHA256SUMS, runs the demo twice (cold cache and
# warm cache) and asserts the measured results. Exit 0 only when all checks pass.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WORK="$(mktemp -d /tmp/leak-watch-verify.XXXXXX)"
trap 'rm -rf "$WORK"' EXIT
cd "$WORK"

# The versions shown in the post.
AUDIT_VER=0.3.5
SECRETS_VER=0.1.8
TELEMETRY_VER=0.1.4

echo "== 1. Install from PyPI (clean venv) =="
PY=python3
command -v python3.10 >/dev/null 2>&1 && PY=python3.10
"$PY" -m venv .venv
. .venv/bin/activate
T0=$(date +%s%N)
pip install -q --disable-pip-version-check \
    "b4n1-audit==$AUDIT_VER" \
    "b4n1-secrets==$SECRETS_VER" \
    "b4n1-telemetry==$TELEMETRY_VER"
T1=$(date +%s%N)
INSTALL_SECONDS=$(awk -v a="$T0" -v b="$T1" 'BEGIN{printf "%.2f", (b-a)/1000000000}')
echo "METRIC install_seconds=$INSTALL_SECONDS"
pip list --format=freeze | grep -E '^b4n1-(audit|secrets|telemetry)==' | sort

echo "== 2. Install assets from GitHub releases + verify SHA256SUMS =="
for spec in \
    "b4n1-audit:$AUDIT_VER:b4n1-audit-linux-amd64" \
    "b4n1-secrets:$SECRETS_VER:b4n1secrets-linux-amd64" \
    "b4n1-telemetry:$TELEMETRY_VER:telemetry-server-linux-amd64"
do
    IFS=: read -r name ver asset <<< "$spec"
    dir="gh/$name-$ver"
    mkdir -p "$dir"
    base="https://github.com/B4N1-com/$name/releases/download/v$ver"
    curl -fsSL "$base/$asset" -o "$dir/$asset"
    curl -fsSL "$base/SHA256SUMS" -o "$dir/SHA256SUMS"
    (cd "$dir" && grep "  $asset$" SHA256SUMS > SHA256SUMS.asset && sha256sum -c SHA256SUMS.asset >/dev/null)
    sum=$(sha256sum "$dir/$asset" | awk '{print $1}')
    size=$(stat -c%s "$dir/$asset")
    echo "METRIC github_asset=$name@$ver name=$asset bytes=$size sha256=$sum verified=yes"
done

echo "== 3. Create a toy repo with three fake credentials =="
mkdir -p demo-app/src
cat > demo-app/src/settings.py <<'EOF'
# Demo app settings (example only — these keys are fake)
STRIPE_SECRET = "sk_live_51H8xQ2eZvKYlo2C9fakeExampleKey0001"
GITHUB_TOKEN = "ghp_fakeExampleToken000000000000000000000000"
api_key = "demo-hardcoded-api-key-1234567890"
EOF
cat > demo-app/src/README.md <<'EOF'
# Demo service
This is an intentionally small example repository.
EOF

# Fresh caches: the SDKs must download their binaries from GitHub on first use.
export B4N1_AUDIT_CACHE_DIR="$WORK/cache/audit"
export B4N1_SECRETS_CACHE_DIR="$WORK/cache/secrets"
export B4N1_TELEMETRY_CACHE_DIR="$WORK/cache/telemetry"
export B4N1_TELEMETRY_LOCAL_SERVER=1

echo "== 4. Run leak_watch.py (cold cache) =="
python "$HERE/leak_watch.py" --repo demo-app --vault vault-cold --app leak-watch-demo > cold.json
cat cold.json

echo "== 5. Run leak_watch.py again (warm cache) =="
python "$HERE/leak_watch.py" --repo demo-app --vault vault-warm --app leak-watch-demo > warm.json
cat warm.json

echo "== 6. Assert measured results and print metrics =="
python - <<'PY'
import json
cold = json.load(open("cold.json"))
warm = json.load(open("warm.json"))
for label, run in (("cold", cold), ("warm", warm)):
    assert run["findings"] == 2, (label, run)
    assert run["critical"] == 2, (label, run)
    assert run["rules"] == ["SEC-002", "SEM-SEC007"], (label, run)
    assert run["vault_roundtrip"] is True, (label, run)
    assert run["events_stored"] == 2, (label, run)
    assert run["events_sent"] == 2, (label, run)
    t = run["timings_s"]
    print(f"METRIC run={label} findings={run['findings']} critical={run['critical']} vault_roundtrip={run['vault_roundtrip']} events_stored={run['events_stored']} scan_s={t['scan']} vault_s={t['vault']} telemetry_s={t['telemetry']}")
PY
echo "== 7. Verify cached binaries downloaded by the SDK resolvers =="
for spec in \
    "audit:$B4N1_AUDIT_CACHE_DIR:b4n1/b4n1-audit/0.3.5/linux-amd64/b4n1-audit-linux-amd64" \
    "secrets:$B4N1_SECRETS_CACHE_DIR:b4n1/b4n1-secrets/0.1.8/linux-amd64/b4n1secrets-linux-amd64" \
    "telemetry:$B4N1_TELEMETRY_CACHE_DIR:b4n1/b4n1-telemetry/0.1.4/linux-amd64/telemetry-server-linux-amd64"
do
    IFS=: read -r label root rel <<< "$spec"
    if [ -f "$root/$rel" ]; then
        echo "METRIC resolver_cache=$label bytes=$(stat -c%s "$root/$rel") present=yes"
    else
        echo "METRIC resolver_cache=$label present=no"
        exit 1
    fi
done
echo "ALL_CHECKS_PASSED"
