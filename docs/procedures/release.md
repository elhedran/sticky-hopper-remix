---
type: Procedure
title: "Release"
description: "How work reaches users, and how to undo it."
kind: rule
iso_kind: normative
iso_27001: "A.8.32"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
  - {by: "human:elhedran", at: 2026-12-30T12:42:00Z, pr: 17}
  - {by: "human:elhedran", at: 2026-12-31T06:27:00Z, pr: 46}
  - {by: "human:elhedran", at: 2026-12-31T06:54:00Z, pr: 60}
  - {by: "human:elhedran", at: 2026-12-31T07:09:00Z, pr: 66}
---

# Release

**What it is:** How work reaches users, and how to undo it.\
**Why it exists:** Releasing is hard to undo, so nobody should be working out the steps on the day.\
**Create it when:** Before the first release.\
**Update it when:** A release went wrong, or needed a step that isn't here.\
**Easy to get wrong:** Finding out how to undo it after it breaks.\
**Goes with:** [Incidents](incidents.md), [risk levels](../framework/risk-levels.md).

Releasing to users is always at the "ask first" level.

1. **Check it is ready.** Every ticket in it is closed with evidence, and no open risk says it must
   be done before this release. Code merges on test evidence, so this is where a person checks it.
   Claude lists, on the release ticket, for the product owner:
   - what merged since the last release without a person's approval
   - every test that was changed or removed, and why
   - every acceptance criterion that no test could prove
2. **Write the notes** as a draft GitHub Release: what changed, and which Minecraft
   versions it works with. The title names the mod loader and the Minecraft version we test, such as
   `Sticky Hopper Remix 0.1.0 (Fabric 26.4.1)`. Attach the mod file. Releases here are immutable: once published, the
   file and tag can't change, so try that exact file in a test world while it is a draft.
3. **Say how to undo it.** A published file is never replaced, and removing it from a site doesn't
   remove it from anyone's game. So the product owner marks the bad version, or hides it, on every
   site and says what is wrong. Then a fix goes out under a new version number. Removing the mod can
   delete its blocks and what is in them, so the notes tell players to back up their world first.
   Practise these steps once before the first release.
4. **Get approval** from the person in the [role table](../framework/roles.md#who-decides), as a
   comment on the release ticket.
5. **Release.** The product owner publishes the draft on GitHub. If the mod has a CurseForge page,
   the same file goes there too. We [don't publish on Modrinth](../records/decisions/D-0048-no-modrinth.md).
   An agent never presses publish.
6. **Check that it works** for users: download the file from each site and load it in a test world,
   on plain Fabric and with Lithium. Watch for problem reports for a week. If it doesn't work, undo
   it and follow [incidents](incidents.md).

## Preview releases

A preview lets people try the mod before a full release. Its version ends in `-pre1`, `-pre2` and so
on, and it is marked as a pre-release on GitHub. It goes only on GitHub.

It follows the steps above, with these differences:

- The notes start by saying it is a preview, what isn't finished, and to use a test world.
- Placeholder art is fine, if the notes say so.
- Whatever must be done "before the first release" can wait for the first full release. That includes
  risks, practising how to undo a release, and the leader review. The notes name any open risk that
  could affect players.
- Step 6 needs no week of watching. Problems people report are fixed in the next preview or the full
  release.
