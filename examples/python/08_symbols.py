"""b4n1-audit example 8: symbols."""
import subprocess, tempfile, os
BIN = "/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit"
d = tempfile.mkdtemp()
p = os.path.join(d, "main.rs")
with open(p, "w") as f:
    f.write("fn hello() {}\nfn main() {}")
r = subprocess.run([BIN, "symbols", p], capture_output=True, text=True)
print("symbols:", (r.stdout or r.stderr).strip()[:120])
print("OK")
