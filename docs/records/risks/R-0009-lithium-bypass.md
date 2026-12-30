---
type: Risk
id: R-0009
title: "Lithium could bypass the sticky rule or change transfer timing"
description: "Lithium replaces hopper code, so a sticky hopper could push out its last item or move items at the wrong speed. Guarded by running every test with Lithium too."
raised_by: "claude-code"
level: "Medium"
level_reason: "Sorting would break for players who use Lithium, but the last item is moved, not lost"
level_date: 2026-12-30
level_confirmed_by: "human:elhedran"
owner: "human:elhedran"
response: Guard against it
must_be_done_before: "The first release is published"
responsible: "claude-code"
accepted_by: ""
closed_by: ""
closed_on: ""
stale_after: "2027-06-30T00:00:00Z"
risk_status: Open
status: stable
kind: rule
iso_kind: normative
iso_27001: "6.1.3 e, 8.2, 8.3"
---

# What we know

Lithium is a performance mod that replaces Minecraft's hopper code. Its own push code could skip our
rule, so a sticky hopper pushes out its last item. It could also change how fast items move, because
it counts held items as "not empty".

The original Sticky Hopper mod hit this. Its author switched off Lithium's hopper optimisation.

This comes from reading code and the original mod's history. Nobody has run it yet.

# Response

On 30 December 2026 elhedran chose to guard against it. We can't control what Lithium changes, but
we can notice when it breaks the rule:

- The *Tests* check runs every test on plain Fabric, and again with Lithium installed. A failure in
  either blocks the merge.
- The push rule is tried with Lithium first, before the rest of the block is built.
- The tests run again whenever we move to a new Lithium version.

**If that gets too complex,** we do what the original mod did: our mod tells Lithium to switch off its
hopper optimisation. The sticky rule then works through Minecraft's own code. The cost is that every
hopper in the game loses Lithium's speed-up, not only sticky ones, so the release notes say so. The
tests still run with Lithium installed.

# Proof it's closed

The tests for AC-1 and AC-8 in the [block requirement](../../requirements/REQ-0004-sticky-hopper-block.md)
pass with Lithium installed, and the *Tests* check is required on `main`.
