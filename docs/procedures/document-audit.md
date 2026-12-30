---
type: Procedure
title: "Audit for stale documents"
description: "A regular check that documents still match reality."
kind: rule
iso_kind: normative
iso_27001: "9.2, A.5.1"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Audit for stale documents

**What it is:** A regular check that documents still match reality.\
**Why it exists:** Documents go out of date without anyone noticing.\
**Create it when:** We pass 20 filled-in documents, or a stale one misleads someone.\
**Update it when:** An audit missed something, or found nothing worth its time.\
**Easy to get wrong:** Letting the agent that wrote it check it.\
**Goes with:** [Document rules](../framework/document-rules.md), [corrective action log](../records/corrective-actions.md).

**Not yet in use.** When you start using it, update its line in the [controls list](../framework/controls.md).

Start with once a month:

1. An agent that didn't write the documents lists the mismatches: past their review date, no
   owner, or not what really happens.
2. A person decides what to change. If a document and reality disagree, either could be wrong.
3. A mismatch that keeps coming back goes in the corrective action log.

A scheduled check already opens an issue when a document passes its review date. This audit is for
what a date can't show.
