---
type: Risk
id: R-0000
title: "Example (invented): Uploaded files aren't scanned for viruses"
description: "A member of staff could upload an infected file and a colleague could open it."
raised_by: "example-agent/1"
level: Medium
level_reason: "Internal users only"
level_date: 2027-03-03
level_confirmed_by: "human:sam-example"
owner: "human:sam-example"
response: Plan it
must_be_done_before: "Customers get access"
responsible: "example-agent/1"
accepted_by: ""
closed_by: ""
closed_on: ""
stale_after: 2027-06-30T00:00:00Z
risk_status: Open
status: stable
kind: rule
iso_kind: normative
iso_27001: "6.1.3 e, 8.2, 8.3"
---

> **Invented example** of a deferred risk. Nothing here applies to your work.

# What we know

Files are stored exactly as they are uploaded. Two scanning options were found, with a draft
plan for the simpler one.

# Response

Only staff can upload, and their laptops already scan files. That isn't true of customers, so
scanning must work before they get access.

# Proof it's closed

Not closed yet. It will be when a test file with a virus is blocked, with a link to the result.
