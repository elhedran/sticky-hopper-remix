import assert from "node:assert/strict";
import test from "node:test";
import { approvers, isAlone, newClaims, problemsWith, reasonsForPerson } from "./check-approval.mjs";
import { brokenLinks, checkDocument, setupProblems } from "./check-documents.mjs";
import { claimsIn, problemsWith as evidenceProblems, testsIn } from "./check-evidence.mjs";
import { DAY_ONE, frontmatter, team, ticketsIn } from "./lib.mjs";
import { isStale } from "./stale-documents.mjs";
import { labelToAdd } from "./ticket-labels.mjs";

const ROLES = `## Who is on the team

| Role | Who | Human or AI | Id | GitHub account | Deputy |
| --- | --- | --- | --- | --- | --- |
| Accountable leader | Sam | Human | \`human:sam\` | \`@Sam-Dev\` | \`human:priya\` |
| Tech lead | Priya | Human | \`human:priya\` | @priya | \`human:sam\` |
| Builder | Helper | AI | \`helper/1\` | @priya | |
| Reviewer | TODO | TODO | TODO: \`human:name\` | TODO: \`@account\` | |

## Next`;
const members = team(ROLES);
const page = (extra) => `---
type: Policy
title: "T"
description: "D"
kind: rule
owner: "human:sam"
stale_after: 2027-06-30T00:00:00Z
${extra}
---
**What it is:** **Why it exists:** **Create it when:** **Update it when:** **Easy to get wrong:** **Goes with:**`;
const good = 'status: stable\nverified:\n  - {by: "human:sam", at: 2027-01-15T09:00:00Z, pr: 12}';

test("reads the team table and skips unfilled rows", () => {
  assert.deepEqual(members.map((m) => m.id), ["human:sam", "human:priya", "helper/1"]);
  assert.equal(members[0].account, "sam-dev");
  assert.equal(isAlone(members), false);
});
test("ignores an example approval in a comment", () => {
  assert.deepEqual(frontmatter('---\nverified: []   # like [{by: "human:name", pr: 12}]\n---\n').verified, []);
});
test("reads Windows line endings", () => {
  assert.equal(frontmatter(page(good).replaceAll("\n", "\r\n")).status, "stable");
});
test("accepts a complete approved document", () => assert.deepEqual(checkDocument("docs/a.md", page(good), members), []));
test("a draft may have TODOs; a stable document may not", () => {
  assert.deepEqual(checkDocument("docs/a.md", page("status: draft") + "TODO", members), []);
  assert.match(checkDocument("docs/a.md", page(good) + " TODO", members).join(), /still has a TODO/);
});
test("a stable document needs a human approver", () => {
  assert.match(checkDocument("docs/a.md", page("status: stable"), members).join(), /nobody has verified/);
  assert.match(checkDocument("docs/a.md", page(good.replace("human:sam", "helper/1")), members).join(), /isn't a human/);
});
test("a record's id matches its name", () => {
  const risk = page("status: draft\nid: R-0042").replace("Policy", "Risk");
  assert.deepEqual(checkDocument("docs/records/risks/R-0042-x.md", risk), []);
  assert.match(checkDocument("docs/records/risks/R-0043-x.md", risk).join(), /doesn't match/);
});
test("finds broken files and headings, not links in code", () => {
  const exists = (p) => p.replaceAll("\\", "/") === "docs/b.md";
  const text = "[a](b.md) [b](c.md) [c](b.md#yes-it-is) [d](b.md#no) [e](https://x.y) `[f](z.md)`";
  assert.deepEqual(brokenLinks("docs/a.md", text, exists, () => "## Yes, it is"), ["c.md", "b.md#no"]);
});
test("no requirement is approved before setup is done", () => {
  const done = Object.fromEntries(DAY_ONE.map((p) => [p, "stable"]));
  assert.deepEqual(setupProblems(done, ["r"]), []);
  assert.equal(setupProblems({ ...done, [DAY_ONE[0]]: "draft" }, ["r"]).length, 1);
});
const review = (login, state, commit_id = "new", body = "") => ({ user: { login }, state, commit_id, body });
const check = (reviews, comments = [], alone = false) => approvers({ reviews, comments, author: "me", head: "new", alone });
test("only the newest review of the latest version counts", () => {
  assert.ok(check([review("Priya", "APPROVED")]).has("priya"));
  assert.equal(check([review("priya", "APPROVED", "old")]).size, 0);
  assert.equal(check([review("priya", "APPROVED"), review("priya", "CHANGES_REQUESTED")]).size, 0);
  assert.equal(check([review("priya", "APPROVED", "new", "🤖 Agent, acting for Priya")]).size, 0);
});
test("a comment counts only for someone working alone", () => {
  const said = (body) => [{ user: { login: "Me" }, body }];
  assert.equal(check([], said("Approved")).size, 0);
  assert.ok(check([], said("Approved"), true).has("me"));
  assert.equal(check([], said("🤖 Agent, acting for Me: approved"), true).size, 0);
  assert.equal(check([], said("Not approved"), true).size, 0);
});
test("only new approvals are checked", () => {
  const after = frontmatter(page(good));
  assert.equal(newClaims(null, after).length, 1);
  assert.equal(newClaims(after, after).length, 0);
  assert.equal(newClaims({ accepted_by: "", verified: [] }, { accepted_by: "human:sam", verified: [] }).length, 1);
});
test("the named approver must be the one who approved", () => {
  const claims = [{ by: "human:sam", pr: 12 }];
  assert.deepEqual(problemsWith("a", claims, members, new Set(["sam-dev"]), 12), []);
  assert.match(problemsWith("a", claims, members, new Set(["priya"]), 12)[0], /hasn't approved/);
  assert.match(problemsWith("a", claims, members, new Set(["sam-dev"]), 13)[0], /this is 13/);
  assert.match(problemsWith("a", [{ by: "helper/1" }], members, new Set(["priya"]), 12)[0], /isn't a human/);
});
test("adds the form's appetite only when there is no label", () => {
  assert.equal(labelToAdd("### Appetite\n\npolished\n\n### Risk level\n\nlow", []), "appetite: polished");
  assert.equal(labelToAdd("### Appetite\r\n\r\nsolid\r\n", []), "appetite: solid");
  assert.equal(labelToAdd("### Appetite\n\nsolid", ["appetite: sketch"]), null);
  assert.equal(labelToAdd("no form", []), null);
});
test("only approved, open documents go stale", () => {
  const now = Date.parse("2028-01-01");
  assert.equal(isStale({ status: "stable", stale_after: "2027-01-01T00:00:00Z" }, now), true);
  assert.equal(isStale({ status: "draft", stale_after: "2027-01-01T00:00:00Z" }, now), false);
  assert.equal(isStale({ status: "stable", risk_status: "Closed", stale_after: "2027-01-01T00:00:00Z" }, now), false);
});
test("an alone comment counts only after the latest change", () => {
  const said = [{ user: { login: "Me" }, body: "Approved", created_at: "2027-01-01T10:00:00Z" }];
  const when = (changedAt) => approvers({ reviews: [], comments: said, author: "me", head: "new", alone: true, changedAt: Date.parse(changedAt) });
  assert.ok(when("2027-01-01T09:59:00Z").has("me"));
  assert.equal(when("2027-01-01T10:01:00Z").size, 0);
});
test("finds the tickets a pull request names", () => {
  assert.deepEqual(ticketsIn("Closes #4\nPart of #9, and see #7. closes #4"), [4, 9]);
  assert.deepEqual(ticketsIn(null), []);
});
const ticket = (level, number = 4) => ({ number, body: `### Risk level\r\n\r\n${level}` });
test("code, tests, build files and placeholder art need no person", () => {
  const paths = ["src/main/java/A.java", "src/gametest/java/T.java", "build.gradle", "gradle/wrapper/gradle-wrapper.jar", "gradlew", "art/sketches/a.svg", "art/placeholder/b.svg"];
  assert.deepEqual(reasonsForPerson(paths, [ticket("medium")]), []);
});
test("documents, checks, final art and anything unlisted need a person", () => {
  for (const path of ["docs/records/risks/R-0009-x.md", "docs/a.txt", "README.md", "AGENTS.md", ".github/workflows/tests.yml", "art/slime.svg", "src/main/resources/assets/x.png", "LICENSE", ".claude/settings.json"])
    assert.equal(reasonsForPerson(["src/A.java", path], [ticket("low")]).length, 1, path);
});
test("high risk, or a risk nobody can see, needs a person", () => {
  assert.match(reasonsForPerson(["src/A.java"], [ticket("low"), ticket("high", 5)]).join(), /#5 is high risk/);
  assert.match(reasonsForPerson(["src/A.java"], []).join(), /no ticket/);
  assert.match(reasonsForPerson(["src/A.java"], [{ number: 6, body: "no form" }]).join(), /#6 has no risk level/);
  assert.deepEqual(reasonsForPerson(["src/A.java"], [ticket("low"), { number: 9, body: "### Suggested level\n\nmedium" }]), []);
});
test("reads which criteria are claimed, and which have no test", () => {
  const body = "- **AC-1**, runs: test\r\n- AC-2, AC-3: both\n* AC-14: no test, because a person judges art\n- AC-5: no test\nAC-17 isn't claimed.\n- See AC-9";
  assert.deepEqual(claimsIn(body), { tested: [1, 2, 3, 5], untested: [14] });
});
const report = testsIn('<testsuite><testcase name="t:a_ac1pushes" time="0"/><testcase name="t:a_ac16runs" time="0"/><testcase name="t:a_ac2_x" time="0"><failure message="no"/></testcase></testsuite>');
const evidence = (body, reports = { plain: report }, criteria = [1, 2, 3, 14, 16]) => evidenceProblems({ body: `Closes #4\n${body}`, reports, criteria }).join();
test("a claim needs a test that names it, ran and passed", () => {
  assert.equal(evidence("- AC-1: test\n- AC-14: no test, because a person judges it"), "");
  assert.match(evidence("- AC-2: test"), /ac2_x failed/);
  assert.match(evidence("- AC-3: test"), /no test names it/);
  assert.match(evidence("- AC-1: test", { plain: report, lithium: [] }), /no test names it \(lithium\)/);
  assert.match(evidence("- AC-1: test", {}), /no test reports/);
  assert.match(evidence("- AC-99: no test, because reasons"), /isn't in the requirement/);
});
test("evidence needs a ticket, but not a claim", () => {
  assert.equal(evidence(""), "");
  assert.match(evidenceProblems({ body: "No ticket", reports: {}, criteria: null }).join(), /No ticket is named/);
});
