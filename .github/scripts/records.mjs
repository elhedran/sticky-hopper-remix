// Prints requirements, risks and decisions, grouped by status.
import { frontmatter, isIndex, isSample, markdownFiles, read } from "./lib.mjs";

const KINDS = { Requirement: "requirement_status", Risk: "risk_status", Decision: "decision_status" };
const groups = new Map();
for (const path of markdownFiles()) {
  if (isIndex(path) || isSample(path)) continue;
  const f = frontmatter(read(path));
  if (!f || !KINDS[f.type]) continue;
  const key = `${f.type}: ${f[KINDS[f.type]]}`;
  groups.set(key, [...(groups.get(key) ?? []), `- ${f.id} ${f.title}: ${f.description} (${path})`]);
}
if (!groups.size) console.log("No records yet.");
for (const [key, lines] of [...groups].sort()) console.log(`${key}\n${lines.join("\n")}\n`);
