// Lists what has passed its review date, so a scheduled job can open an issue.
import { pathToFileURL } from "node:url";
import { frontmatter, isIndex, isSample, markdownFiles, read } from "./lib.mjs";

export function isStale(fields, now) {
  if (fields?.status !== "stable" || fields.risk_status === "Closed") return false;
  return Date.parse(fields.stale_after) < now;
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) {
  for (const path of markdownFiles()) {
    if (isIndex(path) || isSample(path)) continue;
    const fields = frontmatter(read(path));
    if (isStale(fields, Date.now())) console.log(`- [ ] \`${path}\`, owner ${fields.owner}, due ${fields.stale_after}`);
  }
}
