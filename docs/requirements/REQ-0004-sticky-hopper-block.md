---
type: Requirement
id: REQ-0004
title: "Players can use a hopper that never pushes out the last item in a slot"
description: "A sticky hopper block that works like a normal hopper, except that it never pushes out the last item in a slot."
requirement_status: Approved
status: stable
kind: rule
iso_kind: normative
iso_27001: "4.3"
owner: "human:elhedran"
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:31:00Z, pr: 14}
  - {by: "human:elhedran", at: 2026-12-30T15:16:00Z, pr: 30}
  - {by: "human:elhedran", at: 2026-12-31T06:43:00Z, pr: 52}
---

# Goal

Players want an organised base without expert redstone or constant upkeep. The sticky hopper gives
them one simple rule to build with: **a sticky hopper never pushes out the last item in a slot.**
Anything else can still take that item, just as from a normal hopper: a player, or a hopper or hopper
minecart below. In every other way it is a normal hopper.

# Non-goals

- No sticky hopper minecart. Hopper minecarts never push items, so the rule would do nothing there,
  and a different rule would make "sticky" mean two things. Other sticky blocks are parked.
- No Paper version, and no Minecraft version before 26.4.1.
- It doesn't stop anything else from taking the last item. The rule is only about what it pushes.
- No special handling for unstackable items, and no limit of one slot for each item.
- No way to turn it back into a normal hopper, just as a sticky piston can't be turned back.
- No particles, special keys, extra clicks or settings of its own.
- The mod's name, descriptions and notes never call it an item filter.
- No promise about mods other than Lithium.

# Acceptance criteria

**The rule**

- **AC-1:** It never pushes out the last item in a slot. With two or more, it pushes all but one.
- **AC-2:** A hopper or hopper minecart below can pull every item from it, including the last in a
  slot, just as from a normal hopper.
- **AC-3:** An empty slot accepts any item. The same item may end up in two slots, and it keeps the
  last one in each when pushing.
- **AC-4:** It never pushes out an unstackable item. Five of them block it until something else takes
  one.

**Like a normal hopper**

- **AC-5:** Clicking, shift-clicking and dragging work the same, including taking the last item.
- **AC-6:** A comparator reads the same as for a normal hopper with the same contents, held items included.
- **AC-7:** A redstone signal locks it, and redstone dust can be placed on top.
- **AC-8:** Once each one holds its items, a line of sticky hoppers moves items as fast as normal hoppers.
- **AC-9:** A pickaxe mines it properly. It drops itself and everything inside, held items included.
- **AC-10:** It keeps its contents when the world is saved and loaded again.

**Getting and recognising it**

- **AC-11:** A slimeball above a hopper crafts one sticky hopper.
- **AC-12:** It has green slime on the block and the item. Players can tell it from a normal hopper from the
  top, the sides and in the inventory, by shape as well as colour.
- **AC-13:** With a resource pack that changes the hopper's textures, the slime appears over the pack's hopper.
- **AC-14:** A human has approved or made the final art, at every size it comes in.
- **AC-18:** The SVG source draws the slime as shapes, not pixel squares. The build makes it at 16, 32,
  64 and 128 pixels from that source, and each larger size shows more detail.
- **AC-19:** Players get the 16 pixel art, vanilla's size, unless they choose otherwise. The larger sizes
  come with the mod as optional resource packs, switched on in Minecraft's own menu.
- **AC-15:** The mod is called Sticky Hopper Remix. The block is called Sticky Hopper, with the permanent id
  `sticky_hopper_remix:sticky_hopper`.

**Where it works**

- **AC-16:** It runs on Fabric, on Minecraft Java 26.4.1 or later. We test it on 26.4.1. Later versions can
  load it, but we don't promise it works on them until we have tested them.
- **AC-17:** Every check above passes on plain Fabric and with Lithium, in single player and on a server.

# Rules and risks

- [Conventions](../standards/conventions.md): art, and which code can be reused.
- Decisions: [Fabric first](https://github.com/elhedran/sticky-hopper-remix/issues/5), [licence](https://github.com/elhedran/sticky-hopper-remix/issues/6) and [art](https://github.com/elhedran/sticky-hopper-remix/issues/7).
- [Lithium could bypass the rule](https://github.com/elhedran/sticky-hopper-remix/issues/9): an open risk. It doesn't stop the building, but
  must be dealt with before the first release.
