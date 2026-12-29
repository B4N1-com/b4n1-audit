"""b4n1-audit example 6: tech stack."""
import subprocess, tempfile, os
BIN = "/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit"
d = tempfile.mkdtemp()
with open(os.path.join(d, "Cargo.toml"), "w") as f:
    f.write('[package]\nname = "x"\nversion = "0.1.0"\n')
r = subprocess.run([BIN, "tech-stack", d], capture_output=True, text=True)
print("tech-stack:", (r.stdout or r.stderr).strip()[:120])
print("OK")
