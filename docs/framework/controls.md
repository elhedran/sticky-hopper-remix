---
type: Framework
title: "Controls list"
description: "What is in place, what was left out and why, and who is responsible."
kind: rule
iso_kind: normative
iso_27001: "6.1.3 d"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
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

TODO: name who is responsible for each line. Change a day one line to *Used* once its
document is approved. Replace any reason that isn't true for you. When something in *Revisit when*
happens, open a ticket to start using that line.

| Document | Status | Responsible | Reason | Revisit when |
| --- | --- | --- | --- | --- |
| [Role and approval table](roles.md) | TODO: Used | TODO | Stops every question going to one person, or agents guessing | |
| [Risk levels](risk-levels.md) | TODO: Used | TODO | Safe work gets light review, risky work gets heavy review | |
| [Organization links](organization.md) | TODO: Used | TODO | Stops this product breaking rules from above it | |
| [Repositories and access](repositories.md) | TODO: Used | TODO | The right people can read and change each part | |
| [Document rules](document-rules.md) | TODO: Used | TODO | Stops agents acting on outdated information | |
| [Controls list](controls.md) | TODO: Used | TODO | People delegate when they know what is in place | |
| [Index](../../AGENTS.md) | TODO: Used | TODO | Agents can find what exists | |
| [Principles](../policy/principles.md) | TODO: Used | TODO | Similar trade-offs go the same way | |
| [Tickets](../procedures/tickets.md) | TODO: Used | TODO | Work can be seen, planned and handed over | |
| [Workflow](../procedures/workflow.md) | TODO: Used | TODO | People and agents can work at once without clashing | |
| [How to contribute](../procedures/contributing.md) | TODO: Used | TODO | Everyone, human or AI, starts from the same rules | |
| [Risk treatment process](../procedures/risk-treatment.md) | TODO: Used | TODO | Stops every risk becoming an immediate requirement | |
| [Leader review](../procedures/leader-review.md) | TODO: Used | TODO | Someone notices when a line in this list needs to change | |
| [Requirements with non-goals](../requirements/index.md) | TODO: Used | TODO | Stops agents building more than was asked | |
| [Decision records](../records/decisions/index.md) | TODO: Used | TODO | Stops settled choices being reopened | |
| [Risk list](../records/risks/index.md) | TODO: Used | TODO | Deferred risks don't get lost or keep being raised | |
| Document and approval checks: in `.github` | TODO: Used | TODO | Nobody has to check links, fields and approvals by hand | |
| [See progress](../procedures/progress.md) | Not yet | TODO | One person can see their own work | A second person needs to follow it |
| [Link a code repository](../procedures/link-code-repository.md) | Not yet | TODO | No separate code repository yet | The first one is linked |
| [Team changes](../procedures/team-changes.md) | Not yet | TODO | The team is set at setup | Someone joins, leaves or changes role |
| [Release](../procedures/release.md) | Not yet | TODO | Nothing to release yet | The first release is being planned |
| [Incidents](../procedures/incidents.md) | Not yet | TODO | Nobody uses it yet | The first release is planned, or it handles real data |
| [Conventions](../standards/conventions.md), [contracts](../standards/contracts/README.md), [glossary](../standards/glossary.md) | Not yet | TODO | Nothing has been done inconsistently yet | Every session does it differently |
| Automated checks on the code: kept with the code | Not yet | TODO | No written rule is being ignored yet | A written rule keeps being ignored |
| [Agent settings and approved tools](../standards/agent-settings.md) | Not yet | TODO | Few agents, set up the same way | Agents have different tools or permissions |
| [Audit for stale documents](../procedures/document-audit.md) | Not yet | TODO | Too few filled-in documents to go stale | We pass 20 filled-in documents, or a stale one misleads someone |
| Test and review evidence: kept on the pull request | Not yet | TODO | Nothing has been built yet | The first ticket is built |
| [Corrective action log](../records/corrective-actions.md) | Not yet | TODO | No mistake has come back yet | The same mistake comes back |
| Software logs and monitoring: kept in the monitoring tool | Not yet | TODO | Nothing is running yet | The software first runs, or faults only show once it does |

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
