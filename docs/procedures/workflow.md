---
type: Procedure
title: "Workflow"
description: "How a ticket gets from ready to finished, with several people and agents working at once."
kind: rule
iso_kind: normative
iso_27001: "A.5.37, 8.1"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
  - {by: "human:elhedran", at: 2026-12-30T12:42:00Z, pr: 17}
  - {by: "human:elhedran", at: 2026-12-31T06:43:00Z, pr: 54}
---

# Workflow

**What it is:** How a ticket gets from ready to finished, with several people and agents working at
once.\
**Why it exists:** What gets built drifts from what was asked, and people working at the same time
get in each other's way.\
**Create it when:** Setting up.\
**Update it when:** Work was lost, done twice, or finished without meeting its ticket.\
**Easy to get wrong:** Skipping the check back to what was asked.\
**Goes with:** [Tickets](tickets.md), [how to contribute](contributing.md).

## Planning depth

This product uses **shape**. Its usual appetite is **solid**.

| Depth | Use it when | Before building |
| --- | --- | --- |
| **Explore** | You don't yet know what is worth building | A ticket |
| **Shape** | The purpose is clear, but the detail isn't | A ticket, and a short requirement where [needed](tickets.md#does-it-need-a-requirement) |
| **Deliver** | It is well defined, or mistakes are costly | A requirement, a plan on the slice's issue, and tasks |

The depth is the usual amount. It never removes a requirement the ticket rules ask for.

## Steps

1. **Claim it.** Check that nobody else is assigned, assign yourself, and comment who is working,
   such as "🤖 Agent, acting for Sam: starting". If two people claim it, the first comment wins.
2. **Read** the ticket, any requirement it links to, and the rules on the latest `main`.
3. **Branch** from the latest `main` of the repository you are changing, one branch per ticket, such
   as `42-short-name`. Each session works in its own worktree or copy, in every repository it
   changes.
4. **Open a draft pull request early**, linked to the ticket. That shows the work is under way.
5. **Build** only what the ticket asks for. Useful extras become new tickets.
6. **Show the evidence.** In the pull request, take each "done when" or acceptance criterion and
   link to proof that it is met.
7. **Check.** Mark the pull request ready. [Who checks what](#who-checks-what) says whether a person
   or the evidence decides.
8. **Merge.** With evidence, it merges itself once every required check passes. With a person, Claude
   merges once they have approved it, and either told Claude to merge it or asked for auto-merge. A
   change made after approval needs approval again. Closing words such as `Closes #42` close the
   ticket. Delete the branch.

Code can be drafted while a decision it relies on is waiting. It doesn't merge until that decision
is approved in this repository. Never put a decision, risk or rule in the same pull request as the
code that relies on it.

## Who checks what

If a pull request fits more than one row, a person checks it.

| What it changes | What lets it merge |
| --- | --- |
| Only code, its tests, its build files or placeholder art | **Evidence:** the *Tests* and *Evidence* checks pass |
| Any document: `docs/`, the README or the index | **A person:** the approver in the [role table](../framework/roles.md#who-decides) |
| Final art | **A person:** the product owner |
| The checks themselves, in `.github` | **A person:** the tech lead |
| Anything at the high [risk level](../framework/risk-levels.md) | **A person:** whoever answers the "ask first" question |

- **Tests** builds the mod and runs its tests in the game, on plain Fabric and again with Lithium.
- **Evidence** passes when the pull request names its ticket, and every acceptance criterion it claims
  has a test that names it, ran and passed.
- If no test can prove a criterion, such as how something looks, the pull request says so. A person
  checks it at the [release](release.md).
- If a pull request changes or removes a test that already exists, it says which one and why.
- Until both checks are required on `main`, Claude merges code only after seeing both pass.

## Hand over

Before you stop with work unfinished, push the branch and comment on the ticket: what is done, what
is left, and what is in the way. If someone else should take it, remove yourself.

A claim is stale after two working days with no commit or comment. Anyone
can then ask. If there is no answer the next working day, the tech lead releases it.

## If a requirement changes

1. Change the requirement by pull request, with its approver.
2. The product owner decides whether each open issue moves to the new version.
3. For each one that does, replace the permalink and comment what changed.
