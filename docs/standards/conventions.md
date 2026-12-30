---
type: Standard
title: "Conventions"
description: "What must be true of the work."
kind: rule
iso_kind: normative
iso_27001: "A.8.28, 7.5.1 b"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:31:00Z, pr: 13}
---

# Conventions

**What it is:** What must be true of the work.\
**Why it exists:** Agents start fresh each session, so an unwritten habit is lost each time.\
**Create it when:** Every session does it differently.\
**Update it when:** An agent got something wrong that a line here would have stopped.\
**Easy to get wrong:** Repeating what a tool already enforces.\
**Goes with:** [Principles](../policy/principles.md), automated checks.

Start with only what an agent has got wrong, or couldn't guess. One rule per line, in the
present tense. If a decision created the rule, link to it.

| Rule | Came from |
| --- | --- |
| Art made by AI is a placeholder or a suggestion. Art is finished only when a human approves it or makes it | [Decision on art](https://github.com/elhedran/sticky-hopper-remix/issues/7) |
| Art is kept as SVG, and the build makes the image files from it. Nobody edits the built images | [Decision on art](https://github.com/elhedran/sticky-hopper-remix/issues/7) |
| Art is layered over the game's own textures and models. The mod never includes a copy of Mojang's files | [Decision on art](https://github.com/elhedran/sticky-hopper-remix/issues/7) |
| Code is copied only from the original [Sticky Hopper](https://github.com/SoGCuicui/Sticky-Hopper) | [Decision on the licence](https://github.com/elhedran/sticky-hopper-remix/issues/6) |
| Nobody working on this mod opens Copper Hopper's code. Lithium's code can be read, but not copied | [Decision on the licence](https://github.com/elhedran/sticky-hopper-remix/issues/6) |
