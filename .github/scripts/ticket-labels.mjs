// Enforces "Each ticket has exactly one appetite label" in docs/procedures/tickets.md.
// Prints the label to add when a new ticket has none. Labels win over the form after that.
import { pathToFileURL } from "node:url";

export function labelToAdd(body, labels) {
  if (labels.some((l) => l.startsWith("appetite: "))) return null;
  const answer = (body ?? "").replaceAll("\r\n", "\n").match(/### Appetite\n+(sketch|solid|polished)\s*(\n|$)/);
  return answer ? `appetite: ${answer[1]}` : null;
}

if (import.meta.url === pathToFileURL(process.argv[1]).href) {
  const labels = JSON.parse(process.env.LABELS ?? "[]");
  const add = labelToAdd(process.env.BODY, labels);
  if (add) console.log(add);
  if (labels.filter((l) => l.startsWith("appetite: ")).length > 1) {
    console.error("This ticket has more than one appetite label. Keep one.");
    process.exitCode = 1;
  }
}
