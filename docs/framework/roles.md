---
type: Framework
title: "Role and approval table"
description: "Who is on the team, what each role does, and who approves what."
kind: rule
iso_kind: normative
iso_27001: "5.3, A.5.2"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
  - {by: "human:elhedran", at: 2026-12-30T12:42:00Z, pr: 17}
  - {by: "human:elhedran", at: 2026-12-30T16:51:00Z, pr: 42}
---

# Role and approval table

**What it is:** Who is on the team, what each role does, and who approves what.\
**Why it exists:** Without it, every question goes to one person, or agents guess.\
**Create it when:** Setting up.\
**Update it when:** Someone [joins, leaves or changes role](../procedures/team-changes.md), or nobody
knew who could decide something.\
**Easy to get wrong:** Listing job titles without decisions.\
**Goes with:** Nothing needed first.

## Who is on the team

A team member is a human or an AI agent. This table says which. One member can hold several
roles. A deputy decides when that person is away, or when their own agent did the work.

| Role | Who | Human or AI | Id | GitHub account | Deputy |
| --- | --- | --- | --- | --- | --- |
| Accountable leader | elhedran | Human | `human:elhedran` | `@elhedran` | None |
| Product owner | elhedran | Human | `human:elhedran` | `@elhedran` | None |
| Tech lead | elhedran | Human | `human:elhedran` | `@elhedran` | None |
| Builder | Claude | AI | `claude-code` | uses `@elhedran` |  |
| Community manager | Claude, with its [own instructions](../../.claude/agents/community-manager.md) | AI | `claude-community` | None. The builder posts its drafts | None |
| Reviewer | elhedran | Human | `human:elhedran` | `@elhedran` | None |

## What each role does

| Role | Does | Hands over | Doesn't |
| --- | --- | --- | --- |
| Accountable leader | Sets direction and risk limits, and runs the leader review | Approved direction and rules | Approve every small choice |
| Product owner | Says what is needed, sets the order of work and each ticket's appetite | A ticket or an approved requirement | Say how to build it |
| Tech lead | Decides how it is built, sorts new risks, looks after access | Rules, decisions and answers | Change what was asked for |
| Builder | Does one ticket at a time, inside its goal | A pull request with evidence | Add extras, or review their own work |
| Community manager | Writes what players read, such as the store pages: what the mod does, and why it is built this way | A draft, and a list of facts it couldn't confirm | Publish, reply to players, or promise anything the requirement doesn't |
| Reviewer | Checks the work against what was asked | An approval, or a list of what is missing | Fix the work themselves, then approve it |

## Who decides

| Decision | Who answers | Who approves |
| --- | --- | --- |
| Direction, principles and risk limits | Product owner | Accountable leader |
| Framework documents | Tech lead | Accountable leader |
| Standards and procedures | Tech lead | Accountable leader |
| What a piece of work must achieve | Product owner | Product owner, or the accountable leader if they wrote it |
| Which ticket comes next, and its appetite | Product owner | Product owner |
| A choice worth recording as a [decision](../records/decisions/index.md) | Tech lead | Tech lead, or the product owner if it changes what users get |
| Work at the "ask first" level | Tech lead | Tech lead |
| How to respond to a risk, and accepting one | Risk owner | Whoever the [risk limits](risk-levels.md#risk-limits) name |
| Releasing to users | Tech lead | Product owner |
| What the store pages say | Community manager | Product owner |
| Tools and access for people and agents | Tech lead | Accountable leader |
| Whether work meets its requirement | Reviewer, or the checks for [code alone](../procedures/workflow.md#who-checks-what) | Reviewer, or the product owner at the release for code alone |
| Anything beyond the team's authority | Accountable leader | The person named in [organization links](organization.md) |

## Rules

- A human or an AI agent can be responsible for work.
- Only a human can accept a risk or approve a rule. That human is accountable for it.
- Nobody, human or AI, approves or audits their own work. If the approver did the work,
  their deputy or another human in this table approves it.
- Work done by someone's agent counts as asked for by that person, not written by them. They can
  approve it, unless GitHub blocks them. Then their deputy does.
- Code that merges on evidence isn't approved by its builder. The checks let it in, and the product
  owner approves it at the release.
- Two sessions of the same agent count as the same team member.

With only one human on the team, let an agent draft the rules and the human approve them.
Anything that human writes alone needs a second human.
