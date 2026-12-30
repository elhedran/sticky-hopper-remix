---
type: Risk
id: R-0015
title: "Code merges without a person looking at it"
description: "A fault could reach main unseen, because the agent that writes the code also writes its tests. Accepted, with a person's check at each release."
raised_by: "claude-code"
level: "Medium"
level_reason: "A fault on main can be undone, and nothing reaches players until a person has checked the release"
level_date: 2026-12-30
level_confirmed_by: "human:elhedran"
owner: "human:elhedran"
response: Accept it
must_be_done_before: ""
responsible: "human:elhedran"
accepted_by: "human:elhedran"
closed_by: ""
closed_on: ""
stale_after: "2027-06-30T00:00:00Z"
risk_status: Open
status: stable
kind: rule
iso_kind: normative
iso_27001: "6.1.3 e, 8.2, 8.3"
---

# What we know

The same agent writes the code and its tests. A test could pass and still miss the point, so a fault
could reach `main` without anyone seeing it. It could then sit there until the next release.

These limit it:

- A person approves the acceptance criteria that the tests must prove.
- Tests run on plain Fabric and with Lithium.
- High-risk work, such as anything that could lose items, still needs a person.
- Before each release, a person looks at what merged without them and tries the exact file.

# Response

On 30 December 2026 elhedran accepted the risk of code-only changes merging without their review.
Their check comes as part of the release process instead. Their review time goes on documents, such
as risks and decisions, and tests are the evidence for code.

Look at this again on the review date, or sooner if a fault that a person would have caught reaches a
release.

# Proof it's closed

It stays open while code can merge without a person. It closes if that rule is dropped.
