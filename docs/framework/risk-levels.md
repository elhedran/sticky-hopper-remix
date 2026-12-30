---
type: Framework
title: "Risk levels"
description: "How much freedom an agent has, how to ask, and who can accept a risk."
kind: rule
iso_kind: normative
iso_27001: "6.1.2"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
  - {by: "human:elhedran", at: 2026-12-30T12:42:00Z, pr: 17}
---

# Risk levels

**What it is:** How much freedom an agent has, how to ask, and who can accept a risk.\
**Why it exists:** Safe work gets light review and risky work gets heavy review.\
**Create it when:** Setting up.\
**Update it when:** People keep being asked about safe work, or something harmful went ahead without
a question.\
**Easy to get wrong:** Making everything high.\
**Goes with:** [Role and approval table](roles.md).

| Level | What an agent does | Work at this level |
| --- | --- | --- |
| Low | **Go ahead** | Easy to undo, and doesn't reach players. For example: drafts, tests, changes on a branch |
| Medium | **Tell someone**, then go ahead | Affects others, but can be undone. For example: a new build or test dependency, a new mixin into Minecraft's own code |
| High | **Ask first**, and wait for the answer | Hard to undo, or could harm players. For example: publishing a release, anything that could lose items or damage a world, another mod that players must install, reusing someone else's code, spending money, changing access or repository settings |

- [Who checks what](../procedures/workflow.md#who-checks-what) says when a merge needs a person. High
  always does.
- "Tell someone" means a comment on the ticket or its pull request.
- If you can't choose between two levels, use the higher one and propose a clearer line here.
- Risks in the [risk list](../records/risks/index.md) use the same three levels.
- A ticket's appetite never lowers its risk level.

## Ask first

1. Open an issue with the **Question** form. Say what you need, the options, what you recommend and
   what it blocks.
2. Assign it to the person the [role table](roles.md#who-decides) names, and mark the ticket it
   blocks as blocked.
3. Work on something else. **Silence is never a yes.**
4. There is no deputy, so an unanswered question waits.
5. When it is answered, put the answer in the file it affects, then close the issue. If it affects no
   file, the closing comment is the answer.

Use the same steps for any question you can't answer from these documents.

## Risk limits

Leaders set how much risk is acceptable. Inside the limits, the team settles it. A human always
accepts it, never an agent.

| Level | Who decides the response | Who can accept it |
| --- | --- | --- |
| Low | Tech lead | Tech lead |
| Medium | Risk owner | Risk owner |
| High | Risk owner | Accountable leader |

If a risk is beyond the accountable leader's authority, it goes to the person named in
[organization links](organization.md).
