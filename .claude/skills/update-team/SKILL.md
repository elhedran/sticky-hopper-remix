---
name: update-team
description: Add, remove or change a person or AI agent on the team, including their role, deputy and access. Use when someone joins, leaves or changes role, or an agent's model version changes.
---

# Update team

Follow [team changes](../../../docs/procedures/team-changes.md). If this skill disagrees with it, the
document wins.

1. Ask who, what is changing, and from when. Offer to open an issue with the **Team change** form's
   questions answered.
2. Read the [role table](../../../docs/framework/roles.md) and
   [repositories](../../../docs/framework/repositories.md). Suggest a role, a deputy and the least
   access that works. Say if the change leaves a role or a deputy empty.
3. If someone is leaving, search the documents for their id and GitHub for their open issues and pull
   requests. List what needs a new owner, and ask who takes each one.
4. Draft the changes to the role table, repositories and `CODEOWNERS` on a branch.
5. List the access to give or remove, in every repository and tool. A person makes those changes.
6. Say who must approve it.
