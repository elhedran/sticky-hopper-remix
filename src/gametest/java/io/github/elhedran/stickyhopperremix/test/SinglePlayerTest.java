package io.github.elhedran.stickyhopperremix.test;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.fabricmc.fabric.api.client.gametest.v1.world.TestWorldSave;
import net.minecraft.client.gui.screens.inventory.HopperScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

/** Runs the real client: the rule (AC-1), saving and loading (AC-10), the name (AC-15), in single player (AC-17). */
public class SinglePlayerTest implements FabricClientGameTest {
	private static final BlockPos HOPPER = new BlockPos(2, 100, 2);

	@Override
	public void runTest(ClientGameTestContext context) {
		TestWorldSave save;
		try (TestSingleplayerContext world = context.worldBuilder().create()) {
			save = world.getWorldSave();
			world.getServer().runOnServer(server -> {
				var level = server.overworld();
				var player = server.getPlayerList().getPlayers().getFirst();
				level.setBlockAndUpdate(HOPPER.south(2).below(), Blocks.STONE.defaultBlockState());
				player.teleportTo(HOPPER.getX() + 0.5, HOPPER.getY(), HOPPER.getZ() + 2.5);
				level.setBlockAndUpdate(HOPPER.below(), Blocks.CHEST.defaultBlockState());
				level.setBlockAndUpdate(HOPPER, StickyHopperRemix.STICKY_HOPPER.defaultBlockState().setValue(HopperBlock.FACING, Direction.DOWN));
				Container hopper = container(server, HOPPER);
				hopper.setItem(0, new ItemStack(Items.STONE, 4));
				hopper.setItem(1, new ItemStack(Items.IRON_SWORD));
			});
			context.waitTicks(80);
			world.getServer().runOnServer(SinglePlayerTest::checkContents);

			world.getServer().runOnServer(server -> server.getPlayerList().getPlayers().getFirst()
				.openMenu(server.overworld().getBlockState(HOPPER).getMenuProvider(server.overworld(), HOPPER)));
			context.waitForScreen(HopperScreen.class);
			String title = context.computeOnClient(client -> client.gui.screen().getTitle().getString());
			check(title.equals("Sticky Hopper"), "the screen is called " + title);
			context.takeScreenshot("sticky_hopper_screen");
			context.setScreen(() -> null);
			context.getInput().lookAt(HOPPER);
			context.waitTicks(5);
			context.takeScreenshot("sticky_hopper_block");
		}
		try (TestSingleplayerContext world = save.open()) {
			context.waitTicks(40);
			world.getServer().runOnServer(SinglePlayerTest::checkContents);
		}
	}

	private static void checkContents(MinecraftServer server) {
		Container hopper = container(server, HOPPER);
		check(hopper.getItem(0).getCount() == 1 && hopper.getItem(1).is(Items.IRON_SWORD), "the hopper didn't keep the last item in each slot");
		check(container(server, HOPPER.below()).countItem(Items.STONE) == 3, "the chest didn't get the other items");
	}

	private static Container container(MinecraftServer server, BlockPos pos) {
		return (Container) server.overworld().getBlockEntity(pos);
	}

	private static void check(boolean passed, String problem) {
		if (!passed) {
			throw new AssertionError(problem);
		}
	}
}
