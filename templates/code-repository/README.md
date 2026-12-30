# Files for a linked code repository

Copy these when you [link a code repository](../../docs/procedures/link-code-repository.md). Replace
`OWNER/PRODUCT` with this repository's name.

| File | Where it goes |
| --- | --- |
| `AGENTS-lines.md` | Add its lines to the code's `CLAUDE.md` if there is one, or its `AGENTS.md` if not. By default, Claude Code ignores `AGENTS.md` when a `CLAUDE.md` exists |
| `.github/pull_request_template.md` | The same place. If there is one already, add the lines to it |
| `.github/workflows/ticket-link.yml` | The same place |

The *Ticket link* check only sees that a ticket is named. It can't read a private product
repository, so the reviewer checks that the ticket fits and that any decision is approved.
