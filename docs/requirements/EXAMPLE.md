---
type: Requirement
id: REQ-0000
title: "Example (invented): Staff can share files with each other"
description: "Staff can upload a file and send a colleague a link to it."
requirement_status: Approved
status: stable
kind: rule
iso_kind: normative
iso_27001: "4.3"
owner: "human:priya-example"
stale_after: 2027-06-30T00:00:00Z
verified: [{by: "human:sam-example", at: 2027-03-02T09:00:00Z, pr: 1}]
---

> **Invented example.** Nothing here applies to your work.

# Goal

Staff can upload a file and send a colleague a link, so they stop emailing large files.

# Non-goals

- Customers can't use it. That is separate work.
- No previews and no editing in the browser.

# Acceptance criteria

- A signed-in member of staff can upload a file of up to 1 GB and get a link.
- A colleague can download the file from that link.
- Someone who isn't signed in can't open the link.

# Rules and risks

- [Conventions](../standards/conventions.md): uploaded files are deleted after 30 days.
- [R-0000](../records/risks/EXAMPLE.md): files aren't scanned for viruses. This doesn't stop the
  work, because customers don't get access.
