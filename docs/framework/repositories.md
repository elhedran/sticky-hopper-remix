---
type: Framework
title: "Repositories and access"
description: "Which repositories belong to this product, and who can reach each one."
kind: rule
iso_kind: normative
iso_27001: "A.5.9, A.5.15"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Repositories and access

**What it is:** Which repositories belong to this product, and who can reach each one.\
**Why it exists:** GitHub controls reading by repository, not by folder. Keeping documents and code
apart lets them have different readers.\
**Create it when:** Setting up.\
**Update it when:** A code repository is [linked or unlinked](../procedures/link-code-repository.md),
or someone's access changes.\
**Easy to get wrong:** Forgetting who can read the risks.\
**Goes with:** [Role and approval table](roles.md).

| Repository | What it holds | Owner | Who can read it | Who can change it |
| --- | --- | --- | --- | --- |
| This one | Everything: rules, records, issues, and the mod's code, tests and evidence | `human:elhedran` | Anyone. It is public | `human:elhedran`, and Claude acting for them |

Rules and code share this repository because one person works on it. Split them when a second code
repository appears, or when someone should see one but not the other.

## External teams

- Anyone who builds from a requirement can read this repository, because issues only link to it.
- If a risk or decision is too sensitive for some readers, keep it in a place they can't reach and
  list it here as "Kept elsewhere", with its owner. Their ticket says what to do about it, without
  the detail.
