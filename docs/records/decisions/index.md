# Decisions

One file per decision, named after its id, such as `D-0042-short-name.md`.

To list them, open this folder or run `node .github/scripts/records.mjs`. It shows which are in
force and which were replaced.

## When to record one

Record a choice if someone would later ask "why?" **and** undoing it would need a discussion. Leave
out names, wording and other small choices; the pull request is enough.

1. Open a ticket for it. Its number becomes the id. Copy the [template](TEMPLATE.md).
2. Get it approved by the person in the [role table](../../framework/roles.md#who-decides), in its own
   pull request. Code that relies on it waits.
3. If it creates a rule, put the rule in a standard or procedure and link the two.

## Example

- [D-0000 Example (invented): Delete uploaded files after 30 days](EXAMPLE.md): We chose to delete uploaded files after 30 days instead of keeping them until someone removes them.
