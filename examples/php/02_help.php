<?php
$bin = "/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit";
$out = trim(shell_exec(escapeshellarg($bin) . " --help 2>&1"));
echo "help lines: " . count(explode("\n", $out)) . "\n";
echo "OK\n";
