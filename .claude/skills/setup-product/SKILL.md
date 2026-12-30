---
name: setup-product
description: Set up a new product from this template, or finish a setup that was started. Asks the questions the template can't answer, drafts the day one documents and lists the GitHub settings to make.
---

# Setup product

Follow [set up a product](../../../docs/procedures/setup.md). If this skill disagrees with it, the
document wins.

1. Read that document and every day one document it lists. Work out what is already answered. Ask if
   this is the smallest version, for one person or a small project.
2. Ask the questions in *Questions to settle*, a few at a time, starting with direction and people.
   Give a sensible default for each. Never invent a name, a policy or a limit.
3. After each group, fill in the documents and remove the TODOs you settled. Leave them as `draft`.
4. For each question nobody can answer yet, offer to open an issue with the `question` and `setup`
   labels. Say who should answer it.
5. List the GitHub settings still to make. Show the exact commands or pages. Ask before you change
   any setting or create anything.
6. Use the `link-code-repository` skill for each code repository.
7. Run `node .github/scripts/check-documents.mjs`. Then say what is done, what waits, and who must
   approve each document. Don't approve anything yourself.
