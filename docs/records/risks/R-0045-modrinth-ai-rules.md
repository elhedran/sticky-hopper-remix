---
type: Risk
id: R-0045
title: "Modrinth may not allow a mod whose code is written by AI"
description: "Modrinth bans projects made mostly by generative AI, and AI images on project pages. It could refuse this mod or take it down."
raised_by: "claude-community"
level: "Medium"
level_reason: "We could lose one of three release sites, or have the page taken down, but no player loses anything"
level_date: 2026-12-31
level_confirmed_by: ""
owner: "human:elhedran"
response: Undecided
must_be_done_before: ""
responsible: ""
accepted_by: ""
closed_by: ""
closed_on: ""
stale_after: "2027-06-30T00:00:00Z"
risk_status: New
status: draft
kind: rule
iso_kind: normative
iso_27001: "6.1.3 e, 8.2, 8.3"
---

# What we know

Modrinth changed its rules in August 2026. As search results describe them:

- A project can't be made mostly or entirely by generative AI. The rule is aimed at projects made by
  "prompting and testing" alone, with little or nothing made by a person.
- Where AI did a substantial part of the code, design or page, the project must say so with the
  "Contains AI-generated content" label.
- AI images aren't allowed on the project page, including the icon, pictures and banner.

Claude writes this mod's code, tests and page words. elhedran sets the direction, writes or approves
every requirement, and approves each release. Whether that is enough is for Modrinth to say. Our
[conventions](../../standards/conventions.md) let a person approve art that AI drew, which may not be
enough for Modrinth either.

For CurseForge, we found only a rule that AI pictures which could mislead need a notice.

**Nobody on the team has read the rules themselves.** Claude's machine can't open those pages. They are
the [content rules](https://modrinth.com/legal/rules) and
[how to disclose AI](https://support.modrinth.com/en/articles/16551575-disclosure-and-usage-of-ai).

Options:

1. **Ask Modrinth first**, describing plainly how the mod is made. Recommended.
2. **Release on GitHub and CurseForge only**, and leave Modrinth out.
3. **Have a person make more of it.** elhedran could draw the icon and art, for example. That settles
   the images, but maybe not the code.

Whichever we choose, the pages say openly that AI wrote the code.

# Response

Undecided.

# Proof it's closed

An answer from Modrinth that allows the project, or a decision to release without it.
