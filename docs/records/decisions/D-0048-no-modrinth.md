---
type: Decision
id: D-0048
title: "Release on GitHub and CurseForge, and leave Modrinth out"
description: "We chose not to publish on Modrinth, because its rules may not allow a mod whose code is written by AI."
decision_status: Accepted
status: stable
kind: proof
iso_kind: evidential
iso_27001: "7.5.1 b"
owner: "human:elhedran"
date: 2026-12-31
decided_by: "human:elhedran"
replaces: []
replaced_by: []
stale_after: "2027-06-30T00:00:00Z"
---

# Decision

On 31 December 2026 we chose to release on GitHub and CurseForge only, and to leave Modrinth out.

# Reason

Modrinth bans projects made mostly by generative AI. Claude writes this mod's code and tests, so
Modrinth could refuse the mod, or take it down once players use it. The
[risk](../risks/R-0045-modrinth-ai-rules.md) has what we know, which comes from search results.

We considered asking Modrinth first, and having a person make more of the mod by hand. Either could
be tried later if players ask for a Modrinth page.

The build still downloads Lithium from Modrinth to test with it. That doesn't publish anything.

# Rule it created

Step 5 of the [release steps](../../procedures/release.md) names where we publish.
