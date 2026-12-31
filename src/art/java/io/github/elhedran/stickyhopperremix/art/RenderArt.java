package io.github.elhedran.stickyhopperremix.art;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import javax.imageio.ImageIO;

import com.github.weisj.jsvg.SVGDocument;
import com.github.weisj.jsvg.view.FloatSize;

/** Turns the SVG art into the game's textures: 16 pixels for the mod itself, and a resource pack for each larger size. */
public final class RenderArt {
	static final List<Integer> SIZES = List.of(16, 32, 64, 128);
	/** Each pixel is worked out from this many points across and down. */
	private static final int SAMPLES = 8;
	/** How wide each texture is in the preview. */
	private static final int PREVIEW = 384;

	private RenderArt() {
	}

	/** Takes the folder of drawings, the folder to fill with textures, and the file for a preview of them all. */
	public static void main(String[] args) throws Exception {
		Path source = Path.of(args[0]);
		Path output = Path.of(args[1]);
		List<Path> drawings;
		try (var files = Files.walk(source)) {
			drawings = files.filter(file -> file.toString().endsWith(".svg")).sorted().toList();
		}
		empty(output);

		BufferedImage preview = new BufferedImage(PREVIEW * SIZES.size(), PREVIEW * drawings.size(), BufferedImage.TYPE_INT_RGB);
		Graphics2D graphics = preview.createGraphics();
		graphics.setColor(Color.GRAY);
		graphics.fillRect(0, 0, preview.getWidth(), preview.getHeight());
		try {
			for (int row = 0; row < drawings.size(); row++) {
				String texture = source.relativize(drawings.get(row)).toString().replace(".svg", ".png");
				// The largest first: it uses every layer, so it finds every problem.
				for (int column = SIZES.size() - 1; column >= 0; column--) {
					int size = SIZES.get(column);
					Path root = size == 16 ? output : output.resolve("resourcepacks/slime_" + size);
					Path file = root.resolve("assets/sticky_hopper_remix/textures").resolve(texture);
					BufferedImage image = render(drawings.get(row), size);
					Files.createDirectories(file.getParent());
					ImageIO.write(image, "png", file.toFile());
					graphics.drawImage(image, column * PREVIEW, row * PREVIEW, PREVIEW, PREVIEW, null);
				}
			}
		} catch (BadDrawing e) {
			System.err.println(e.getMessage());
			System.exit(1);
		}
		ImageIO.write(preview, "png", Path.of(args[2]).toFile());
	}

	/** Draws one SVG file as a texture this many pixels wide and high. */
	public static BufferedImage render(Path drawing, int size) throws Exception {
		SVGDocument svg = Drawing.read(drawing, size);
		FloatSize page = svg.size();
		if (Math.abs(page.width - page.height) > 0.001 * page.width) {
			throw new BadDrawing(drawing, Set.of("a page that isn't square: " + page.width + " by " + page.height));
		}

		int width = size * SAMPLES;
		BufferedImage image = new BufferedImage(width, width, BufferedImage.TYPE_INT_ARGB);
		Graphics2D graphics = image.createGraphics();
		graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		graphics.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
		// Whatever units the page is in, it fills the texture.
		graphics.scale(width / page.width, width / page.height);
		svg.render(null, graphics);
		graphics.dispose();
		return shrink(image, size);
	}

	/** Averages the colours in each pixel, and makes it solid or clear, so edges are sharp and never go dark. */
	private static BufferedImage shrink(BufferedImage large, int size) {
		BufferedImage small = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		for (int y = 0; y < size; y++) {
			for (int x = 0; x < size; x++) {
				long[] sum = new long[4];
				for (int argb : large.getRGB(x * SAMPLES, y * SAMPLES, SAMPLES, SAMPLES, null, 0, SAMPLES)) {
					int alpha = argb >>> 24;
					sum[0] += alpha;
					for (int channel = 1; channel < 4; channel++) {
						sum[channel] += (long) alpha * (argb >> 24 - 8 * channel & 255);
					}
				}
				if (sum[0] * 2 >= 255L * SAMPLES * SAMPLES) {
					small.setRGB(x, y, 255 << 24 | (int) (sum[1] / sum[0]) << 16 | (int) (sum[2] / sum[0]) << 8 | (int) (sum[3] / sum[0]));
				}
			}
		}
		return small;
	}

	/** So a texture goes away when its drawing does. */
	private static void empty(Path folder) throws IOException {
		if (Files.exists(folder)) {
			try (var files = Files.walk(folder)) {
				for (Path file : files.sorted(Comparator.reverseOrder()).toList()) {
					Files.delete(file);
				}
			}
		}
	}
}
