# Summary field

A hopper that never pushes out the last item in a slot. One simple rule to help you keep your storage tidy, with no redstone needed.

# Description field

Paste everything below this line.

---

Sticky Hopper Remix adds one block: a hopper that holds on to the last item in each of its slots, and passes on the rest.

## The one rule

**A sticky hopper never pushes out the last item in a slot.**

Put in 5 stone, and it pushes out 4 and keeps 1. In every other way, it is a normal hopper.

## What can I build with it?

Try a chest that only collects the items you choose:

1. Place a storage chest.
2. Sneak and place a sticky hopper on top of it, so the hopper points down into the chest.
3. Put one item in each of the hopper's five slots, such as stone, dirt, sand, gravel and clay. Use only items that stack.
4. Place a drop-off chest on top of the hopper.

Now put your items in the top chest. Stone, dirt, sand, gravel and clay move down into storage. Everything else stays in the top chest, because the hopper has no free slot for it.

Fill all five slots. An empty slot accepts any item, then holds on to one of it. If you want fewer than five kinds, use the same item in more than one slot.

## Good to know

- **The last item can still be taken.** You can take it by hand. A hopper or hopper minecart below can pull it out too, just as from a normal hopper.
- **Items that don't stack never get pushed out.** A sword is always the last item in its slot. Five swords block the hopper until something takes one.
- **It is as fast as a normal hopper** once it holds its items.
- **Redstone works the same.** A signal locks it, and a comparator counts every item inside, including the ones it keeps.

## Recipe

Put a **slimeball** directly above a **hopper** in the crafting grid. You get one sticky hopper.

## Will it work for me?

| | |
| --- | --- |
| **Minecraft** | Java Edition 26.4.1 |
| **Mod loader** | Fabric |
| **Also needed** | [Fabric API](https://modrinth.com/mod/fabric-api) |
| **Single player** | Yes |
| **Servers** | Yes. Install it on the server and in every player's game |
| **Lithium** | Works with or without it |

Lithium changes how hoppers work, so we run our tests in the game both with and without it. We can't promise anything about other mods that change hoppers.

There is no Paper version.

**Back up your world before you remove the mod.** Removing it can delete your sticky hoppers and everything inside them.

## Why is it built this way?

**Why only one rule?** We want it to feel like part of Minecraft. One rule is easy to remember, and you can work out your own uses for it. That is also why swords and other items that don't stack get no special treatment.

**Why no settings?** You don't need to learn a new menu. If you can use a hopper, you can use this one.

**Why no sticky hopper minecart?** Hopper minecarts never push items out, so the rule would do nothing. A different rule would make "sticky" mean two things.

**Why can't I turn it back into a normal hopper?** It works like a sticky piston: once it is sticky, it stays sticky.

**Why no Paper version?** Paper can't load Fabric mods, and a Paper plugin can't add a real new block.

## Credits and licence

The idea comes from the original [Sticky Hopper](https://github.com/SoGCuicui/Sticky-Hopper) by **SoGCuicui**. Thank you!

This is a rewrite by elhedran, not an update of the original, and some things are different. For example, the original has another recipe, can be turned back, and has its own comparator rule.

The licence is CC0, like the original. You are free to use, change and share the mod, including in modpacks.

**Made with AI:** an AI agent wrote the code, the tests and this page. elhedran, a person, decides what the mod does and approves each release.

## Found a problem?

Tell us on the [issues page](https://github.com/elhedran/sticky-hopper-remix/issues). Please say which Minecraft version and which other mods you use. The [source code](https://github.com/elhedran/sticky-hopper-remix) is there too.
