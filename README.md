---
type: Guide
title: "Sticky Hopper Remix"
description: "What the mod is, where the project is up to, and where to find things."
kind: help
iso_kind: informative
iso_27001: "none"
owner: "human:elhedran"
status: draft
stale_after: "2027-06-30T00:00:00Z"
---

# Sticky Hopper Remix

A Fabric mod for Minecraft Java that adds one block, the sticky hopper. It works like a normal
hopper, except that automation can never take the last item from a slot. Players still can, with
normal clicks. A sticky hopper minecart that follows the same rule comes second.

**Where it is up to:** planning. There is no code and nothing to download yet.

## Find your way around

- [Principles](docs/policy/principles.md): what the mod is for, and how trade-offs are settled.
- [Requirements](docs/requirements/index.md): what it must do, and what it won't.
- [Decisions](docs/records/decisions/index.md) and [risks](docs/records/risks/index.md).
- [How to contribute](docs/procedures/contributing.md): how people and AI agents work here.
- [Index](AGENTS.md): every other document.

## Credit

The idea comes from the original [Sticky Hopper](https://github.com/SoGCuicui/Sticky-Hopper) mod by
SoGCuicui.

## The process

These documents started from a template, version 1, 28 December 2026.
[Set up a product](docs/procedures/setup.md#take-improvements-from-the-template) says how to take
later improvements from it.

The document checks need Node 22 or later and nothing else:

```
node .github/scripts/check-documents.mjs
node .github/scripts/records.mjs
node --test ".github/scripts/*.test.mjs"
```
