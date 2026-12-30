---
type: Framework
title: "Controls list"
description: "What is in place, what was left out and why, and who is responsible."
kind: rule
iso_kind: normative
iso_27001: "6.1.3 d"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
  - {by: "human:elhedran", at: 2026-12-30T15:20:00Z, pr: 31}
  - {by: "human:elhedran", at: 2026-12-30T16:51:00Z, pr: 42}
---

# Controls list

**What it is:** What is in place, what was left out and why, and who is responsible.\
**Why it exists:** People delegate when they know what is in place, and what isn't.\
**Create it when:** Setting up.\
**Update it when:** A document starts being used, is left out, or its "Revisit when" happens.\
**Easy to get wrong:** Listing only what you do.\
**Goes with:** [Risk treatment process](../procedures/risk-treatment.md), [role and approval table](roles.md).

**Status** is *Used*, *Not yet* or *Left out*. The last two always have a reason.
**Responsible** is a person or an agent.

When something in *Revisit when*
happens, open a ticket to start using that line.

| Document | Status | Responsible | Reason | Revisit when |
| --- | --- | --- | --- | --- |
| [Role and approval table](roles.md) | Used | `human:elhedran` | Stops every question going to one person, or agents guessing | |
| [Risk levels](risk-levels.md) | Used | `human:elhedran` | Safe work gets light review, risky work gets heavy review | |
| [Organization links](organization.md) | Used | `human:elhedran` | Stops this product breaking rules from above it | |
| [Repositories and access](repositories.md) | Used | `human:elhedran` | The right people can read and change each part | |
| [Document rules](document-rules.md) | Used | `human:elhedran` | Stops agents acting on outdated information | |
| [Controls list](controls.md) | Used | `human:elhedran` | People delegate when they know what is in place | |
| [Index](../../AGENTS.md) | Used | `human:elhedran` | Agents can find what exists | |
| [Principles](../policy/principles.md) | Used | `human:elhedran` | Similar trade-offs go the same way | |
| [Tickets](../procedures/tickets.md) | Used | `human:elhedran` | Work can be seen, planned and handed over | |
| [Workflow](../procedures/workflow.md) | Used | `human:elhedran` | People and agents can work at once without clashing | |
| [How to contribute](../procedures/contributing.md) | Used | `human:elhedran` | Everyone, human or AI, starts from the same rules | |
| [Risk treatment process](../procedures/risk-treatment.md) | Used | `human:elhedran` | Stops every risk becoming an immediate requirement | |
| [Leader review](../procedures/leader-review.md) | Used | `human:elhedran` | Someone notices when a line in this list needs to change | |
| [Requirements with non-goals](../requirements/index.md) | Used | `human:elhedran` | Stops agents building more than was asked | |
| [Decision records](../records/decisions/index.md) | Used | `human:elhedran` | Stops settled choices being reopened | |
| [Risk list](../records/risks/index.md) | Used | `human:elhedran` | Deferred risks don't get lost or keep being raised | |
| Document and approval checks: in `.github` | Used | `human:elhedran` | Nobody has to check links, fields and approvals by hand, or notice which changes need a person | |
| [See progress](../procedures/progress.md) | Used | `human:elhedran` | Work can be seen and put in order on one board | |
| [Link a code repository](../procedures/link-code-repository.md) | Not yet | `human:elhedran` | The code is in this repository | A separate code repository appears |
| [Team changes](../procedures/team-changes.md) | Used | `human:elhedran` | A second agent joined, and access is easy to forget | |
| [Release](../procedures/release.md) | Used | `human:elhedran` | A published file can't be changed, so the steps are settled early | |
| [Incidents](../procedures/incidents.md) | Used | `human:elhedran` | A bad version could lose items or damage worlds | |
| [Conventions](../standards/conventions.md) | Used | `human:elhedran` | Agents can't guess the art and code reuse rules | |
| [Contracts](../standards/contracts/README.md), [glossary](../standards/glossary.md) | Not yet | `human:elhedran` | Nothing has been done inconsistently yet | Every session does it differently |
| Automated checks on the code: *Tests* and *Evidence*, in `.github` | Used | `human:elhedran` | Code merges on [test evidence](../procedures/workflow.md#who-checks-what), so something has to check it | |
| [Agent settings and approved tools](../standards/agent-settings.md) | Used | `human:elhedran` | The two agents have different access | |
| [Audit for stale documents](../procedures/document-audit.md) | Not yet | `human:elhedran` | Too few filled-in documents to go stale | We pass 20 filled-in documents, or a stale one misleads someone |
| Test and review evidence: kept on the pull request | Used | `human:elhedran` | A person can see what was proven, and how | |
| [Corrective action log](../records/corrective-actions.md) | Not yet | `human:elhedran` | No mistake has come back yet | The same mistake comes back |
| Software logs and monitoring: kept in the monitoring tool | Not yet | `human:elhedran` | Nothing is running yet | The software first runs, or faults only show once it does |

## Skills

A skill walks someone through a procedure. The rule stays in the document, so nobody needs a skill to
follow it. Build one when people keep missing steps in its procedure.

| Skill | Status | Follows |
| --- | --- | --- |
| `setup-product` | Included | [Set up a product](../procedures/setup.md) |
| `update-team` | Included | [Team changes](../procedures/team-changes.md) |
| `link-code-repository` | Included | [Link a code repository](../procedures/link-code-repository.md) |
| `settle-document` | Included | [Document rules](document-rules.md#change-a-document) |
| Raise a ticket, plan an outcome | Not yet | [Tickets](../procedures/tickets.md) |
| Do a task, check work against its requirement | Not yet | [Workflow](../procedures/workflow.md) |
| Write or change a requirement | Not yet | [Requirements](../requirements/index.md) |
| Record a decision, risk or question | Not yet | [Decisions](../records/decisions/index.md), [risk treatment](../procedures/risk-treatment.md), [ask first](risk-levels.md#ask-first) |
| Release | Not yet | [Release](../procedures/release.md) |
| Handle an incident | Not yet | [Incidents](../procedures/incidents.md) |
| Run a review | Not yet | [Leader review](../procedures/leader-review.md) |
| Update from the template, move from another tracker | Not yet | [Set up a product](../procedures/setup.md#take-improvements-from-the-template) |

## Kept somewhere else

These three have no file here. Link to them; don't copy them.

| Entry | What it is | Easy to get wrong | Start with | Kind | ISO 27001 | Goes with |
| --- | --- | --- | --- | --- | --- | --- |
| Automated checks | A rule enforced by code | Checks that don't say which rule they enforce | The one rule most often broken | Control | A.8.29 | The rule they enforce |
| Test and review evidence | Proof that the work does what was asked | "Tests pass" with no link to the requirement | Test output on the pull request | Proof | 8.1 | Requirements, automated checks |
| Software logs and monitoring | What the running software is doing | Logging personal data | Errors an agent can read, with personal data removed | Proof | A.8.15, A.8.16 | Test and review evidence |

## If you need to prove it

ISO 27001 also requires objectives, evidence of competence, monitoring results, an audit
programme with its results, and records of management reviews. The
[leader review](../procedures/leader-review.md) is a start on the last one. This template doesn't
include the others.

Having these documents isn't the same as being certified. Certification covers how security is
managed across a scope you choose, which can be one product or unit.
