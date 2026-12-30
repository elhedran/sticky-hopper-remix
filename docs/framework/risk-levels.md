---
type: Framework
title: "Risk levels"
description: "How much freedom an agent has, how to ask, and who can accept a risk."
kind: rule
iso_kind: normative
iso_27001: "6.1.2"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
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
| Low | **Go ahead** | Easy to undo and seen only by the team. TODO: confirm. For example: drafts, tests, changes on a branch |
| Medium | **Tell someone**, then go ahead | Affects others, but can be undone. TODO: confirm. For example: a new dependency, a change to a contract |
| High | **Ask first**, and wait for the answer | Hard to undo, or could harm people. TODO: confirm. For example: deleting data, using personal data, spending money, giving access, releasing to customers |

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
4. If there is no answer after TODO: how long, such as two working days, assign their deputy too.
5. When it is answered, put the answer in the file it affects, then close the issue. If it affects no
   file, the closing comment is the answer.

Use the same steps for any question you can't answer from these documents.

## Risk limits

Leaders set how much risk is acceptable. Inside the limits, the team settles it. A human always
accepts it, never an agent.

| Level | Who decides the response | Who can accept it |
| --- | --- | --- |
| Low | Tech lead | TODO: confirm. Tech lead |
| Medium | Risk owner | TODO: confirm. Risk owner |
| High | Risk owner | TODO: confirm. Accountable leader |

If a risk is beyond the accountable leader's authority, it goes to the person named in
[organization links](organization.md).
