'use strict';
const { execFileSync } = require('child_process');
const BIN = process.env.B4N1_AUDIT_BIN || '/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit';
try {
  execFileSync(BIN, ['nonexistent-verb-xyz'], { encoding: 'utf8' });
  console.log('unexpected success');
  process.exit(1);
} catch (e) {
  console.log('exit (expect !=0):', e.status);
  console.log('OK');
}
