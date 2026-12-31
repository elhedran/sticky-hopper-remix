---
type: Decision
id: D-0048
title: "Release on GitHub, with CurseForge optional and no Modrinth"
description: "We chose to release on GitHub, to treat CurseForge as an optional extra, and not to publish on Modrinth."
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

On 31 December 2026 we chose to release on GitHub. A CurseForge page is an optional extra, and no
release waits for it. We leave Modrinth out.

# Reason

elhedran is making this mod mainly for their own use, so it doesn't need to be on every site.

Modrinth bans projects made mostly by generative AI. Claude writes this mod's code and tests, so
Modrinth could refuse the mod, or take it down once players use it. The
[risk](../risks/R-0045-modrinth-ai-rules.md) has what we know, which comes from search results.

CurseForge doesn't ban mods made with AI. We read its
[moderation policies](https://support.curseforge.com/support/solutions/articles/9000197279-moderation-policies)
on 31 December 2026. Their one rule on AI is that a picture made or changed with AI needs a clear
notice if it could misrepresent the mod. Its
[blog](https://blog.curseforge.com/how-to-write-a-project-page-that-gets-downloads/) also advises
authors to say where they used AI, and to avoid AI logos and AI-written descriptions.

We considered asking Modrinth first, and having a person make more of the mod by hand. Either could
be tried later if players ask for a Modrinth page.

The build still downloads Lithium from Modrinth to test with it. That doesn't publish anything.

# Rule it created

Step 5 of the [release steps](../../procedures/release.md) names where we publish.
