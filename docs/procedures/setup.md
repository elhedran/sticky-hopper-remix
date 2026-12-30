---
type: Procedure
title: "Set up a product"
description: "What to settle before other work starts, and the smallest version that is useful."
kind: rule
iso_kind: normative
iso_27001: "4.3, 6.2"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Set up a product

**What it is:** What to settle before other work starts, and the smallest version that is useful.\
**Why it exists:** How work is done depends on the product, so the template can't decide it for you.\
**Create it when:** It comes with the template.\
**Update it when:** A product had to stop because setup missed something.\
**Easy to get wrong:** Filling in everything at once.\
**Goes with:** [Controls list](../framework/controls.md), [workflow](workflow.md).

Until the day one documents are approved, only setup work is allowed.

## Day one documents

[Principles](../policy/principles.md), [roles](../framework/roles.md),
[risk levels](../framework/risk-levels.md), [organization links](../framework/organization.md),
[repositories and access](../framework/repositories.md),
[document rules](../framework/document-rules.md), [workflow](workflow.md),
[tickets](tickets.md), [how to contribute](contributing.md) and
[risk treatment process](risk-treatment.md).

## The smallest version

For one person or a small project:

- the day one documents, kept short
- the **Ticket** and **Question** forms
- no skills, Project views or scheduled reminders until you want them

One person working alone can keep these documents in the code repository. Move them to their own
when a second code repository appears, or when someone should see one but not the other.

## Steps

1. **Answer the questions** below with the people who will do the work.
2. **Open an issue for each question you can't answer yet**, using the **Question** form and the
   `setup` label. Work that depends on it waits.
3. **Fill in the day one documents** and get each one [approved](../framework/document-rules.md#change-a-document).
4. **Set up GitHub**, as listed below.
5. **[Link each code repository](link-code-repository.md).**
6. **Close every `setup` issue.** Then other work can start.

## Questions to settle

| Question | Where the answer goes |
| --- | --- |
| What is this for, who does it help, and what would make it a success? | [Principles](../policy/principles.md) |
| Who is on the team, who decides what, and who is each person's deputy? | [Roles](../framework/roles.md) |
| Which organization policies apply, and who do we ask above us? | [Organization links](../framework/organization.md) |
| How much risk is acceptable, and how long can a question wait? | [Risk levels](../framework/risk-levels.md) |
| Which repositories are there, and who can read each one? | [Repositories](../framework/repositories.md) |
| How much planning does this need, and what is the usual appetite? | [Workflow](workflow.md#planning-depth) |
| Which features are the keystones, worth polishing? | [Principles](../policy/principles.md) |
| Who needs to see progress, and do they use GitHub? | [See progress](progress.md) |
| How is it released and undone, and who do we call? Settle before the first release. | [Release](release.md), [incidents](incidents.md) |
| How often do leaders review it all? | [Leader review](leader-review.md) |

## Set up GitHub

A copy or a GitHub template brings the files but none of these settings:

- **Labels:** run `node .github/scripts/labels.mjs` and create each label it lists.
- **Rules for `main`:** changes only by pull request; require the *Documents* and *Approval* checks;
  no force pushes. With two or more people, require one approving review.
- **`CODEOWNERS`:** match it to the [role table](../framework/roles.md).
- **A Project** with the views in [see progress](progress.md).

Rules on a private repository may need a paid GitHub plan. Without one, the checks still run, but
nothing stops a merge. Agree to wait for them.

## Take improvements from the template

1. Write the template's version, from the README, in your own README when you copy it.
2. To update, compare your files with the template's changes since that version.
3. Take the changes that help, as an ordinary pull request. Your approved answers win over the
   template's defaults.

## Move from another tracker

Move open work, decisions still in force and open risks. Leave finished work where it is, make it
read-only, and link to it from your README.
