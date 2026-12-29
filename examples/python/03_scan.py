"""b4n1-audit example 3: scan a directory."""
import subprocess, tempfile, os
BIN = "/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit"
d = tempfile.mkdtemp()
with open(os.path.join(d, "main.rs"), "w") as f:
    f.write("fn main() { println!(\"hi\"); }")
r = subprocess.run([BIN, "scan", d], capture_output=True, text=True)
print("scan exit:", r.returncode)
print((r.stdout or r.stderr).strip()[:120])
print("OK")
