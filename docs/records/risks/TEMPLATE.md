---
type: Risk
id: R-NNNN                  # the number of its issue, such as R-0042
# Agent or person fills in:
title: "TODO: the risk, in one line"
description: "What could go wrong, what is known about it, and how it was closed."  # replace with one sentence
raised_by: "TODO: an id from roles.md"
# Agent proposes, owner confirms:
level: "TODO: Low, Medium or High"
level_reason: "TODO: why"
level_date: "TODO: such as 2027-01-15"
level_confirmed_by: ""      # the owner
# Owner fills in:
owner: "TODO: the human who decides, such as human:name"
response: Undecided         # Undecided | Fix now | Guard against it | Plan it | Accept it
must_be_done_before: ""     # required for Plan it
responsible: ""             # who does the work, human or AI
accepted_by: ""             # required for Accept it: who the risk limits allow
closed_by: ""               # a named human who checked the proof
closed_on: ""
stale_after: "TODO: when the owner looks at it again, such as 2027-06-30T00:00:00Z"
# Change these together:
risk_status: New            # New | Open (response decided) | Closed
status: draft               # follows it: New = draft, Open and Closed = stable
kind: rule                  # rule until closed, then proof
iso_kind: normative         # normative until closed, then evidential
iso_27001: "6.1.3 e, 8.2, 8.3"
---

> **What it is:** Every risk found, what is known about it, and how it was closed.\
> **Easy to get wrong:** Closing a risk because someone said it was done.\
> **Goes with:** [Risk treatment process](../../procedures/risk-treatment.md).\
> One file per risk. If you don't know something, leave its TODO and carry on. Delete this block
> in your copy.

# What we know

TODO: what could happen, what you saw, and any options or draft plan.

# Response

The owner writes why they chose this response. If it is "Accept it", say why that is worth it.

# Proof it's closed

What will show it is closed. When it is, a link to the result.
