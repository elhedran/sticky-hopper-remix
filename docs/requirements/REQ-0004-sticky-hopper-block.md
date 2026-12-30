---
type: Requirement
id: REQ-0004
title: "Players can use a hopper that never gives up the last item in a slot"
description: "A sticky hopper block that works like a normal hopper, except that automation can't take the last item from a slot."
requirement_status: Approved
status: stable
kind: rule
iso_kind: normative
iso_27001: "4.3"
owner: "human:elhedran"
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:31:00Z, pr: 14}
---

# Goal

Players want an organised base without expert redstone or constant upkeep. The sticky hopper gives
them one simple rule to build with: **automation can never take the last item from a slot. Players
still can, with normal clicks.** In every other way it is a normal hopper.

# Non-goals

- No sticky hopper minecart. It gets its own requirement. Other sticky blocks are parked.
- No Paper version, and no Minecraft version other than the one below.
- No special handling for unstackable items, and no limit of one slot for each item.
- No way to turn it back into a normal hopper, just as a sticky piston can't be turned back.
- No particles, special keys, extra clicks or settings.
- The mod's name, descriptions and notes never call it an item filter.
- No promise about mods other than Lithium.

# Acceptance criteria

**The rule**

- **AC-1:** A slot holding one item keeps it, whether the sticky hopper is pushing items out, or a hopper or
  hopper minecart below is pulling from it. With two or more, all but one can leave.
- **AC-2:** An empty slot accepts any item. The same item may end up in two slots, and each keeps its last one.
- **AC-3:** An unstackable item stays until a player removes it. Five of them block the hopper.

**Like a normal hopper**

- **AC-4:** Clicking, shift-clicking and dragging work the same, including taking the last item.
- **AC-5:** A comparator reads the same as for a normal hopper with the same contents, held items included.
- **AC-6:** A redstone signal locks it, and redstone dust can be placed on top.
- **AC-7:** Once each one holds its items, a line of sticky hoppers moves items as fast as normal hoppers.
- **AC-8:** A pickaxe mines it properly. It drops itself and everything inside, held items included.
- **AC-9:** It keeps its contents when the world is saved and loaded again.

**Getting and recognising it**

- **AC-10:** A slimeball above a hopper crafts one sticky hopper.
- **AC-11:** It has green slime on the block and the item. Players can tell it from a normal hopper from the
  top, the sides and in the inventory, by shape as well as colour.
- **AC-12:** With a resource pack that changes the hopper's textures, the slime appears over the pack's hopper.
- **AC-13:** A human has approved or made the final art.
- **AC-14:** The mod is called Sticky Hopper Remix. The block is called Sticky Hopper, with the permanent id
  `sticky_hopper_remix:sticky_hopper`.

**Where it works**

- **AC-15:** It runs on Fabric, on the newest Minecraft Java release when building starts: 26.4.1 on
  30 December 2026.
- **AC-16:** Every check above passes on plain Fabric and with Lithium, in single player and on a server.

# Rules and risks

- [Conventions](../standards/conventions.md): art, and which code can be reused.
- Decisions: [Fabric first](https://github.com/elhedran/sticky-hopper-remix/issues/5), [licence](https://github.com/elhedran/sticky-hopper-remix/issues/6) and [art](https://github.com/elhedran/sticky-hopper-remix/issues/7).
- [Lithium could bypass the rule](https://github.com/elhedran/sticky-hopper-remix/issues/9): an open risk. It doesn't stop the building, but
  must be dealt with before the first release.
