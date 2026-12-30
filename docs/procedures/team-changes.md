---
type: Procedure
title: "Team changes"
description: "What to do when a person or agent joins, leaves or changes role."
kind: rule
iso_kind: normative
iso_27001: "A.5.11, A.5.18, A.6.5"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T16:51:00Z, pr: 42}
---

# Team changes

**What it is:** What to do when a person or agent joins, leaves or changes role.\
**Why it exists:** Old access and roles that nobody holds are easy to miss.\
**Create it when:** A second person or agent joins.\
**Update it when:** Someone had access they shouldn't have, or lacked access they needed.\
**Easy to get wrong:** Forgetting to remove access.\
**Goes with:** [Roles](../framework/roles.md), [repositories and access](../framework/repositories.md),
[agent settings](../standards/agent-settings.md).

Open an issue with the **Team change** form. Then:

| | Joining | Changing role | Leaving |
| --- | --- | --- | --- |
| **Decide** | Role, deputy, and the least access that works | What changes, and what access ends | Who takes over what they own, before they go if possible |
| **Access** | Give it once it is approved | Remove the old before adding the new | Remove it the same day, from every repository and tool |
| **Update** | Roles, repositories, `CODEOWNERS` | The same | The same, and every document, risk and ticket they own |
| **Check** | They have read [how to contribute](contributing.md) and finished one small ticket | | Nothing is still assigned to them |

## AI agents

- An agent that joins needs a line in the role table, and a line in
  [agent settings](../standards/agent-settings.md) once those are in use.
- A new version of the same model updates the agent's id. Try it on one low-risk ticket first.
- A different agent, or one with more access, is a new team member.
- When a person leaves, stop every agent and scheduled job that uses their account.
