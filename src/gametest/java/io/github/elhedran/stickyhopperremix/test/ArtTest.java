package io.github.elhedran.stickyhopperremix.test;

import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.gametest.framework.GameTestHelper;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;
import io.github.elhedran.stickyhopperremix.art.BadDrawing;
import io.github.elhedran.stickyhopperremix.art.RenderArt;

/** The slime art the build makes, as the mod holds it. {@link SlimeArtTest} looks at it in the real client. */
public class ArtTest {
	private static final List<String> TEXTURES = List.of("block/sticky_hopper_side", "block/sticky_hopper_top", "item/sticky_hopper");
	private static final int BOWL_HEIGHT = 6;
	/** Drawing the same shapes with smoother edges changes less of the slime than this. New bubbles and highlights change more. */
	private static final double NEW_DETAIL = 0.09;

	@GameTest
	public void ac12TheSlimeHasItsOwnShape(GameTestHelper helper) {
		BufferedImage side = texture(16, "block/sticky_hopper_side");
		int longest = 0;
		int shortest = 16;
		for (int x = 0; x < 16; x++) {
			int length = 0;
			while (length < 16 && isSolid(side, x, length)) {
				length++;
			}
			longest = Math.max(longest, length);
			shortest = Math.min(shortest, length);
		}
		helper.assertTrue(longest > BOWL_HEIGHT, "no drip hangs below the bowl");
		helper.assertTrue(shortest > 0 && shortest <= BOWL_HEIGHT / 2, "the slime isn't drips running down from the rim");

		BufferedImage top = texture(16, "block/sticky_hopper_top");
		helper.assertTrue(isSolid(top, 0, 0) && !isSolid(top, 8, 8), "the slime isn't on the rim, around an opening");

		BufferedImage item = texture(16, "item/sticky_hopper");
		BufferedImage hopper = read(FabricLoader.getInstance().getModContainer("minecraft").orElseThrow().findPath("assets/minecraft/textures/item/hopper.png").orElseThrow());
		int outside = 0;
		for (int pixel = 0; pixel < 256; pixel++) {
			outside += isSolid(item, pixel % 16, pixel / 16) && !isSolid(hopper, pixel % 16, pixel / 16) ? 1 : 0;
		}
		helper.assertTrue(outside >= 10, "only " + outside + " pixels of slime change the item's outline");
		helper.succeed();
	}

	@GameTest
	public void ac13TheModelsUseTheGamesOwnHopper(GameTestHelper helper) {
		String block = text("blockstates/sticky_hopper.json");
		helper.assertTrue(block.contains("\"minecraft:block/hopper\"") && block.contains("\"minecraft:block/hopper_side\""), "the block doesn't use the game's hopper models");
		helper.assertTrue(text("models/item/sticky_hopper.json").contains("\"parent\": \"minecraft:item/hopper\""), "the item doesn't use the game's hopper item");
		helper.succeed();
	}

	@GameTest
	public void ac18EachLargerSizeShowsMoreDetail(GameTestHelper helper) {
		for (String name : TEXTURES) {
			for (int size : new int[] {16, 32, 64, 128}) {
				BufferedImage image = texture(size, name);
				helper.assertTrue(image.getWidth() == size && image.getHeight() == size, name + " isn't " + size + " pixels in every direction");
				if (size > 16) {
					BufferedImage smaller = texture(size / 2, name);
					for (Object method : new Object[] {RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR, RenderingHints.VALUE_INTERPOLATION_BICUBIC}) {
						double share = difference(image, enlarge(smaller, method));
						helper.assertTrue(share > NEW_DETAIL, name + " at " + size + " pixels is only a larger copy: " + share);
					}
				}
			}
		}
		helper.succeed();
	}

	@GameTest
	public void ac19TheModItselfHoldsOnlyThe16PixelArt(GameTestHelper helper) {
		for (String name : TEXTURES) {
			helper.assertValueEqual(texture(16, name).getWidth(), 16, "width of " + name);
		}
		for (int size : new int[] {32, 64, 128}) {
			Path pack = file("resourcepacks/slime_" + size);
			helper.assertTrue(Files.exists(pack.resolve("pack.mcmeta")), "the " + size + " pixel art isn't a resource pack");
		}
		helper.succeed();
	}

	/**
	 * Inkscape 1.2 saved two of these: its own kind of file, in millimetres, and its Plain SVG, in pixels. The third is that Plain SVG
	 * with what other editors add or change: data- attributes, and new names for gradients.
	 */
	@GameTest
	public void ac18TheBuildDrawsWhatEditorsSave(GameTestHelper helper) throws Exception {
		for (String name : List.of("inkscape", "plain", "other-editor")) {
			Path drawing = testFile("drawings/" + name + ".svg");
			BufferedImage small = RenderArt.render(drawing, 16);
			expectColour(helper, small, 8, 2, 0x0000FF, name + ": a rotated shape in a moved group");
			expectColour(helper, small, 1, 4, 0x00E800, name + ": the top of a gradient that uses another");
			expectColour(helper, small, 1, 7, 0x005800, name + ": the bottom of a gradient that uses another");
			expectColour(helper, small, 1, 10, 0xFFFF80, name + ": a line");
			helper.assertTrue(!isSolid(small, 1, 13), name + ": a hidden layer is drawn");
			for (int layer : new int[] {32, 64, 128}) {
				for (int size : new int[] {16, 32, 64, 128}) {
					int middle = layer == 32 ? 4 : layer == 64 ? 8 : 12;
					boolean drawn = isSolid(RenderArt.render(drawing, size), middle * size / 16, 14 * size / 16);
					helper.assertTrue(drawn == size >= layer, name + ": the layer from " + layer + " pixels is wrong at " + size);
				}
			}
		}
		helper.succeed();
	}

	@GameTest
	public void ac18TheBuildRefusesWhatItCantDraw(GameTestHelper helper) throws Exception {
		String dot = "style=\"fill:#ff00ff\"";
		expectRefused(helper, dot, "style=\"fill:#ff00ff;filter:url(#unused-blur)\"", "filter: url(#unused-blur) on \"dot\"");
		expectRefused(helper, dot, "mask=\"url(#m)\"", "mask: url(#m) on \"dot\"");
		expectRefused(helper, dot, "style=\"marker-end:url(#m)\"", "marker-end");
		expectRefused(helper, dot, "style=\"mix-blend-mode:multiply\"", "mix-blend-mode: multiply");
		expectRefused(helper, dot, "style=\"fill:url(#unused-blur)\"", "fill: url(#unused-blur)");
		expectRefused(helper, dot, "style=\"something-new:1\"", "something-new");
		expectRefused(helper, "xlink:href=\"#top\"", "xlink:href=\"other.svg#top\"", "a link to other.svg#top");
		expectRefused(helper, "</svg>", "<text id=\"words\">Slime</text></svg>", "<text> on \"words\"");
		expectRefused(helper, "</svg>", "<image/></svg>", "<image>");
		expectRefused(helper, "</svg>", "<style>rect {fill: red}</style></svg>", "<style>");
		expectRefused(helper, "</svg>", "<g id=\"from-48\"/></svg>", "a group for 48 pixels");
		expectRefused(helper, "from 64 pixels", "from 32 pixels", "a group whose id says 64 pixels and whose name says 32");
		expectRefused(helper, "id=\"from-64\"\n     inkscape:groupmode=\"layer\"\n     inkscape:label=\"from 64 pixels\"", "id=\"bubbles\"", "no group has the id \"from-64\"");
		expectRefused(helper, "width=\"16mm\"", "width=\"20mm\"", "a page that isn't square");
		helper.succeed();
	}

	/** Changes one thing in a good drawing, and expects the build to say what is wrong and where. */
	private static void expectRefused(GameTestHelper helper, String good, String bad, String problem) throws Exception {
		String drawing = Files.readString(testFile("drawings/inkscape.svg"));
		helper.assertTrue(drawing.contains(good), "the drawing has no " + good);
		Path changed = Files.createTempFile("changed", ".svg");
		String message = "nothing";
		try {
			Files.writeString(changed, drawing.replaceFirst(Pattern.quote(good), Matcher.quoteReplacement(bad)));
			RenderArt.render(changed, 128);
		} catch (BadDrawing e) {
			message = e.getMessage();
		} finally {
			Files.delete(changed);
		}
		helper.assertTrue(message.contains(changed.toString()) && message.contains(problem), "for " + bad + ", the build says: " + message);
	}

	private static void expectColour(GameTestHelper helper, BufferedImage image, int x, int y, int colour, String what) {
		int found = image.getRGB(x, y);
		boolean close = isSolid(image, x, y);
		for (int shift : new int[] {0, 8, 16}) {
			close &= Math.abs((found >> shift & 255) - (colour >> shift & 255)) <= 12;
		}
		helper.assertTrue(close, what + " is " + Integer.toHexString(found));
	}

	private static BufferedImage enlarge(BufferedImage image, Object method) {
		int size = image.getWidth() * 2;
		BufferedImage larger = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		var graphics = larger.createGraphics();
		graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, method);
		graphics.drawImage(image, 0, 0, size, size, null);
		graphics.dispose();
		return larger;
	}

	/** The share of the slime whose colour is clearly different. Its edges don't count, as they always move a little. */
	private static double difference(BufferedImage first, BufferedImage second) {
		int slime = 0;
		int different = 0;
		for (int y = 0; y < first.getHeight(); y++) {
			for (int x = 0; x < first.getWidth(); x++) {
				if (isSolid(first, x, y) && isSolid(second, x, y)) {
					slime++;
					int a = first.getRGB(x, y);
					int b = second.getRGB(x, y);
					different += Math.abs((a >> 16 & 255) - (b >> 16 & 255)) > 12 ? 1 : 0;
				}
			}
		}
		return (double) different / slime;
	}

	private static boolean isSolid(BufferedImage image, int x, int y) {
		return image.getRGB(x, y) >>> 24 == 255;
	}

	private static BufferedImage texture(int size, String name) {
		return read(file((size == 16 ? "" : "resourcepacks/slime_" + size + "/") + "assets/sticky_hopper_remix/textures/" + name + ".png"));
	}

	private static Path file(String path) {
		return FabricLoader.getInstance().getModContainer(StickyHopperRemix.MOD_ID).orElseThrow().findPath(path)
			.orElseThrow(() -> new AssertionError("the mod has no " + path));
	}

	private static Path testFile(String path) {
		return FabricLoader.getInstance().getModContainer("sticky_hopper_remix_test").orElseThrow().findPath(path).orElseThrow();
	}

	private static BufferedImage read(Path file) {
		try (var stream = Files.newInputStream(file)) {
			return ImageIO.read(stream);
		} catch (IOException e) {
			throw new AssertionError(file + " can't be read", e);
		}
	}

	private static String text(String path) {
		try {
			return Files.readString(file("assets/sticky_hopper_remix/" + path));
		} catch (IOException e) {
			throw new AssertionError(path + " can't be read", e);
		}
	}
}
