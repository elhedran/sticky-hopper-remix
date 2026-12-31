package io.github.elhedran.stickyhopperremix.art;

import java.nio.file.Path;
import java.util.Collection;

/** The build can't draw this file as its author sees it. */
public final class BadDrawing extends Exception {
	BadDrawing(Path file, Collection<String> problems) {
		super(file + " uses something the build can't draw:\n  - " + String.join("\n  - ", problems));
	}
}
