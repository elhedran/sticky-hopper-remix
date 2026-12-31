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
hopper, except that it never pushes out the last item in a slot. Anything else can still take that
item, such as a player or a hopper below.

**Where it is up to:** the block works and is tested. The first release is a preview, `0.1.0-pre1`, for
trying out in a test world.

## Install it

You need Minecraft Java Edition 26.4.1, Fabric Loader 0.20.1 or later, and Fabric API. Later Minecraft
versions can load the mod, but we haven't tested them.

1. Run Minecraft 26.4.1 once from the Minecraft Launcher, then close the game and the launcher.
2. Run the [Fabric installer](https://fabricmc.net/use/installer/). On the **Client** tab, choose
   Minecraft **26.4.1** and select **Install**.
3. Download [Fabric API](https://modrinth.com/mod/fabric-api/versions) for 26.4.1.
4. Download the mod's `.jar` file from [Releases](https://github.com/elhedran/sticky-hopper-remix/releases).
5. Put both `.jar` files in your `mods` folder. Create the folder if it isn't there:
   - Windows: `%appdata%\.minecraft\mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
   - Linux: `~/.minecraft/mods`
6. In the launcher, choose the Fabric profile for 26.4.1 and select **Play**.

To play on a server, put both files in the `mods` folder of the Fabric server and of every player.

To craft a sticky hopper, put a slimeball directly above a hopper.

**Back up your world before you add or remove the mod.** Removing it can delete your sticky hoppers and
everything inside them.

## Find your way around

- [Principles](docs/policy/principles.md): what the mod is for, and how trade-offs are settled.
- [Requirements](docs/requirements/index.md): what it must do, and what it won't.
- [Decisions](docs/records/decisions/index.md) and [risks](docs/records/risks/index.md).
- [How to contribute](docs/procedures/contributing.md): how people and AI agents work here.
- [Index](AGENTS.md): every other document.

## Build and test it

You need Java 25. The first command builds the mod and runs its tests in the game on plain Fabric. The
second does the same with Lithium installed.

```
./gradlew build
./gradlew build -PwithLithium
```

This one plays the mod in a real single player world, so it opens a game window:

```bash
./gradlew runClientGameTest
```

Each test starts its name with the acceptance criterion it proves, such as `ac16`.

## Licence

[CC0 1.0](LICENSE): use, change and share it however you like, without asking. The
[licence decision](docs/records/decisions/D-0006-cc0-licence.md) says why. Minecraft's own art and code
aren't ours to give, and none of them are in this repository.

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
