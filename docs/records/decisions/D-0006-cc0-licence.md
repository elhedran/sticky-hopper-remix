---
type: Decision
id: D-0006
title: "Release as CC0, and reuse only the original mod's code"
description: "We chose the CC0 licence, and to copy code only from the original Sticky Hopper mod."
decision_status: Accepted
status: stable
kind: proof
iso_kind: evidential
iso_27001: "7.5.1 b"
owner: "human:elhedran"
date: 2026-12-30
decided_by: "human:elhedran"
replaces: []
replaced_by: []
stale_after: "2027-06-30T00:00:00Z"
---

# Decision

On 30 December 2026 we chose to release Sticky Hopper Remix as CC0, and to copy code only from the
[original Sticky Hopper](https://github.com/SoGCuicui/Sticky-Hopper). We credit its author, though
CC0 doesn't require it.

# Reason

The original is CC0, so this project can use it freely, and others can do the same with ours.

Copper Hopper is a similar mod under the MIT licence, and MIT code can't be released again as CC0.
We chose not to read its code at all, so nobody has to wonder whether some was copied. We read
Lithium's code to work with it, but copy none of it.

We use the original as a guide for a rewrite instead of porting it. Minecraft 26.1 changed the code
names and build setup that it relies on.

# Rule it created

The rules on reusing code and on Mojang's art in [conventions](../../standards/conventions.md).
