---
type: Procedure
title: "Link a code repository"
description: "How to connect new or existing code to this product, and disconnect it."
kind: rule
iso_kind: normative
iso_27001: "A.8.4"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Link a code repository

**What it is:** How to connect new or existing code to this product, and disconnect it.\
**Why it exists:** People and agents working in the code won't find these rules by themselves.\
**Create it when:** The code is in a different repository from these documents.\
**Update it when:** Someone working in the code missed a rule from here.\
**Easy to get wrong:** Copying the rules into the code repository, where they go out of date.\
**Goes with:** [Repositories and access](../framework/repositories.md), [workflow](workflow.md).

## Link it

1. Add it to [repositories and access](../framework/repositories.md), with its owner and readers.
2. Copy the files in [`templates/code-repository`](../../templates/code-repository/README.md) into it.
   Its README says where each one goes and what to fill in.
3. Add it to the product's Project.
4. Set its rules for `main`: changes only by pull request, and require the *Ticket link* check.
5. Finish one small ticket there, from start to end, to prove the link works.

## If the code already exists

- Don't document the past. Record the risks and decisions people already know still matter.
- Keep its own conventions. If one clashes with a rule here, raise a question; don't quietly change
  either.
- Use the rules for new work from now on. Older open work gets a ticket when someone picks it up.

## Unlink it

1. Finish, move or close its open tickets.
2. Close or hand over the risks that are only about it.
3. Remove the files you copied, and its line in
   [repositories and access](../framework/repositories.md).
4. Check who still has access to it.
