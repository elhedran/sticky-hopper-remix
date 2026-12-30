// Prints the commands that create the labels these documents use.
const LABELS = [
  ["appetite: sketch", "FBCA04", "A feel for a future feature"],
  ["appetite: solid", "0E8A16", "Something users can rely on"],
  ["appetite: polished", "5319E7", "A keystone feature, done really well"],
  ["question", "D876E3", "Waiting for a person to answer"],
  ["risk", "D93F0B", "Open for as long as the risk is"],
  ["incident", "B60205", "Something is broken, leaked or exposed"],
  ["went-wrong", "E99695", "A mistake, with its cause written in the issue"],
  ["setup", "1D76DB", "Must be settled before other work starts"],
  ["team", "C5DEF5", "Someone joins, leaves or changes role"],
  ["review-date", "BFD4F2", "A document has passed its review date"],
];
for (const [name, colour, about] of LABELS)
  console.log(`gh label create "${name}" --color ${colour} --description "${about}" --force`);
