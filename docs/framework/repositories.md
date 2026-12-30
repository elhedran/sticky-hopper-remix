---
type: Framework
title: "Repositories and access"
description: "Which repositories belong to this product, and who can reach each one."
kind: rule
iso_kind: normative
iso_27001: "A.5.9, A.5.15"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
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
| This one | Rules, roles, requirements, risks, decisions, outcomes, slices and questions | TODO | TODO | TODO |
| TODO: a code repository | Code, its own conventions, tasks, pull requests, tests and evidence | TODO | TODO | TODO |

## External teams

- Anyone who builds from a requirement can read this repository, because issues only link to it.
- If a risk or decision is too sensitive for some readers, keep it in a place they can't reach and
  list it here as "Kept elsewhere", with its owner. Their ticket says what to do about it, without
  the detail.
