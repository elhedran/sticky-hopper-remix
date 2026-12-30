---
type: Decision
id: D-0007
title: "Draw art as SVG, layered over the game's own hopper"
description: "We chose to keep art as SVG source that the build turns into game images, drawn over the hopper the player already has."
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

On 30 December 2026 we chose to draw the mod's art as SVG files. The build turns them into the image
files Minecraft needs. The slime is layered over the hopper from the player's own game or resource
pack, starting with vanilla's.

# Reason

SVG is text, so art can be reviewed, changed and rebuilt like code, by a person or an agent.

Layering lets the block change with the player's resource pack. We considered shipping a complete
set of sticky hopper images. Those would ignore resource packs, and would contain Mojang's art,
which we can't release as CC0.

AI can draw placeholders and suggestions, but the owner has seen AI art before and doesn't count it
as finished without a human's approval.

Nobody has built this yet. We expect Minecraft's model files to allow the layering, but slime may
not line up on a pack that changes the hopper's shape a lot.

# Rule it created

The rules on art in [conventions](../../standards/conventions.md).
