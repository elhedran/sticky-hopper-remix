// Enforces docs/framework/document-rules.md and the setup rule in docs/procedures/setup.md.
import { existsSync } from "node:fs";
import { dirname, join } from "node:path";
import { pathToFileURL } from "node:url";
import { DAY_ONE, frontmatter, isIndex, isSample, markdownFiles, read, team } from "./lib.mjs";

const REQUIRED = ["type", "title", "description", "owner", "status", "stale_after", "kind"];
const HEADER = ["What it is", "Why it exists", "Create it when", "Update it when", "Easy to get wrong", "Goes with"];
const TIERS = ["Framework", "Policy", "Standard", "Procedure"];
const RECORDS = { Requirement: "REQ", Risk: "R", Decision: "D" };

const slug = (heading) =>
  heading.toLowerCase().replace(/[^\p{L}\p{N}\s_-]/gu, "").trim().replace(/\s/g, "-");

export function brokenLinks(path, text, exists = existsSync, readFile = read) {
  const prose = text.replace(/```[\s\S]*?```/g, "").replace(/`[^`\n]*`/g, "");
  return [...prose.matchAll(/\]\(([^)\s]+)\)/g)]
    .map(([, target]) => target)
    .filter((target) => !/^[a-z]+:/i.test(target))
    .filter((target) => {
      const [file, anchor] = target.split("#");
      const full = file ? join(dirname(path), decodeURIComponent(file)) : path;
      if (!exists(full)) return true;
      if (!anchor) return false;
      const headings = [...readFile(full).matchAll(/^#{1,6} (.+)$/gm)].map(([, h]) => slug(h));
      return !headings.includes(anchor);
    });
}

export function checkDocument(path, text, members = []) {
  const problems = [];
  const fields = frontmatter(text);
  if (!fields) return ["has no frontmatter"];
  for (const name of REQUIRED) if (!fields[name]) problems.push(`has no "${name}"`);
  if (!["draft", "stable", "deprecated"].includes(fields.status))
    problems.push(`has an unknown status: ${fields.status}`);
  if (TIERS.includes(fields.type))
    for (const line of HEADER)
      if (!text.includes(`**${line}:**`)) problems.push(`has no "${line}" line`);
  if (isSample(path)) return problems;

  const prefix = RECORDS[fields.type];
  if (prefix) {
    const id = path.split("/").pop().match(/^([A-Z]+)-(\d{4,})-.+\.md$/);
    if (!id || id[1] !== prefix) problems.push(`should be named like ${prefix}-0042-short-name.md`);
    else if (fields.id !== `${id[1]}-${id[2]}`) problems.push(`has id ${fields.id}, which doesn't match its name`);
  }
  if (fields.status !== "stable") return problems;

  if (/\bTODO\b/.test(text.replace(/`[^`\n]*`/g, ""))) problems.push("is stable but still has a TODO");
  if (Number.isNaN(Date.parse(fields.stale_after))) problems.push("is stable but has no valid review date");
  // Risks and decisions name their approver in their own fields.
  if (["Risk", "Decision"].includes(fields.type)) return problems;
  if (!fields.verified.length) problems.push("is stable but nobody has verified it");
  for (const entry of fields.verified) {
    if (!members.some((m) => m.id === entry.by && m.human))
      problems.push(`is verified by ${entry.by}, who isn't a human in the role table`);
    if (!entry.at || Number.isNaN(Date.parse(entry.at))) problems.push("has a verified line with no valid date");
    if (!entry.pr) problems.push("has a verified line with no pull request number");
  }
  return problems;
}

// Until setup is done, no requirement can be approved.
export function setupProblems(statuses, requirements) {
  const waiting = DAY_ONE.filter((path) => statuses[path] !== "stable");
  if (!waiting.length) return [];
  return requirements.map((path) => `${path} is approved, but setup isn't finished: ${waiting.join(", ")}`);
}

export function run() {
  const problems = [];
  const statuses = {};
  const approved = [];
  const members = team(read("docs/framework/roles.md"));
  for (const path of [...markdownFiles(), "README.md", "AGENTS.md"]) {
    const text = read(path);
    for (const link of brokenLinks(path, text)) problems.push(`${path} has a broken link: ${link}`);
    if (isIndex(path) || path === "AGENTS.md" || path === "README.md") continue;
    for (const problem of checkDocument(path, text, members)) problems.push(`${path} ${problem}`);
    const fields = frontmatter(text) ?? {};
    statuses[path] = fields.status;
    if (fields.type === "Requirement" && fields.status === "stable" && !isSample(path)) approved.push(path);
  }
  return [...problems, ...setupProblems(statuses, approved)];
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) {
  const problems = run();
  for (const problem of problems) console.error(`- ${problem}`);
  console.log(problems.length ? `${problems.length} to fix. See docs/framework/document-rules.md.` : "Documents are fine.");
  process.exitCode = problems.length ? 1 : 0;
}
