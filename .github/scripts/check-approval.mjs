// Enforces "Change a document" in docs/framework/document-rules.md:
// whoever a pull request names as approver must have approved that pull request.
import { execFileSync } from "node:child_process";
import { existsSync } from "node:fs";
import { pathToFileURL } from "node:url";
import { frontmatter, isIndex, isSample, read, team } from "./lib.mjs";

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

// The newest review from each account is the one that counts.
export function approvers({ reviews, comments, author, head, alone }) {
  const latest = new Map();
  for (const r of reviews)
    if (["APPROVED", "CHANGES_REQUESTED", "DISMISSED"].includes(r.state)) latest.set(lower(r.user.login), r);
  const accounts = new Set(
    [...latest].filter(([, r]) => r.state === "APPROVED" && r.commit_id === head && !AGENT.test(r.body ?? "")).map(([a]) => a),
  );
  // GitHub won't let people approve their own pull request, so someone working alone comments.
  if (alone && comments.some((c) => lower(c.user.login) === lower(author) && /^\s*approved\b/i.test(c.body)))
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
  const changed = git("diff", "--name-only", "-z", base, "HEAD", "--", "docs").split("\0")
    .filter((p) => p.endsWith(".md") && existsSync(p) && !isIndex(p) && !isSample(p));

  // Trust the role table on main. During setup there isn't one yet, so use the proposed one.
  const onMain = team(at("docs/framework/roles.md"));
  const members = onMain.length ? onMain : team(read("docs/framework/roles.md"));
  const accounts = approvers({
    reviews: api(`pulls/${PR}/reviews`), comments: api(`issues/${PR}/comments`),
    author: AUTHOR, head: HEAD_SHA, alone: isAlone(members),
  });
  const problems = changed.flatMap((path) =>
    problemsWith(path, newClaims(frontmatter(at(path)), frontmatter(read(path))), members, accounts, Number(PR)));
  for (const problem of problems) console.error(`- ${problem}`);
  console.log(problems.length ? "Approval is missing. See docs/framework/document-rules.md." : "Approvals match.");
  process.exitCode = problems.length ? 1 : 0;
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) main();
