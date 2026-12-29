'use strict';
const { execFileSync } = require('child_process');
const BIN = process.env.B4N1_AUDIT_BIN || '/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit';
const out = execFileSync(BIN, ['--version'], { encoding: 'utf8' });
console.log('version:', out.trim());
console.assert(out.trim().length > 0);
console.log('OK');
