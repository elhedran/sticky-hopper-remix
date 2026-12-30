---
name: link-code-repository
description: Connect a new or existing code repository to this product, or disconnect one. Use when a product gets its first code repository, takes on existing code, or drops one.
---

# Link code repository

Follow [link a code repository](../../../docs/procedures/link-code-repository.md). If this skill
disagrees with it, the document wins.

1. Ask which repository, whether the code already exists, who owns it and who can read it.
2. In the code repository, look for `CLAUDE.md`, `AGENTS.md`, a pull request template, workflows and
   contributing guides. Add to what is there; never overwrite it.
3. On a branch there, add the files from `templates/code-repository`, with the real names filled in.
   Show the changes before you commit or push.
4. If the code exists already, compare its conventions with the rules here. List any that clash, and
   offer to raise a question for each. Ask which known risks and decisions still matter.
5. On a branch here, add it to [repositories](../../../docs/framework/repositories.md).
6. List the settings a person must make: its rules for `main`, and adding it to the Project.
