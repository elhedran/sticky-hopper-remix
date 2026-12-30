---
type: Guide
title: "Why this works the way it does"
description: "The reasons behind the template, what else was considered, and how it got here."
kind: help
iso_kind: informative
iso_27001: "none"
owner: "TODO: an id from roles.md"
status: draft
stale_after: "TODO: review date, such as 2027-06-30T00:00:00Z"
---

# Why this works the way it does

**What it is:** The reasons behind the template, what else was considered, and how it got here.\
**Why it exists:** Without the reasons, someone will undo a choice without knowing what it was for.\
**Update it when:** A choice below changes. Add what changed and why; keep the old reason.\
**Easy to get wrong:** Reading it as rules. It has none.

These are the template's choices, not your product's. Record your own as
[decisions](../records/decisions/index.md).

## How it got here

The template began as a set of blank documents with a structure borrowed from ISO 27001. They
covered who decides and how risks are handled, but not how work moves from an idea to running
software.

An earlier method kept its plans on a separate board, held in Git and updated by agents. It worked,
but teams missed the visibility of a normal issue tracker, where progress shows without an agent
updating anything. This template replaces that method.

On 28 December 2026 the blank template was reviewed twice. The first review found 26 places where a
person or agent wouldn't know how to proceed. The second asked how a product fits into a wider
organization, and added four more. The rules here were written to close those 30 gaps.

The template's Git history was then restarted from one commit, so this page is the only record of
that work.

## The choices

### GitHub before anything of our own

Teams already know GitHub, and its features stay right without upkeep. Issues, sub-issues,
Projects, milestones and pull requests replace tools we would otherwise build and maintain.

### Issues for work, files for what lasts

Issues are quick to change and easy to see, so they hold work and conversation. Files have history
and can be approved, so they hold rules, requirements, risks and decisions. Risks could have been
issues only, but they need a history that can't be deleted.

### Progress comes from doing the work

If a view is only right when someone remembers to update it, it will be wrong. Closing an issue or
merging a pull request is the update. This is the main lesson from the earlier board.

### A ticket for everything, a requirement for some

A ticket makes work visible. A requirement costs time to write and approve, so it is kept for work
that needs one.

### A requirement is separate from the plan to build it

A requirement is true whether or not anyone is building it. So the issue only links to it, using a
permalink that shows exactly which version the work was planned against. Copying the text would give
two versions that drift apart.

### Appetite: sketch, solid, polished

AI makes building cheap, but people still have to review, understand and maintain the result. So
appetite says how finished the work is and when to stop, not how long to spend. The goal says how
much to build.

A level between sketch and solid was considered for "small but real". That is a narrower goal, not a
lower standard, so it was left out. Sketches can reach users, because the point is to let them feel
how a feature might work. They have a safety floor and a review date, so they don't quietly become
permanent.

### Documents in their own repository

At first the plan was to keep documents with the code, because agents find them there by themselves.
Three things changed that:

- GitHub controls reading by repository, not by folder. ISO 27001 doesn't require the split, but it
  makes access easier to control and to prove.
- In practice, decisions and risks were approved just because they came with the code that relied on
  them. Two repositories make that impossible in one pull request.
- The layout stays the same for one code repository or many, and for code that already exists.

The cost is a second place to look. A few lines in each code repository point back here. One person
working alone can keep both together, because none of those three reasons applies yet.

### Agents use a person's account

A separate GitHub identity for agents was considered and rejected:

- It wouldn't prove who approved something. An agent on a person's machine may still be able to use
  that person's login.
- It would break the access rule. An app has its own access, so an agent could see things its
  person can't.
- GitHub advises against it for
  [apps on a person's own device](https://docs.github.com/en/apps/creating-github-apps/about-creating-github-apps/best-practices-for-creating-a-github-app),
  because the app's private key would have to be there.

So agents say when they act, and an approval records who is accountable. It isn't proof that a
person pressed the button.

A team that needs stronger proof can give its agents a limited token that can't submit reviews, and
accept only a review as approval. Those agents can't open pull requests either, and it only works if
they can't reach the person's own login.

### Approval in the file and the pull request

The pull request fills in `verified` itself, and merging makes it true. Having an automation fill it
in after the merge was considered. It would need to push to `main` without a pull request, which
breaks the rule it supports.

### Record lists are made on demand

Each folder of records once had an index with a line per record. Parallel pull requests would all
change the same lines and clash. A script now prints the list from the records themselves.

### Small risks don't go to the top

At first the accountable leader had to accept every risk. Leaders now set limits, and the team
settles what falls inside them. A human still accepts every risk.

### Start with the smallest version

Everything here at once is too much for one person or a hobby project. So setup has a smallest
version, and the [controls list](../framework/controls.md) says what to add and what should prompt
it.

### Rules in documents, steps in skills

A skill walks someone through a procedure, but the rule stays in the document, so people without
Claude can follow it too. Skills are copied with the template, because a shared plugin would need
every person to install it.

## What hasn't been tested

- The approval check, the forms and the scheduled reminders have not been used by a real team.
- Whether the Claude desktop app loads instructions from several repositories the way the
  documentation describes. That is why agents are told to read each code repository's own file.
- The ISO 27001 clause numbers were written from memory.
