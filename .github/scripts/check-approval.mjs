// Enforces "Change a document" in docs/framework/document-rules.md:
// whoever a pull request names as approver must have approved that pull request.
// Also enforces "Who checks what" in docs/procedures/workflow.md: some changes need a person.
import { execFileSync } from "node:child_process";
import { existsSync } from "node:fs";
import { pathToFileURL } from "node:url";
import { frontmatter, isIndex, isSample, read, team, ticketsIn } from "./lib.mjs";

const AGENT = /^\s*🤖/u;
const lower = (text) => text?.toLowerCase();

// Approvals this pull request claims that main doesn't have yet.
export function newClaims(before, after) {
  const old = new Set((before?.verified ?? []).map((v) => `${v.by}|${v.at}|${v.pr}`));
  const claims = (after?.verified ?? []).filter((v) => !old.has(`${v.by}|${v.at}|${v.pr}`));
  const named = (by, pr) => by && !by.includes("TODO") && claims.push({ by, pr });
  if (after?.accepted_by && after.accepted_by !== before?.accepted_by) named(after.accepted_by);
  if (after?.closed_by && after.closed_by !== before?.closed_by) named(after.closed_by);
  if (after?.decision_status === "Accepted" && before?.decision_status !== "Accepted") named(after.decided_by);
  return claims;
}

// What can merge on evidence alone. Anything not listed needs a person.
const EVIDENCE_IS_ENOUGH = [
  /^src\//,
  /^gradle\//,
  /^(build|settings)\.gradle$/,
  /^gradle\.properties$/,
  /^gradlew(\.bat)?$/,
  /^\.git(ignore|attributes)$/,
];
const PLACEHOLDER_ART = /^art\/(sketches|placeholder)\//;
const ART = /\.(svg|png|jpe?g|gif|webp)$/i;

// Why this pull request needs a person, or nothing if evidence is enough.
export function reasonsForPerson(paths, tickets) {
  const reasons = paths.flatMap((path) => {
    if (/\.md$/i.test(path) || path.startsWith("docs/")) return [`${path} is a document`];
    if (path.startsWith(".github/")) return [`${path} is part of the checks`];
    if (PLACEHOLDER_ART.test(path)) return [];
    if (ART.test(path)) return [`${path} is art outside art/sketches and art/placeholder, so it counts as final`];
    return EVIDENCE_IS_ENOUGH.some((ok) => ok.test(path)) ? [] : [`${path} isn't code, tests, build files or placeholder art`];
  });
  if (!tickets.length) reasons.push("no ticket is named, so its risk level isn't known");
  for (const { number, body } of tickets) {
    const level = (body ?? "").replaceAll("\r\n", "\n").match(/### Risk level\n+(low|medium|high)\s*(\n|$)/i)?.[1].toLowerCase();
    if (level === "high") reasons.push(`#${number} is high risk`);
    // A risk's own issue has a suggested level instead. Its file is a document, so a person sees it.
    else if (!level && !/### Suggested level\n/.test((body ?? "").replaceAll("\r\n", "\n"))) reasons.push(`#${number} has no risk level`);
  }
  return reasons;
}

// The newest review from each account is the one that counts.
// A comment has no version, so it only counts if it came after the latest change.
export function approvers({ reviews, comments, author, head, alone, changedAt = 0 }) {
  const latest = new Map();
  for (const r of reviews)
    if (["APPROVED", "CHANGES_REQUESTED", "DISMISSED"].includes(r.state)) latest.set(lower(r.user.login), r);
  const accounts = new Set(
    [...latest].filter(([, r]) => r.state === "APPROVED" && r.commit_id === head && !AGENT.test(r.body ?? "")).map(([a]) => a),
  );
  // GitHub won't let people approve their own pull request, so someone working alone comments.
  if (alone && comments.some((c) => lower(c.user.login) === lower(author) && /^\s*approved\b/i.test(c.body) &&
    !(Date.parse(c.created_at) <= changedAt)))
    accounts.add(lower(author));
  return accounts;
}

export function problemsWith(path, claims, members, accounts, pr) {
  return claims.flatMap((claim) => {
    const member = members.find((m) => m.id === claim.by);
    if (!member?.human) return [`${path} names ${claim.by}, who isn't a human in the role table`];
    if (!member.account) return [`${path} names ${claim.by}, who has no GitHub account in the role table`];
    if (claim.pr && claim.pr !== pr) return [`${path} names pull request ${claim.pr}, but this is ${pr}`];
    if (!accounts.has(member.account)) return [`${path} names ${claim.by}, but @${member.account} hasn't approved the latest version`];
    return [];
  });
}

export const isAlone = (members) => new Set(members.filter((m) => m.human).map((m) => m.id)).size === 1;

function main() {
  const { REPO, PR, AUTHOR, HEAD_SHA, BASE_SHA } = process.env;
  const git = (...args) => execFileSync("git", args, { encoding: "utf8" });
  const api = (path) =>
    JSON.parse(execFileSync("gh", ["api", "--paginate", "--slurp", `repos/${REPO}/${path}`], { encoding: "utf8" })).flat();
  const at = (path) => {
    try { return git("show", `${BASE_SHA}:${path}`); } catch { return ""; }
  };
  const base = git("merge-base", BASE_SHA, "HEAD").trim();
  const all = git("diff", "--name-only", "--no-renames", "-z", base, "HEAD").split("\0").filter(Boolean);
  const changed = git("diff", "--name-only", "-z", base, "HEAD", "--", "docs").split("\0")
    .filter((p) => p.endsWith(".md") && existsSync(p) && !isIndex(p) && !isSample(p));

  // Trust the role table on main. During setup there isn't one yet, so use the proposed one.
  const onMain = team(at("docs/framework/roles.md"));
  const members = onMain.length ? onMain : team(read("docs/framework/roles.md"));
  // A commit's own date can be older than its push, so also use when its first check started.
  const pushed = JSON.parse(execFileSync("gh", ["api", `repos/${REPO}/actions/runs?head_sha=${HEAD_SHA}&per_page=100`], { encoding: "utf8" }))
    .workflow_runs.map((r) => Date.parse(r.created_at));
  const changedAt = Math.max(Date.parse(git("show", "-s", "--format=%cI", HEAD_SHA).trim()), pushed.length ? Math.min(...pushed) : 0);
  const accounts = approvers({
    changedAt,
    reviews: api(`pulls/${PR}/reviews`), comments: api(`issues/${PR}/comments`),
    author: AUTHOR, head: HEAD_SHA, alone: isAlone(members),
  });
  const problems = changed.flatMap((path) =>
    problemsWith(path, newClaims(frontmatter(at(path)), frontmatter(read(path))), members, accounts, Number(PR)));

  const one = (path) => JSON.parse(execFileSync("gh", ["api", `repos/${REPO}/${path}`], { encoding: "utf8" }));
  const reasons = reasonsForPerson(all, ticketsIn(one(`pulls/${PR}`).body).map((n) => one(`issues/${n}`)));
  const people = members.filter((m) => m.human && m.account && (isAlone(members) || m.account !== lower(AUTHOR)));
  const approved = people.some((m) => accounts.has(m.account));
  console.log(reasons.length ? `A person checks this, because:\n${reasons.map((r) => `  ${r}`).join("\n")}` : "Evidence is enough for this.");
  if (reasons.length && !approved) problems.push("Nobody has approved this since the last change");
  for (const problem of problems) console.error(`- ${problem}`);
  console.log(problems.length ? "Approval is missing. See docs/framework/document-rules.md and docs/procedures/workflow.md." : "Approvals match.");
  process.exitCode = problems.length ? 1 : 0;
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) main();
