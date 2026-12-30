// Enforces the Evidence check in "Who checks what" in docs/procedures/workflow.md: a pull request
// names its ticket, and every acceptance criterion it claims has a test that ran and passed.
//
// To claim criteria, list them in the pull request. Say so if no test can prove one:
//   - AC-1, AC-2: how it is proven
//   - AC-14: no test, because a person has to judge the art
//
// A test proves a criterion when its name has it, such as ac16RunsOnFabric.
import { execFileSync } from "node:child_process";
import { existsSync, readdirSync } from "node:fs";
import { join } from "node:path";
import { pathToFileURL } from "node:url";
import { read, ticketsIn } from "./lib.mjs";

const numbers = (text) => [...text.matchAll(/\bAC-(\d+)\b/g)].map(([, n]) => Number(n));

export function claimsIn(body) {
  const tested = new Set();
  const untested = new Set();
  for (const [, item] of (body ?? "").replaceAll("\r\n", "\n").matchAll(/^\s*[-*] +(\**AC-\d+.*)$/gm)) {
    const [, names, rest] = item.replaceAll("*", "").match(/^((?:AC-\d+(?:, *| and |, and )?)+)(.*)$/);
    const noTest = /^\s*[:,]?\s*no test,? because \w/i.test(rest);
    for (const n of numbers(names)) (noTest ? untested : tested).add(n);
  }
  return { tested: [...tested], untested: [...untested] };
}

// Reads the simple report the game tests write, not JUnit XML in general.
export function testsIn(xml) {
  return [...xml.matchAll(/<testcase\b([^>]*?)(\/>|>([\s\S]*?)<\/testcase>)/g)].map(([, attributes, , inside]) => ({
    name: attributes.match(/\bname="([^"]*)"/)?.[1] ?? "",
    passed: !/<(failure|error|skipped)\b/.test(inside ?? ""),
  }));
}

const proves = (test, n) => new RegExp(`(^|[_:])ac${n}(?!\\d)`).test(test.name);

// reports: the tests of each run, by the run's name. criteria: the numbers in the requirement, if any.
export function problemsWith({ body, reports, criteria }) {
  const problems = [];
  if (!ticketsIn(body).length) problems.push('No ticket is named. Add a line such as "Closes #42" or "Part of #42".');
  const { tested, untested } = claimsIn(body);
  if (criteria)
    for (const n of [...tested, ...untested])
      if (!criteria.includes(n)) problems.push(`AC-${n} is claimed, but it isn't in the requirement.`);
  if (tested.length && !Object.keys(reports).length) problems.push("There are no test reports to prove the claims.");
  for (const [run, tests] of Object.entries(reports))
    for (const n of tested) {
      const mine = tests.filter((t) => proves(t, n));
      if (!mine.length) problems.push(`AC-${n} is claimed, but no test names it (${run}).`);
      for (const t of mine) if (!t.passed) problems.push(`AC-${n} is claimed, but ${t.name} failed (${run}).`);
    }
  return problems;
}

function main() {
  const { REPO, PR, REPORTS } = process.env;
  const api = (path) => JSON.parse(execFileSync("gh", ["api", `repos/${REPO}/${path}`], { encoding: "utf8" }));
  const { title, body } = api(`pulls/${PR}`);

  const titles = [title, ...ticketsIn(body).map((n) => api(`issues/${n}`).title)].join("\n");
  const ids = [...new Set(titles.match(/\bREQ-\d{4,}\b/g) ?? [])];
  const files = readdirSync("docs/requirements").filter((f) => ids.some((id) => f.startsWith(`${id}-`)));
  const criteria = files.length ? files.flatMap((f) => numbers(read(join("docs/requirements", f)))) : null;

  // One folder for each run that should have happened. A missing one is a failure, not a gap.
  const reports = Object.fromEntries((process.env.RUNS ?? "").split(",").filter(Boolean).map((run) => {
    const path = join(REPORTS, run, "gametest-report.xml");
    return [run, existsSync(path) ? testsIn(read(path)) : []];
  }));
  const problems = problemsWith({ body, reports, criteria });
  const { tested, untested } = claimsIn(body);
  for (const problem of problems) console.error(`- ${problem}`);
  const list = (ns) => ns.map((n) => `AC-${n}`).join(", ") || "none";
  console.log(`Claimed with a test: ${list(tested)}. For a person to check at the release: ${list(untested)}.`);
  console.log(problems.length ? 'Evidence is missing. See "Who checks what" in docs/procedures/workflow.md.' : "The evidence is there.");
  process.exitCode = problems.length ? 1 : 0;
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) main();
