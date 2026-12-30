---
type: Guide
title: "How to use this template"
description: "How to copy this template and what to fill in first."
kind: help
iso_kind: informative
iso_27001: "none"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Start a new product with this template

**What it is:** The documents, issue forms and checks that a team of people and AI agents needs to
work together on a software product. It borrows the structure of ISO 27001 and runs on GitHub.\
**Easy to get wrong:** Filling in everything at once. Do day one, then wait for a problem.

Template version: 1, 28 December 2026.

## How it fits together

- **One product repository** holds the rules, requirements, risks and decisions, and the issues used
  to plan. The code stays in its own repositories, which link back here.
- **Issues hold work. Files hold what lasts.** Progress shows in GitHub without anyone updating it.
- **People and agents follow the same steps.** Only people approve.

[Why this works the way it does](docs/guides/why-this-way.md) gives the reasons.

## 1. Copy it

Make a new repository from this one, or copy every file except the `.git` folder. Keep the files at
the top level where they are.

Everything the team must fill in is marked `TODO`. Search for it to see what is left. The
`TEMPLATE.md` files keep theirs.

## 2. Set it up

Follow [set up a product](docs/procedures/setup.md). It has the questions to settle, the smallest
version that is useful, and the GitHub settings that a copy doesn't bring. With Claude Code, run
`/setup-product` and it asks you the questions.

An agent can draft each document from a conversation. A person who didn't write the draft approves
it.

## 3. Tidy up

- Delete the three invented examples and the lines that point to them: `EXAMPLE.md` in
  [requirements](docs/requirements/index.md), [decisions](docs/records/decisions/index.md) and
  [risks](docs/records/risks/index.md), the *Example* heading in each of those indexes, and the
  example row in [conventions](docs/standards/conventions.md).
- Replace this README with one about your product. Keep the template version, so you can
  [take later improvements](docs/procedures/setup.md#take-improvements-from-the-template).

## After day one

The other documents are marked "Not yet" in the [controls list](docs/framework/controls.md), with
what should prompt you to start each one. When it happens, fill in that document at its smallest
useful version, check that what goes with it is in place, and update the list.

A team that already exists can start here too: copy only the document that solves its problem.

## The checks

They need Node 22 or later and nothing else:

```
node .github/scripts/check-documents.mjs
node .github/scripts/records.mjs
node --test ".github/scripts/*.test.mjs"
```
