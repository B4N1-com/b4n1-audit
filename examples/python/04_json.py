"""b4n1-audit example 4: json output."""
import subprocess, tempfile, os
BIN = "/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit"
d = tempfile.mkdtemp()
with open(os.path.join(d, "main.rs"), "w") as f:
    f.write("fn main() { println!(\"hi\"); }")
r = subprocess.run([BIN, "json", d], capture_output=True, text=True)
print("json lines:", len((r.stdout or r.stderr).splitlines()))
print("OK")
