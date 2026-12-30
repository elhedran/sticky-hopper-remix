---
type: Framework
title: "Document rules"
description: "How to tell which document is current, and how to change one."
kind: rule
iso_kind: normative
iso_27001: "7.5"
owner: "human:elhedran"
status: stable
stale_after: "2027-06-30T00:00:00Z"
verified:
  - {by: "human:elhedran", at: 2026-12-30T11:10:00Z, pr: 1}
---

# Document rules

**What it is:** How to tell which document is current, and how to change one.\
**Why it exists:** Agents start each session with no memory, so they act on whatever is written.\
**Create it when:** Setting up.\
**Update it when:** Someone followed the wrong document, or couldn't tell how to change one.\
**Easy to get wrong:** Owners who don't know they are owners.\
**Goes with:** [Audit for stale documents](../procedures/document-audit.md).

## Which documents count

- Only a document that is `stable` on `main` is binding. A `draft` is a proposal.
- Until the [day one documents](../procedures/setup.md#day-one-documents) are `stable`, do only
  setup work.
- A file holds what we must follow or look back on. An issue holds work and conversation.

## Fields on every document

Documents use the Open Knowledge Format (OKF): markdown files that start with frontmatter.
`docs/` is the OKF bundle, so every `.md` file in it needs a `type`, except `index.md`.

| Field | What it holds |
| --- | --- |
| `type` | The tier (`Framework`, `Policy`, `Standard`, `Procedure`), `Guide`, or the kind of record |
| `title`, `description` | Its name, and one sentence saying what it is |
| `owner` | Who keeps it current: an id from the [role table](roles.md), human or AI. Tell them they own it |
| `status` | `draft`: not approved yet. `stable`: approved and current. `deprecated`: no longer used |
| `stale_after` | The review date, as a full date and time: `2027-06-30T00:00:00Z` |
| `kind`, `iso_kind` | Its one job (see below), and ISO's word for it |
| `iso_27001` | The matching clause, or `none`. These numbers were written from memory. Check them against the standard before you rely on them |
| `verified` | Who approved it, when, and in which pull request. Added on approval |

Every rule also starts with six lines: what it is, why it exists, when to create it, when to
update it, what is easy to get wrong, and what it goes with. If you can't fill in why it exists,
don't create it.

Records also have a status of their own, explained in their templates. Change both together.

## Change a document

Every change reaches `main` by pull request.

1. **Propose:** change the document on a branch and open a pull request. Say why.
2. **Fill in the approval:** in the same pull request, set `status: stable` and add the approver,
   the date and the pull request number. On a branch this is still only a proposal.

   ```yaml
   verified:
     - {by: "human:name", at: 2027-01-15T09:00:00Z, pr: 12}
   ```

3. **Approve:** the approver in the [role table](roles.md#who-decides) approves the pull request. If
   GitHub blocks them because their own agent opened it, their deputy approves and is the one named
   in `verified`. Someone working alone comments `Approved`, then re-runs the *Approval* check.
4. **Merge:** it counts from the moment it is on `main`.

- A change to what a document means needs a new `verified` line. Fixing a typo or a link doesn't.
- To save an unfinished draft, merge it as `draft`. It isn't binding.
- To replace a document, set the old one to `deprecated`, link to the new one, and remove the old
  one from the [index](../../AGENTS.md).
- To retire one, set it to `deprecated`, say why at the top, and update the
  [controls list](controls.md).

The *Approval* check confirms that the person named did approve. It doesn't know if they were the
right person for that document, so whoever merges checks the role table.

An approval records which person is accountable. It doesn't prove they pressed the button, because
agents work through a person's account. [Why it works this way](../guides/why-this-way.md) explains
the choice.

## Number a record

Requirements, risks and decisions take the number of an issue in this repository. Open the issue
first: issue 42 becomes `REQ-0042`, `R-0042` or `D-0042`. GitHub never gives out a number twice, so
two sessions can't clash. Ids are never reused.

## Every document does one job

If one is doing two, split it.

| Kind | How to write it | When an agent reads it | When an agent writes it |
| --- | --- | --- | --- |
| **Rule** (normative) | Present tense and binding: "Logs never contain email addresses" | Follow it, or stop and ask | Draft the change; it counts once the named approver agrees |
| **Proof** (evidential) | Past tense and dated: "On 3 March we chose..." | Rely on it as evidence, never as a rule | Write it when it happens. Don't rewrite it; add a new one that replaces it |
| **Help** (informative) | Explains and links, adds no rules | Use it to find the rule | Update it freely, as long as it adds no rule |
| **Control** (automated check) | Code that names the rule it enforces | Treat a failure as a stop: fix the work, not the check | Change it only when the rule changes, or the check is wrong |

A decision record is proof. If a decision creates a rule, the rule goes in a standard or a
procedure, and the two link to each other.

## When two documents disagree

- The higher one wins: [organization policy](organization.md), then framework, then policy, then
  standard, then procedure. A code repository's own conventions come last.
- A requirement says what to build. It doesn't override any of those.
- Help never outranks a rule.
- If a rule and a proof disagree, neither wins. Something needs fixing.
- If two documents at the same level disagree, ask the owner of the one above. For framework
  documents, ask the accountable leader.
