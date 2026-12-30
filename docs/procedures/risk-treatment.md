---
type: Procedure
title: "Risk treatment process"
description: "How to decide what to do about a risk."
kind: rule
iso_kind: normative
iso_27001: "6.1.3"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Risk treatment process

**What it is:** How to decide what to do about a risk.\
**Why it exists:** Without it, every risk becomes an urgent job, or gets forgotten.\
**Create it when:** Setting up.\
**Update it when:** A risk was lost, raised twice, or stopped work it shouldn't have.\
**Easy to get wrong:** Reading "defer" as "ignore".\
**Goes with:** [Risk list](../records/risks/index.md), [role and approval table](../framework/roles.md).

## Steps

1. **Add it.** Anyone, human or AI, opens an issue with the **Risk** form, without asking, so that
   everyone can see it at once. If it is already there, add what you know to that issue instead.
   Then add a file from the [template](../records/risks/TEMPLATE.md), in its own small pull request.
   It takes the issue's number.
2. **Carry on.** Finding a risk doesn't stop the work, unless its
   [level](../framework/risk-levels.md) says to ask first.
3. **Decide.** The tech lead sorts new risks every week while work is active, and names an owner
   for each. The owner confirms the level and picks one of the four responses below, within the
   [risk limits](../framework/risk-levels.md#risk-limits). The owner is always a human.
   The work that follows can go to a human or an agent.
4. **Close it.** Link to proof that the response works. The owner checks the proof and closes the
   risk. If the owner did the work, another human closes it. The pull request that closes the
   file also closes the issue, with a line such as `Closes #42`.

The issue stays open for as long as the risk does, even when the risk is deferred or accepted. If
the two ever disagree, the file is right.

## Four responses

| Response | Use it when | It must have |
| --- | --- | --- |
| **Fix now** | The harm could happen soon | Someone responsible |
| **Guard against it** | You can't remove it, but you can limit or detect it | Someone responsible, and the guard described |
| **Plan it** (defer) | It doesn't matter until something changes | An owner, and a "must be done before" condition |
| **Accept it** | Fixing it costs more than the harm | The human who accepted it, the reason, and a review date |

## Deferring is a real choice

- "Must be done before" names an event someone will notice: "before customers get access", not
  "later".
- Without an owner and that condition, a risk isn't deferred. It is still undecided.
- Before anyone approves a requirement, they check the open risks for conditions it would meet.
  Those risks are closed first, or their owner decides again.
- Until then, nobody needs to work on the risk or raise it again.

## Accepting a risk

Only the human named in the [risk limits](../framework/risk-levels.md#risk-limits) can accept a
risk. An agent can recommend it. An accepted risk stays open, and its owner looks at it
again on its review date.
