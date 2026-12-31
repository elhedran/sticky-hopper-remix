package io.github.elhedran.stickyhopperremix.test;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;
import javax.imageio.ImageIO;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

/** Runs the real client: the slime lies over another pack's hopper (AC-13), and larger art is there but off (AC-19). */
public class SlimeArtTest implements FabricClientGameTest {
	private static final BlockPos HOPPER = new BlockPos(2, 100, 2);
	private static final String RECOLOUR = "file/recoloured_hopper";

	@Override
	public void runTest(ClientGameTestContext context) {
		ac19LargerArtIsOffUntilChosen(context);
		ac13TheSlimeLiesOverAPacksHopper(context);
	}

	private static void ac19LargerArtIsOffUntilChosen(ClientGameTestContext context) {
		check(slimeSize(context) == 16, "players don't start with the 16 pixel art");
		for (int size : new int[] {32, 64, 128}) {
			String id = StickyHopperRemix.MOD_ID + ":slime_" + size;
			context.runOnClient(client -> {
				var packs = client.getResourcePackRepository();
				check(packs.isAvailable(id), id + " isn't in the resource pack menu");
				check(!packs.getSelectedIds().contains(id), id + " is on by default");
				check(packs.getPack(id).getCompatibility().isCompatible(), id + " is shown as made for another version");
				String title = packs.getPack(id).getTitle().getString();
				check(title.contains("Sticky Hopper") && title.contains(size + " pixels"), id + " is called " + title);
			});
			choose(context, id, true);
			check(slimeSize(context) == size, id + " doesn't change the art to " + size + " pixels");
			choose(context, id, false);
		}
		check(slimeSize(context) == 16, "the 16 pixel art doesn't come back");
	}

	private static void ac13TheSlimeLiesOverAPacksHopper(ClientGameTestContext context) {
		context.runOnClient(client -> writeRecolouringPack(client.getResourcePackDirectory().resolve("recoloured_hopper")));
		try (TestSingleplayerContext world = context.worldBuilder().create()) {
			world.getServer().runOnServer(server -> {
				var player = server.getPlayerList().getPlayers().getFirst();
				server.overworld().setBlockAndUpdate(HOPPER.south(2).below(), Blocks.STONE.defaultBlockState());
				server.overworld().setBlockAndUpdate(HOPPER, StickyHopperRemix.STICKY_HOPPER.defaultBlockState());
				player.teleportTo(HOPPER.getX() + 0.5, HOPPER.getY(), HOPPER.getZ() + 2.5);
			});
			context.waitTicks(20);
			context.getInput().lookAt(HOPPER);
			expectSlimeOver(context, world, "block");
			world.getServer().runOnServer(server -> {
				server.overworld().setBlockAndUpdate(HOPPER, Blocks.AIR.defaultBlockState());
				server.getPlayerList().getPlayers().getFirst().getInventory().setItem(0, new ItemStack(StickyHopperRemix.STICKY_HOPPER_ITEM));
			});
			expectSlimeOver(context, world, "item");
		}
	}

	/** The test pack's hopper is plain magenta, a colour nothing else on the screen has. */
	private static void expectSlimeOver(ClientGameTestContext context, TestSingleplayerContext world, String what) {
		context.waitTicks(20);
		BufferedImage before = screenshot(context, world, "sticky_hopper_" + what);
		check(count(before, SlimeArtTest::isMagenta) == 0, "the " + what + " is magenta without the pack");
		choose(context, RECOLOUR, true);
		BufferedImage after = screenshot(context, world, "sticky_hopper_" + what + "_recoloured");
		choose(context, RECOLOUR, false);
		check(count(after, SlimeArtTest::isMagenta) > 200, "the " + what + " doesn't show the pack's hopper");
		int slime = count(before, SlimeArtTest::isSlime);
		check(slime > 200 && count(after, SlimeArtTest::isSlime) > slime * 0.9, "the pack hides the slime on the " + what);
	}

	private static BufferedImage screenshot(ClientGameTestContext context, TestSingleplayerContext world, String name) {
		world.getConnection().waitForChunksRender();
		Path file = context.takeScreenshot(name);
		try {
			return ImageIO.read(file.toFile());
		} catch (IOException e) {
			throw new AssertionError("the screenshot can't be read", e);
		}
	}

	private static int count(BufferedImage image, IntPredicate colour) {
		return (int) Arrays.stream(image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth())).filter(colour).count();
	}

	private static boolean isMagenta(int rgb) {
		int red = rgb >> 16 & 255;
		int green = rgb >> 8 & 255;
		int blue = rgb & 255;
		return green < 20 && red > 60 && blue > 60;
	}

	private static boolean isSlime(int rgb) {
		int red = rgb >> 16 & 255;
		int green = rgb >> 8 & 255;
		int blue = rgb & 255;
		return green > red * 1.3 && red > blue * 1.1 && green > 60;
	}

	private static void writeRecolouringPack(Path pack) {
		BufferedImage magenta = new BufferedImage(16, 16, BufferedImage.TYPE_INT_RGB);
		for (int pixel = 0; pixel < 256; pixel++) {
			magenta.setRGB(pixel % 16, pixel / 16, 0xFF00FF);
		}
		try {
			for (String texture : List.of("block/hopper_outside", "block/hopper_top", "block/hopper_inside", "item/hopper")) {
				Path file = pack.resolve("assets/minecraft/textures/" + texture + ".png");
				Files.createDirectories(file.getParent());
				ImageIO.write(magenta, "png", file.toFile());
			}
			Files.writeString(pack.resolve("pack.mcmeta"), "{\"pack\": {\"description\": \"A magenta hopper\", \"min_format\": 104, \"max_format\": 9999}}");
		} catch (IOException e) {
			throw new AssertionError("the test's pack can't be written", e);
		}
	}

	private static void choose(ClientGameTestContext context, String pack, boolean on) {
		var reload = context.computeOnClient(client -> {
			var packs = client.getResourcePackRepository();
			packs.reload();
			check(on ? packs.addPack(pack) : packs.removePack(pack), pack + " can't be switched " + (on ? "on" : "off"));
			return client.reloadResourcePacks();
		});
		context.waitFor(client -> reload.isDone() && client.gui.overlay() == null);
	}

	private static int slimeSize(ClientGameTestContext context) {
		return context.computeOnClient(client -> {
			TextureAtlas atlas = client.getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS);
			return atlas.getSprite(Identifier.fromNamespaceAndPath(StickyHopperRemix.MOD_ID, "block/sticky_hopper_side")).contents().width();
		});
	}

	private static void check(boolean passed, String problem) {
		if (!passed) {
			throw new AssertionError(problem);
		}
	}
}
