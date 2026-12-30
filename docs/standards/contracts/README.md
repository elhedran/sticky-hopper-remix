---
type: Standard
title: "Contracts"
description: "What must be true wherever two parts of the solution meet, such as an API or a file format."
kind: rule
iso_kind: normative
iso_27001: "A.8.28, 7.5.1 b"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Contracts

**What it is:** What must be true wherever two parts of the solution meet, such as an API or a file format.\
**Why it exists:** Two parts built at the same time only fit if both rely on the same promise.\
**Create it when:** Two parts of the solution disagree about what the other promised.\
**Update it when:** A promise changes. Tell its users first.\
**Easy to get wrong:** Repeating what a tool already enforces.\
**Goes with:** [Principles](../../policy/principles.md), automated checks.

**Not yet in use.** When you start using it, update its line in the [controls list](../../framework/controls.md).

Start with one file per contract in this folder, for the one that was last misunderstood. Give
it the fields in the [document rules](../../framework/document-rules.md), and say:

- who provides it and who uses it
- what each side can rely on
- how a change is announced

If a tool already holds the contract, such as an API schema, link to it instead of copying it.
