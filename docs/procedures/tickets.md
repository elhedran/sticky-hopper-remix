---
type: Procedure
title: "Tickets"
description: "How work starts, how finished it should be, and when it needs a requirement."
kind: rule
iso_kind: normative
iso_27001: "8.1"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Tickets

**What it is:** How work starts, how finished it should be, and when it needs a requirement.\
**Why it exists:** Work without a ticket can't be seen, planned or handed over.\
**Create it when:** Setting up.\
**Update it when:** People argue about whether something needs a ticket or a requirement.\
**Easy to get wrong:** Copying a requirement into the ticket.\
**Goes with:** [Requirements](../requirements/index.md), [workflow](workflow.md).

## Every change has a ticket

A ticket is a GitHub issue made with the **Ticket** form. It has an appetite, a risk level, and one
of these:

- a goal and a "done when", or
- a permalink to an approved requirement, and nothing copied from it.

Urgent work gets a ticket too, even if it is one line written just after the fix starts. The
[incident steps](incidents.md) cover emergencies.

## Does it need a requirement?

| Work | Requirement? |
| --- | --- |
| Solid or polished work that changes what users can do | Yes |
| Anything at medium or high [risk](../framework/risk-levels.md) | Yes |
| A low-risk sketch | No. The ticket says what we want to learn |
| Anything else, such as a bug fix, a typo or a tidy-up | No |

## Appetite

The goal says how much to build. Appetite says how finished it is.

| Level | What users get | Stop when |
| --- | --- | --- |
| **Sketch** | A feel for how a future feature might work | Someone can try the main path and react to it |
| **Solid** (default) | Something they can rely on | The "done when" is met, with tests and expected errors handled |
| **Polished** | A keystone feature, done really well | Edge cases, accessibility, performance and documentation are covered too |

- A person sets the appetite. An agent can suggest one, but can't raise it.
- A sub-issue has its parent's level or lower. Going higher needs the product owner.
- At the stop point, stop. Further ideas become new tickets.
- Each ticket has exactly one `appetite:` label.

### Sketches that reach users

- It is marked as a sketch in the product and in the release notes.
- It can't lose or expose real data, or break solid features.
- It can be switched off. TODO: confirm. A small project may drop this one.
- It has a review date, when the product owner decides to build it properly, keep it or remove it.
  Building it properly is a new ticket.

## Arrange the work

| Level | In GitHub | Repository |
| --- | --- | --- |
| Outcome: something of value to a user | Parent issue | This one |
| Slice: a part of it that can be shown working | Sub-issue of the outcome | This one |
| Task | Sub-issue of the slice, with one pull request | The one it changes |
| Release or date | Milestone on the slices | This one |

- Small work can be one ticket with no parent.
- Use "blocked by" only where one ticket really needs another.
- Split tasks so that they don't change the same files or contract. If they must, run them one after
  the other.
- Keep tasks about the same size, or progress will mislead.

## What comes next

The product owner keeps the Project's **Ready** column in order. A ticket is ready when its form is
filled in, nothing blocks it, and any requirement it links to is approved. Take the top one you can
do.
