---
name: settle-document
description: Fill in an unfinished document in this repository by asking the questions it leaves open, then get it ready for approval. Use for any document that is still a draft or has TODOs, or when the controls list says it is time to start one.
---

# Settle document

Follow [document rules](../../../docs/framework/document-rules.md). If this skill disagrees with them,
they win.

1. Read the document, what it goes with, and its line in the
   [controls list](../../../docs/framework/controls.md). If it is "Not yet" and what should prompt it
   hasn't happened, say so and ask whether to go on.
2. Turn each TODO into a plain question with a suggested answer. Ask them a few at a time. Never
   invent an answer.
3. Write the smallest version that solves the problem. Keep the six lines at the top, and make sure
   "Why it exists" is true here.
4. If a question can't be answered yet, offer to raise it as an issue, and keep the document a draft.
5. Update its line in the controls list. Run `node .github/scripts/check-documents.mjs`.
6. Offer to open a pull request. Say who must approve it. Don't approve it yourself.
