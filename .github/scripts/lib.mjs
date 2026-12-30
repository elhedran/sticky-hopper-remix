// Shared helpers. No dependencies.
import { readFileSync, readdirSync, statSync } from "node:fs";
import { join } from "node:path";

export const DAY_ONE = [
  "docs/policy/principles.md",
  "docs/framework/roles.md",
  "docs/framework/risk-levels.md",
  "docs/framework/organization.md",
  "docs/framework/repositories.md",
  "docs/framework/document-rules.md",
  "docs/procedures/workflow.md",
  "docs/procedures/tickets.md",
  "docs/procedures/contributing.md",
  "docs/procedures/risk-treatment.md",
];

export function markdownFiles(dir = "docs") {
  return readdirSync(dir).flatMap((name) => {
    const path = join(dir, name).replaceAll("\\", "/");
    if (statSync(path).isDirectory()) return markdownFiles(path);
    return path.endsWith(".md") ? [path] : [];
  });
}

export const isIndex = (path) => path.endsWith("/index.md");
export const isSample = (path) => /\/(TEMPLATE|EXAMPLE)\.md$/.test(path);

const clean = (value) => {
  const text = value.trim();
  const quoted = text.match(/^"([^"]*)"/);
  return quoted ? quoted[1] : text.replace(/\s+#.*$/, "").trim();
};

// Reads the simple frontmatter these documents use, not YAML in general.
export function frontmatter(text) {
  const block = text.replaceAll("\r\n", "\n").match(/^---\n([\s\S]*?)\n---\n/);
  if (!block) return null;
  const fields = {};
  for (const line of block[1].split("\n")) {
    const field = line.match(/^([a-z_0-9]+):(.*)$/);
    if (field) fields[field[1]] = clean(field[2]);
  }
  // Comments can hold an example approval, so drop them first.
  const uncommented = block[1].replace(/\s#.*$/gm, "");
  fields.verified = [...uncommented.matchAll(/\{([^}]*)\}/g)]
    .map(([, body]) => ({
      by: body.match(/by:\s*"?([^",}]+)"?/)?.[1].trim(),
      at: body.match(/at:\s*"?([^",}\s]+)"?/)?.[1],
      pr: Number(body.match(/pr:\s*(\d+)/)?.[1]) || undefined,
    }))
    .filter((entry) => entry.by);
  return fields;
}

export const read = (path) => readFileSync(path, "utf8");

// Rows of the team table: id, whether human, GitHub account and deputy.
export function team(rolesText) {
  const section = rolesText.split("## Who is on the team")[1]?.split("\n## ")[0] ?? "";
  return section
    .split("\n")
    .filter((line) => line.startsWith("|"))
    .slice(2)
    .map((line) => line.split("|").slice(1, -1).map((cell) => cell.replaceAll("`", "").trim()))
    .filter((cells) => cells.length >= 6 && cells[3] && !cells[3].includes("TODO"))
    .map(([role, who, kind, id, account, deputy]) => ({
      role, who, id, deputy,
      human: kind.toLowerCase() === "human",
      account: account.match(/@([A-Za-z0-9-]+)/)?.[1]?.toLowerCase(),
    }));
}

// Tickets a pull request names, such as "Closes #42" or "Part of #42".
export const ticketsIn = (body) =>
  [...new Set([...(body ?? "").matchAll(/\b(?:close[sd]?|fix(?:e[sd])?|resolve[sd]?|part of):? +#(\d+)/gi)].map(([, n]) => Number(n)))];
