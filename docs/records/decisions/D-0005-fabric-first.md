---
type: Decision
id: D-0005
title: "Build for Fabric first, and put Paper on hold"
description: "We chose to build a Fabric mod that also works with Lithium, and to leave a Paper version for later."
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

On 30 December 2026 we chose to build Sticky Hopper Remix as a Fabric mod, tested with and without
Lithium. A Paper version is on hold.

# Reason

Paper can't load Fabric mods, so it would need a separate plugin. A plugin can't add a real new
block. It would have to use a normal hopper with a hidden tag, and keep that tag through placing,
breaking and crafting. A server can also switch off the hopper events the plugin would rely on.

We considered building both together. That is two code bases before the idea has been tried once.
A data pack was ruled out too: it can't add a block or change how hoppers move items.

Lithium is included from the start because it changes hopper code, and it caused trouble for the
original mod.

# Rule it created

None. The requirements name the platform they cover.
