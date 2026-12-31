package io.github.elhedran.stickyhopperremix.art;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import com.github.weisj.jsvg.SVGDocument;
import com.github.weisj.jsvg.parser.LoaderContext;
import com.github.weisj.jsvg.parser.SVGLoader;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/**
 * Reads an SVG file, as Inkscape or a person writes it, for one texture size.
 * It refuses anything that might not be drawn as Inkscape shows it, so nothing goes missing quietly.
 */
final class Drawing {
	private static final String SVG = "http://www.w3.org/2000/svg";
	private static final String INKSCAPE = "http://www.inkscape.org/namespaces/inkscape";
	private static final String XLINK = "http://www.w3.org/1999/xlink";
	/**
	 * A group with an id like "from-32" is left out of smaller textures. Every editor keeps ids. A layer added in Inkscape gets an id
	 * of Inkscape's own, so its name counts too, as "from 32 pixels".
	 */
	private static final Pattern FROM_SIZE = Pattern.compile("from[ _-]*(\\d{1,6}).*", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
	private static final Pattern LINK = Pattern.compile("url\\(\\s*[\"']?#(.*?)[\"']?\\s*\\).*");

	private static final Set<String> GRADIENTS = Set.of("linearGradient", "radialGradient");
	private static final Set<String> SHAPES = Set.of("path", "rect", "circle", "ellipse", "line", "polyline", "polygon", "g", "use");
	private static final Set<String> OTHER_DRAWN = Set.of("svg", "defs", "stop", "clipPath");
	private static final Set<String> NOTES = Set.of("title", "desc", "metadata");

	/** Properties that change the picture in ways the build doesn't draw, with the values that change nothing. */
	private static final Map<String, Set<String>> REFUSED = Map.ofEntries(
		Map.entry("filter", Set.of("none")),
		Map.entry("mask", Set.of("none")),
		Map.entry("marker", Set.of("none")),
		Map.entry("marker-start", Set.of("none")),
		Map.entry("marker-mid", Set.of("none")),
		Map.entry("marker-end", Set.of("none")),
		Map.entry("mix-blend-mode", Set.of("normal")),
		Map.entry("isolation", Set.of("auto")),
		Map.entry("vector-effect", Set.of("none")),
		Map.entry("color-interpolation", Set.of("sRGB", "auto")),
		Map.entry("stroke-linejoin", Set.of("miter", "round", "bevel")),
		Map.entry("clip", Set.of("auto"))
	);
	private static final Pattern DRAWN_PROPERTY = Pattern.compile(
		"fill|fill-opacity|fill-rule|stroke|stroke-(width|opacity|linecap|miterlimit|dasharray|dashoffset)|opacity|stop-color|stop-opacity"
			+ "|clip-path|clip-rule|display|visibility|overflow|paint-order|color");
	/** Inkscape writes these on any shape. They are about text, or how fast to draw, so they change nothing here. */
	private static final Pattern HARMLESS_PROPERTY = Pattern.compile(
		"-?inkscape-.*|font|font-.*|text-.*|line-height|letter-spacing|word-spacing|writing-mode|direction|unicode-bidi|dominant-baseline|baseline-shift"
			+ "|white-space|shape-.*|.*-rendering|color-interpolation-filters|solid-.*|enable-background|block-progression");

	private final Path file;
	private final int size;
	private final Map<String, String> kinds = new HashMap<>();
	private final Set<Integer> sizesWithDetail = new TreeSet<>();
	private final Set<String> problems = new TreeSet<>();

	private Drawing(Path file, int size) {
		this.file = file;
		this.size = size;
	}

	static SVGDocument read(Path file, int size) throws Exception {
		return new Drawing(file, size).read();
	}

	private SVGDocument read() throws Exception {
		var factory = DocumentBuilderFactory.newInstance();
		factory.setNamespaceAware(true);
		factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
		Document xml = factory.newDocumentBuilder().parse(file.toFile());
		Element root = xml.getDocumentElement();
		if (!isSvg(root) || !root.getLocalName().equals("svg")) {
			throw new BadDrawing(file, Set.of("it isn't an SVG file"));
		}
		tidy(root, false);
		leaveOutFinerDetail(root);
		noteKinds(root);
		check(root);
		for (int detail : RenderArt.SIZES) {
			if (detail > RenderArt.SIZES.getFirst() && !sizesWithDetail.contains(detail)) {
				problems.add("no group has the id \"from-" + detail + "\", so that size would show nothing more");
			}
		}
		if (!problems.isEmpty()) {
			throw new BadDrawing(file, problems);
		}

		var bytes = new ByteArrayOutputStream();
		TransformerFactory.newInstance().newTransformer().transform(new DOMSource(xml), new StreamResult(bytes));
		SVGDocument svg = new SVGLoader().load(new ByteArrayInputStream(bytes.toByteArray()), file.toUri(), LoaderContext.createDefault());
		if (svg == null) {
			throw new BadDrawing(file, Set.of("it can't be drawn"));
		}
		return svg;
	}

	/** Takes out what isn't drawn: notes, Inkscape's own data, hidden layers and definitions of things that can't be drawn. */
	private void tidy(Element parent, boolean definitions) {
		for (Element child : children(parent)) {
			if (!isSvg(child) || NOTES.contains(child.getLocalName()) || isHidden(child)) {
				parent.removeChild(child);
				continue;
			}
			String kind = child.getLocalName();
			if (kind.equals("style") ? child.getTextContent().isBlank() : definitions && !isDrawn(kind)) {
				parent.removeChild(child);
				continue;
			}
			if (!isDrawn(kind)) {
				problems.add("<" + kind + ">" + where(child));
				continue;
			}
			tidy(child, kind.equals("defs"));
		}
	}

	private void leaveOutFinerDetail(Element parent) {
		for (Element child : children(parent)) {
			int byId = fromSize(child.getAttribute("id"));
			int byLabel = fromSize(child.getAttributeNS(INKSCAPE, "label"));
			if (child.getLocalName().equals("g") && (byId > 0 || byLabel > 0)) {
				int smallest = byId > 0 ? byId : byLabel;
				sizesWithDetail.add(smallest);
				if (byId > 0 && byLabel > 0 && byId != byLabel) {
					problems.add("a group whose id says " + byId + " pixels and whose name says " + byLabel + where(child));
				} else if (!RenderArt.SIZES.contains(smallest)) {
					problems.add("a group for " + smallest + " pixels, when the sizes are " + RenderArt.SIZES + where(child));
				} else if (smallest > size) {
					parent.removeChild(child);
				}
			}
			leaveOutFinerDetail(child);
		}
	}

	/** The size in a name like "from-32", or 0. */
	private static int fromSize(String name) {
		Matcher from = FROM_SIZE.matcher(name);
		return from.matches() ? Integer.parseInt(from.group(1)) : 0;
	}

	private void noteKinds(Element element) {
		kinds.put(element.getAttribute("id"), element.getLocalName());
		children(element).forEach(this::noteKinds);
	}

	private void check(Element element) {
		if (element.hasAttribute("style")) {
			for (String declaration : element.getAttribute("style").split(";")) {
				String[] parts = declaration.split(":", 2);
				if (parts.length == 2) {
					String property = parts[0].strip();
					checkProperty(element, property, parts[1].strip());
					if (!REFUSED.containsKey(property) && !DRAWN_PROPERTY.matcher(property).matches() && !HARMLESS_PROPERTY.matcher(property).matches()) {
						problems.add(property + where(element));
					}
				}
			}
		}
		for (int i = 0; i < element.getAttributes().getLength(); i++) {
			checkProperty(element, element.getAttributes().item(i).getNodeName(), element.getAttributes().item(i).getNodeValue().strip());
		}
		String link = element.hasAttribute("href") ? element.getAttribute("href") : element.getAttributeNS(XLINK, "href");
		if (!link.isEmpty()) {
			Set<String> wanted = GRADIENTS.contains(element.getLocalName()) ? GRADIENTS : SHAPES;
			if (!link.startsWith("#") || !wanted.contains(kinds.get(link.substring(1)))) {
				problems.add("a link to " + link + where(element));
			}
		}

		children(element).forEach(this::check);
	}

	private void checkProperty(Element element, String property, String value) {
		Set<String> harmless = REFUSED.get(property);
		if (harmless != null && !harmless.contains(value) && !value.equals("inherit")) {
			problems.add(property + ": " + value + where(element));
		}
		boolean paint = property.equals("fill") || property.equals("stroke");
		if (paint || property.equals("clip-path")) {
			Matcher link = LINK.matcher(value);
			String kind = link.matches() ? kinds.get(link.group(1)) : null;
			boolean known = paint ? kind != null && GRADIENTS.contains(kind) : "clipPath".equals(kind);
			if (!known && (paint ? value.contains("url(") || value.startsWith("context-") || value.contains("icc-") : !value.equals("none"))) {
				problems.add(property + ": " + value + where(element));
			}
		}
	}

	private static boolean isSvg(Element element) {
		return SVG.equals(element.getNamespaceURI());
	}

	private static boolean isDrawn(String kind) {
		return SHAPES.contains(kind) || GRADIENTS.contains(kind) || OTHER_DRAWN.contains(kind);
	}

	private static boolean isHidden(Element element) {
		return element.getAttribute("display").equals("none") || element.getAttribute("style").replace(" ", "").matches("(.*;)?display:none(;.*)?");
	}

	/** The name Inkscape shows for a layer or shape, or else its id. */
	private static String name(Element element) {
		String label = element.getAttributeNS(INKSCAPE, "label");
		return label.isEmpty() ? element.getAttribute("id") : label;
	}

	private static String where(Element element) {
		String name = name(element);
		return " on " + (name.isEmpty() ? "a <" + element.getLocalName() + "> with no name" : "\"" + name + "\"");
	}

	private static List<Element> children(Element parent) {
		List<Element> children = new ArrayList<>();
		for (Node node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
			if (node instanceof Element element) {
				children.add(element);
			}
		}
		return children;
	}
}
