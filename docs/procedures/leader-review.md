---
type: Procedure
title: "Leader review"
description: "How leaders look at the whole picture, and what comes out of it."
kind: rule
iso_kind: normative
iso_27001: "9.3"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Leader review

**What it is:** How leaders look at the whole picture, and what comes out of it.\
**Why it exists:** Many documents wait for something to happen. Someone has to notice that it has.\
**Create it when:** Setting up.\
**Update it when:** Something went unnoticed that a review should have caught.\
**Easy to get wrong:** Discussing everything and changing nothing.\
**Goes with:** [Controls list](../framework/controls.md), [risk list](../records/risks/index.md).

The accountable leader runs it every three months, and before the first release. Open an issue called
"Leader review" with the date, copy in this list, and work through it:

- [ ] **Direction:** do the [principles](../policy/principles.md) still hold?
- [ ] **Controls:** has anything in "Revisit when" happened? If so, open a ticket to start using that
      document.
- [ ] **Risks:** are any undecided or past their date? Are the
      [risk limits](../framework/risk-levels.md#risk-limits) still right?
- [ ] **Waiting:** which questions and claims are stuck, and why?
- [ ] **Mistakes:** do any `went-wrong` issues share a cause?
- [ ] **Sketches:** are any past their review date?
- [ ] **Above us:** have any [organization policies](../framework/organization.md) changed? Does
      anything clash with another product?
- [ ] **Access:** does everyone still need what they have?

Whatever is decided goes in the file it affects, by pull request. Close the issue with links to those
changes, or with "No changes". The closed issue is the record.
