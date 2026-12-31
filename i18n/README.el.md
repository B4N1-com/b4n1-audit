<p align="center">
  <img src="b4n1_audit_presentation.png" alt="B4N1 Audit — security and code-quality scanner" width="100%" />
</p>

# b4n1-audit

Ασφάλεια και σαρωτής ποιότητας κώδικα — ένας εγγενής πυρήνας, λεπτά περιτυλίγματα για Python, JavaScript, Java, C#, Ruby, PHP και Go.

[English](README.md) · [Español](i18n/README.es.md) · [Deutsch](i18n/README.de.md) · [Français](i18n/README.fr.md) · [Italiano](i18n/README.it.md) · [Português (BR)](i18n/README.pt-BR.md) · [Русский](i18n/README.ru.md) · [العربية](i18n/README.ar.md) · [हिन्दी](i18n/README.hi.md) · [日本語](i18n/README.ja.md) · [한국어](i18n/README.ko.md) · [中文](i18n/README.zh-CN.md)

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](LICENSE)
[![PyPI](https://img.shields.io/pypi/v/b4n1-audit.svg)](https://pypi.org/project/b4n1-audit/)
[![PyPI downloads](https://img.shields.io/pypi/dm/b4n1-audit.svg)](https://pypi.org/project/b4n1-audit/)
[![Pepy downloads](https://img.shields.io/pepy/dt/b4n1-audit.svg)](https://pepy.tech/project/b4n1-audit)
[![npm](https://img.shields.io/npm/v/b4n1-audit.svg)](https://www.npmjs.com/package/b4n1-audit)
[![npm downloads](https://img.shields.io/npm/dm/b4n1-audit.svg)](https://www.npmjs.com/package/b4n1-audit)
[![NuGet](https://img.shields.io/nuget/v/b4n1.audit.svg)](https://www.nuget.org/packages/b4n1.audit)
[![NuGet downloads](https://img.shields.io/nuget/dt/b4n1.audit.svg)](https://www.nuget.org/packages/b4n1.audit)
[![RubyGems](https://img.shields.io/gem/v/b4n1-audit.svg)](https://rubygems.org/gems/b4n1-audit)
[![Packagist](https://img.shields.io/packagist/v/b4n1/b4n1-audit.svg)](https://packagist.org/packages/b4n1/b4n1-audit)
[![Go Reference](https://pkg.go.dev/badge/github.com/B4N1-com/b4n1-audit/sdks/go.svg)](https://pkg.go.dev/github.com/B4N1-com/b4n1-audit/sdks/go)

> **📖 Πλήρες εγχειρίδιο — [b4n1-com.github.io/b4n1-audit](https://b4n1-com.github.io/b4n1-audit/)**

> **Σχετικά με την προειδοποίηση κακόβουλου λογισμικού npm (GHSA-84xf-82x2-m8g6 · OSV MAL-2026-21748):** είναι
> **ψευδώς θετικό**. Η συσκευασία είναι ένα λεπτό περιτύλιγμα — όχι `postinstall`, χωρίς δίκτυο στο
> χρόνος εγκατάστασης — και το δυαδικό περιέχει κανόνες ανίχνευσης σαρωτή (SQLi/XSS/OWASP
> μοτίβα) που σκόνταψαν ένα ευρετικό. Στοιχεία, αποδεικτικά στοιχεία και οι υποβληθείσες διαφορές:
> [b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware](https://b4n1.com/en/blog/b4n1-audit-secrets-false-positive-malware/).


Περιτύλιγμα Python για το `b4n1-audit` κινητήρα — ασφάλεια και ποιότητα κωδικού
σαρωτή που αποστέλλεται ως ενιαίο προμεταγλωττισμένο δυαδικό αρχείο. Το SDK είναι ένα λεπτό περιτύλιγμα:
κατά την πρώτη χρήση, κατεβάζει το δυαδικό αρχείο για την πλατφόρμα σας από την κυκλοφορία του GitHub
και επαληθεύει το SHA-256 του. Δεν υπάρχει τίποτα για μεταγλώττιση και κανένας εξωτερικός χρόνος εκτέλεσης.

## Εγκαθιστώ

```bash
pip install b4n1-audit
```

Απαιτεί Python ≥ 3.8. Το προμεταγλωττισμένο δυαδικό αρχείο γίνεται λήψη κατά την πρώτη χρήση (Linux x86_64/arm64/x86, macOS x86_64/arm64, Windows x86_64/x86).

## Γρήγορη εκκίνηση

```python
from b4n1audit import run, binary_path, AuditError

print(binary_path())          # resolved binary path (fails loud if none)
report = run("json", ".")     # dict/list parsed from JSON output
sarif  = run("sarif", ".")    # SARIF document as text
```

`run()` αυξάνει `AuditError` (με το stderr του δυαδικού) όταν η διαδικασία τερματίζεται
μη μηδενικό. Σειρά δυαδικής ανάλυσης: `B4N1_AUDIT_BIN` → προσωρινή μνήμη / λήψη έκδοσης GitHub → `PATH`.

## Τι σαρώνει

Το SDK εκθέτει την πλήρη επιφάνεια του κινητήρα, για παράδειγμα:

| Ρήμα | Σκοπός |
|------|---------|
| `scan` / `json` | Σάρωση καταλόγου, αναφορά JSON |
| `sarif` | Έξοδος SARIF για ενσωμάτωση CI |
| `cve-check` | Έλεγχος CVE εξάρτησης έναντι μιας ενσωματωμένης βάσης δεδομένων |
| `secrets` | Κλειδιά / διακριτικά API σε αρχεία και ιστορικό |
| `scan-ai` | Έλεγχοι έγκαιρης ένεσης, MCP και δηλητηρίασης αποθεμάτων |
| `memory` | Ζητήματα ασφάλειας μνήμης (διαρροές, UB, υπερχειλίσεις) |
| `semgrep` | Μηχανή κανόνων γρήγορης διαδρομής |
| `report` | Αυτόνομη αναφορά HTML |

```bash
# via the resolved binary directly
python -c "from b4n1audit import binary_path; import sys; print(binary_path())"
$(python -c "from b4n1audit import binary_path; print(binary_path())") scan .
```

## Αδεια

Διανέμεται υπό την άδεια Business Source 1.1 (BUSL-1.1) συν μια άδεια χρήσης για
το δυαδικό του κινητήρα. Ο πηγαίος κώδικας είναι αποκλειστικός.
