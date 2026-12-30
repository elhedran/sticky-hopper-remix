---
type: Standard
title: "Agent settings and approved tools"
description: "What agents can use and reach, and who owns each."
kind: rule
iso_kind: normative
iso_27001: "A.8.9, A.5.9"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T16:51:00Z, pr: 42}
---

# Agent settings and approved tools

**What it is:** What agents can use and reach, and who owns each.\
**Why it exists:** Agents with different tools give different results, and access is easy to forget.\
**Create it when:** Agents have different tools or permissions.\
**Update it when:** An agent gains or loses a tool or access.\
**Easy to get wrong:** Giving access "just in case".\
**Goes with:** [Risk levels](../framework/risk-levels.md).

Never put passwords or keys here.

| Agent | What it can use and reach | What it can't | Owner |
| --- | --- | --- | --- |
| `claude-code` | Runs commands in a temporary cloud machine, with a list of allowed websites. Uses GitHub as `@elhedran`, for this repository | Change rulesets, or reach the store accounts | `human:elhedran` |
| `claude-community` | Reads this repository, writes drafts in a working copy, and reads the web. Its [instructions](../../.claude/agents/community-manager.md) list its tools | Run commands, use GitHub, or reach the store accounts | `human:elhedran` |

`claude-code` starts `claude-community`, then checks its draft against the requirement and opens the
pull request.
