---
type: Procedure
title: "See progress"
description: "Where to look to see how the work is going, without asking anyone."
kind: rule
iso_kind: normative
iso_27001: "9.1"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# See progress

**What it is:** Where to look to see how the work is going, without asking anyone.\
**Why it exists:** If a view is only right when someone updates it, it will be wrong.\
**Create it when:** Setting up, or when a second person needs to follow the work.\
**Update it when:** Someone asked for a status because they couldn't see it.\
**Easy to get wrong:** Adding a status that someone has to keep up to date.\
**Goes with:** [Tickets](tickets.md), [workflow](workflow.md).

Progress comes from doing the work, never from a separate update. If a view needs updating by hand,
change the view.

| Question | Where to look | What keeps it right |
| --- | --- | --- |
| How far along is an outcome? | Sub-issue progress on its issue | Closing issues |
| Who is working on what? | The Project's board, covering every repository | Assigning issues and opening pull requests |
| Will we make the date? | The milestone's progress | Closing issues |
| What is waiting on a person? | A view of open `question` issues, and pull requests awaiting review | Answering and approving |
| Which risks are open? | A view of open `risk` issues | Closing the risk's file and issue together |

- Turn on the Project's built-in steps that add new issues and move closed ones to done. The only
  thing kept by hand is the order of **Ready**.
- Progress counts closed issues, not effort. One huge task beside five small ones will mislead.

## Who needs what

| Who | What they need to see | Where |
| --- | --- | --- |
| `human:elhedran` | What is ready, under way and waiting for an answer | The Project's board, and open `question` issues |
