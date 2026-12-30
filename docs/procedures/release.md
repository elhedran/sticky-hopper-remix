---
type: Procedure
title: "Release"
description: "How work reaches users, and how to undo it."
kind: rule
iso_kind: normative
iso_27001: "A.8.32"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Release

**What it is:** How work reaches users, and how to undo it.\
**Why it exists:** Releasing is hard to undo, so nobody should be working out the steps on the day.\
**Create it when:** Before the first release.\
**Update it when:** A release went wrong, or needed a step that isn't here.\
**Easy to get wrong:** Finding out how to undo it after it breaks.\
**Goes with:** [Incidents](incidents.md), [risk levels](../framework/risk-levels.md).

Releasing to users is always at the "ask first" level.

1. **Check it is ready.** Every ticket in it is closed with evidence, and no open risk says it must
   be done before this release.
2. **Write the notes** as a draft GitHub Release: what changed, and which features are sketches.
3. **Say how to undo it:** TODO: the steps, and who can do them. Try them once before the first
   release.
4. **Get approval** from the person in the [role table](../framework/roles.md#who-decides), as a
   comment on the release ticket.
5. **Release:** TODO: the steps.
6. **Check that it works** for users: TODO: what to look at, and for how long. If it doesn't, undo it
   and follow [incidents](incidents.md).
