---
type: Procedure
title: "How to contribute"
description: "How people and AI agents work here, by role."
kind: rule
iso_kind: normative
iso_27001: "none"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# How to contribute

**What it is:** How people and AI agents work here, by role.\
**Why it exists:** Told in a chat, these would be lost by the next session.\
**Create it when:** Setting up.\
**Update it when:** Someone new, human or AI, got stuck or did the wrong thing.\
**Easy to get wrong:** Giving people and agents different rules for the same work.\
**Goes with:** [Workflow](workflow.md), [risk levels](../framework/risk-levels.md),
[roles](../framework/roles.md).

## Everyone

- Work from a [ticket](tickets.md), and follow the [workflow](workflow.md).
- Stay inside the ticket and its requirement. Non-goals are binding.
- Follow only [approved documents](../framework/document-rules.md#which-documents-count).
- If you find a risk, [add it](risk-treatment.md), then carry on. Stop only if its
  [level](../framework/risk-levels.md) says to ask first.
- If you don't know, [ask](../framework/risk-levels.md#ask-first). If a rule is missing, propose it.
  Don't invent it.
- If two documents disagree, follow the
  [higher one](../framework/document-rules.md#when-two-documents-disagree) and tell the owner of the
  lower one.
- Before changing a code repository, read its own `CLAUDE.md`, `AGENTS.md` or contributing guide.
  Opening it beside this one may not load them.
- Never approve or audit your own work.

## AI agents, as well

- Start every comment, pull request and review with "🤖 Agent, acting for" and the person's name.
- Never approve a pull request, comment an approval, or accept a risk. GitHub would show it as the
  person's.
- Use only the access your person has, and only what the ticket needs.
- Before you stop, [hand over](workflow.md#hand-over). The next session won't remember this one.

## By role

| Role | Start your day with | You're done when |
| --- | --- | --- |
| Accountable leader | Risks and questions waiting for you | Each has an answer in the file it affects |
| Product owner | The order of **Ready**, and sketches due a decision | The top tickets are clear enough to start |
| Tech lead | New risks, open questions, stale claims | Nothing is waiting without a reason |
| Builder | The top ready ticket you can do | The reviewer has the evidence |
| Reviewer | Pull requests waiting for review | Each is approved, or says what is missing |

[Roles](../framework/roles.md) says who holds each one, and what it does.
