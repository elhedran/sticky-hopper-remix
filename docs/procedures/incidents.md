---
type: Procedure
title: "Incidents"
description: "What to do when something is broken, leaked or exposed."
kind: rule
iso_kind: normative
iso_27001: "A.5.24, A.5.26"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Incidents

**What it is:** What to do when something is broken, leaked or exposed.\
**Why it exists:** People make worse choices when they work out the steps under pressure.\
**Create it when:** Before the first release, or before handling real data.\
**Update it when:** An incident needed a step or a person that isn't here.\
**Easy to get wrong:** Looking for the cause before stopping the harm.\
**Goes with:** [Release](release.md), [corrective action log](../records/corrective-actions.md).

An incident is anything that harms users, exposes data or a secret, or stops the product working.

1. **Tell someone now:** `human:elhedran`, in the session if there is one, or by mentioning
   `@elhedran` on the issue in step 2. There is no deputy. Don't wait until you are sure.
2. **Open an issue** with the **Incident** form. Leave out secrets, personal data and how to repeat
   an attack.
3. **Stop the harm.** Mark the bad version on every site, as in [release](release.md). If it loses
   items or damages worlds, the fix comes before all other work. The person leading the
   incident can approve this on the spot; write down who and when.
4. **If a secret leaked,** cancel it and make a new one first. Deleting it from a file or from history
   isn't enough.
5. **If personal data may be exposed,** tell `human:elhedran` straight away. The mod
   collects none, so this should never happen. There may be a legal deadline.
6. **Fix it** with a ticket and a pull request, even if the review happens afterwards.
7. **Close it** when users are safe, the cause is written in the issue, and it is labelled
   `went-wrong`.

An agent that finds an incident does steps 1 and 2, then waits for a person.
