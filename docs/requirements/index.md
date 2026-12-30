# Requirements

One file per requirement, named after its id, such as `REQ-0042-short-name.md`. The
[ticket rules](../procedures/tickets.md#does-it-need-a-requirement) say when one is needed.

To list them, open this folder or run `node .github/scripts/records.mjs`.

## Write one

1. Open a ticket to write it. Its number becomes the id. Copy the [template](TEMPLATE.md).
2. Before approving, check the open risks for any that must be closed first.
3. Get it [approved](../framework/document-rules.md#change-a-document) by pull request. That closes
   the ticket to write it.

## Plan to build it

A requirement stands by itself. When you plan to build it, open a new issue:

- Start its title with the id, such as `REQ-0042: Share a file`, so one search finds every issue
  that builds it.
- Link to the requirement by permalink, and copy nothing. On the file's page in GitHub, press `y` to
  get the permalink.
- Close it with a link to the evidence.

An approved requirement with no issue is agreed but not planned. One can have several issues. If it
changes, follow [the workflow](../procedures/workflow.md#if-a-requirement-changes).

## Example

- [REQ-0000 Example (invented): Staff can share files with each other](EXAMPLE.md): Staff can upload a file and send a colleague a link to it.
