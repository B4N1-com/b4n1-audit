# b4n1-audit SDK — one engine, seven wrappers, no binaries in the package

Reference implementation of the **binary-less delivery model** (task
`436956c3`, parent `b4945574`): every published package carries **only the
thin wrapper**. On first use the wrapper downloads the engine asset for the
host platform from the GitHub release of tag `v<version>`, verifies its
SHA-256 against the `SHA256SUMS` of the **same tag**, caches it, and from then
on reuses the cache without touching the network.

Nothing about the engine lives in the packages: a wheel, tarball, gem,
composer package, Go module, jar or nupkg contains only code that locates,
verifies and invokes `b4n1-audit`.

## Layout

| Language | Package | Wrapper entry point |
|----------|---------|---------------------|
| Python | `b4n1-audit` (PyPI) | `python/b4n1audit/_resolve.py` |
| JavaScript | `b4n1-audit` (npm) | `javascript/src/binary.js` |
| Ruby | `b4n1-audit` (RubyGems) | `ruby/lib/b4n1audit.rb` |
| PHP | `b4n1/b4n1-audit` (Packagist) | `php/src/Resolver.php` |
| Go | `github.com/B4N1-com/b4n1-audit/sdks/go` | `go/main.go` |
| Java | `com.b4n1:b4n1-audit` (Maven Central) | `java/src/main/java/com/b4n1/audit/Resolver.java` |
| C# | `b4n1.audit` (NuGet) | `csharp/src/Resolver.cs` |

The same resolution contract is implemented once per language because each
runtime has its own HTTP, hashing and filesystem APIs. The **contract** is
identical; see below.

## Resolution order (identical in all seven wrappers)

1. **`B4N1_AUDIT_BIN`** — the explicit offline door. If the path does not
   exist the call fails with `audit-binary-not-found`; it never falls back to
   another candidate.
2. **Verified cache** — `<cache-root>/b4n1/b4n1-audit/<version>/<platform>/`
   holding the asset plus its `SHA256SUMS`. Reuse re-verifies the hash locally
   and needs no network.
3. **Download** — `<base>/v<version>/b4n1-audit-<platform>[.exe]` and
   `<base>/v<version>/SHA256SUMS`, where `<base>` is
   `https://github.com/B4N1-com/b4n1-audit/releases/download`. The SHA-256 is
   checked **before** the file is moved into place or executed. A corrupt
   cache entry is discarded and re-downloaded.

There is no `PATH` lookup and no silent fallback: a wrapper that cannot resolve
the engine says exactly which file is missing and where it belongs.

## Environment gates

| Variable | Meaning |
|----------|---------|
| `B4N1_AUDIT_BIN` | Explicit engine path; wins over everything |
| `B4N1_AUDIT_CACHE_DIR` | Overrides the cache **root** (default: `XDG_CACHE_HOME` / `~/.cache`, `~/Library/Caches` on macOS, `%LOCALAPPDATA%` on Windows) |
| `B4N1_AUDIT_RELEASE_BASE_URL` | Overrides the release base URL (tests, mirrors) |

## Typed errors

Every failure carries a stable `audit-*` prefix:

| Code | When |
|------|------|
| `audit-binary-not-found` | `B4N1_AUDIT_BIN` points at a missing file (no fallback) |
| `audit-unsupported-platform` | Host is not one of the published platforms; the message lists them |
| `audit-download-failed` | No network or the release/tag does not exist yet; the message names the file, the source and the cache destination |
| `audit-checksum-missing` | `SHA256SUMS` for the tag does not list the asset |
| `audit-checksum-mismatch` | Downloaded bytes do not match `SHA256SUMS`; **nothing is executed** |

## Platform matrix

| Platform | Rust target | Release asset |
|----------|-------------|---------------|
| `linux-amd64` | `x86_64-unknown-linux-musl` | `b4n1-audit-linux-amd64` |
| `linux-arm64` | `aarch64-unknown-linux-musl` | `b4n1-audit-linux-arm64` |
| `linux-ia32` | `i686-unknown-linux-musl` | `b4n1-audit-linux-ia32` |
| `macos-x64` | `x86_64-apple-darwin` | `b4n1-audit-macos-x64` |
| `macos-arm64` | `aarch64-apple-darwin` | `b4n1-audit-macos-arm64` |
| `windows-amd64` | `x86_64-pc-windows-gnu` | `b4n1-audit-windows-amd64.exe` |
| `windows-ia32` | `i686-pc-windows-gnu` | `b4n1-audit-windows-ia32.exe` |

Linux builds are static (musl). macOS cross builds need the SDK in
`~/.b4n1/sdks/MacOSX.sdk` (`bash cli.sh zig sdk-ensure`).

## Building the release assets

The only sanctioned build path is `sdks/scripts/build-platform.sh`; it writes
the asset, its `.meta` sidecar and a sorted `SHA256SUMS` into
`sdks/b4n1-audit/release-assets/` (gitignored):

```bash
bash sdks/scripts/build-platform.sh b4n1-audit linux-amd64
bash sdks/scripts/build-platform.sh b4n1-audit windows-amd64
# ... one invocation per platform in BIN_PLATFORMS
```

Upload **every** asset plus `SHA256SUMS` to the `v<version>` GitHub release
**before** publishing the packages: the packages resolve only against the tag
that matches their own version.

## Usage

```python
from b4n1audit import run
report = run("json", "--path", ".")     # dict/list when the engine emits JSON
```

```javascript
const { run } = require("b4n1-audit");
const report = run("json", "--path", ".");
```

Errors from the engine (exit ≠ 0) surface as typed exceptions carrying the
stderr; nothing is swallowed.

## Testing

```bash
bash cli.sh test sdk-audit-wrappers
```

The suite runs a local release fixture over HTTP (`B4N1_AUDIT_RELEASE_BASE_URL`)
and proves, per language, the four mandatory states: empty cache downloads and
executes, a full cache works with the release unreachable, a bad checksum fails
without executing, and `B4N1_AUDIT_BIN` wins. It then installs each packaged
artifact and runs that language's native suite. No external network is used.

## Rules for the wrapper

- The wrapper contains no scanning logic: resolve, invoke, parse.
- Engine exit ≠ 0 becomes a typed exception with the stderr (§5).
- The SDK version is independent of the crate version; the wrapper asks for the
  tag that matches its own `VERSION` constant.
- Zero-Rust (§10h): no `.rs`, internal `Cargo.toml` or token ever enters a
  published package.
