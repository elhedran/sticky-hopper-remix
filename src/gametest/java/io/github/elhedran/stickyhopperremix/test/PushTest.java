package io.github.elhedran.stickyhopperremix.test;

import static io.github.elhedran.stickyhopperremix.test.Hoppers.NORMAL;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.STICKY;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.at;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.chest;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.expectSlots;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.expectTotal;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.place;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.total;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.item.base.SingleItemStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/** What a sticky hopper pushes out, and how fast. */
public class PushTest {
	private static final BlockPos HOPPER = new BlockPos(3, 3, 3);

	/** Stands in for a block from another mod that stores items without being a container. */
	private static final SingleItemStorage MODDED_STORAGE = new SingleItemStorage() {
		@Override
		protected long getCapacity(ItemVariant variant) {
			return 64;
		}
	};

	static {
		ItemStorage.SIDED.registerForBlocks((level, pos, state, blockEntity, side) -> MODDED_STORAGE, Blocks.SPONGE);
	}

	@GameTest(maxTicks = 300)
	public void ac1KeepsTheLastItemInEachSlotAboveAChest(GameTestHelper helper) {
		Container chest = chest(helper, HOPPER.below());
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN,
			new ItemStack(Items.STONE, 5), new ItemStack(Items.DIRT, 1), new ItemStack(Items.SAND, 2), ItemStack.EMPTY, new ItemStack(Items.STONE, 3));
		helper.runAfterDelay(150, () -> {
			expectSlots(helper, hopper, 1, 1, 1, 0, 1);
			expectTotal(helper, chest, 7, "chest");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void ac1KeepsTheLastItemWhenPushingSideways(GameTestHelper helper) {
		for (Direction side : Direction.Plane.HORIZONTAL) {
			chest(helper, HOPPER.relative(side, 2));
			place(helper, STICKY, HOPPER.relative(side), side, new ItemStack(Items.STONE, 4));
		}
		helper.runAfterDelay(100, () -> {
			for (Direction side : Direction.Plane.HORIZONTAL) {
				expectSlots(helper, at(helper, HOPPER.relative(side)), 1);
				expectTotal(helper, at(helper, HOPPER.relative(side, 2)), 3, "chest");
			}
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void ac1KeepsTheLastItemWhateverItPushesInto(GameTestHelper helper) {
		// Into a hopper, a furnace, a locked sticky hopper and a chest minecart.
		BlockPos[] places = {new BlockPos(1, 3, 1), new BlockPos(5, 3, 1), new BlockPos(1, 3, 5), new BlockPos(5, 3, 5)};
		List<Container> hoppers = new ArrayList<>();
		for (BlockPos pos : places) {
			hoppers.add(place(helper, STICKY, pos, Direction.EAST, new ItemStack(Items.OAK_LOG, 4)));
		}
		Container hopper = place(helper, NORMAL, places[0].east(), Direction.DOWN);
		helper.setBlock(places[1].east(), Blocks.FURNACE);
		Container furnace = at(helper, places[1].east());
		Container sticky = place(helper, STICKY, places[2].east(), Direction.DOWN);
		helper.setBlock(places[3].east().below(), Blocks.STONE);
		helper.setBlock(places[3].east(), Blocks.RAIL);
		Container minecart = helper.spawn(EntityTypes.CHEST_MINECART, places[3].east());
		helper.runAfterDelay(100, () -> {
			hoppers.forEach(it -> expectSlots(helper, it, 1));
			expectTotal(helper, hopper, 3, "hopper");
			expectTotal(helper, furnace, 3, "furnace");
			expectTotal(helper, sticky, 3, "sticky hopper");
			expectTotal(helper, minecart, 3, "chest minecart");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void ac1KeepsTheLastItemAboveModdedStorage(GameTestHelper helper) {
		helper.setBlock(HOPPER.below(), Blocks.SPONGE);
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 1), new ItemStack(Items.STONE, 4));
		helper.runAfterDelay(100, () -> {
			expectSlots(helper, hopper, 1, 1);
			helper.assertValueEqual(MODDED_STORAGE.amount, 3L, "items in the storage");
			helper.succeed();
		});
	}

	/** Lithium stops ticking hoppers that have nothing to do, so give it time to do that first. */
	@GameTest(maxTicks = 400)
	public void ac1PushesAgainAfterWaitingWithOnlyHeldItems(GameTestHelper helper) {
		Container chest = chest(helper, HOPPER.below());
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 1));
		helper.startSequence()
			.thenIdle(100)
			.thenExecute(() -> expectTotal(helper, chest, 0, "chest"))
			.thenExecute(() -> hopper.setItem(0, new ItemStack(Items.STONE, 3)))
			.thenIdle(60)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 1);
				expectTotal(helper, chest, 2, "chest");
			})
			.thenSucceed();
	}

	@GameTest(maxTicks = 400)
	public void ac1PushesAgainWhenAFullChestGetsRoom(GameTestHelper helper) {
		Container chest = chest(helper, HOPPER.below());
		for (int slot = 0; slot < chest.getContainerSize(); slot++) {
			chest.setItem(slot, new ItemStack(Items.DIRT, 64));
		}
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 3));
		helper.startSequence()
			.thenIdle(100)
			.thenExecute(() -> expectSlots(helper, hopper, 3))
			.thenExecute(() -> chest.setItem(0, ItemStack.EMPTY))
			.thenIdle(60)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 1);
				expectSlots(helper, chest, 2);
			})
			.thenSucceed();
	}

	@GameTest(maxTicks = 300)
	public void ac1NoItemIsLostWhenTheTargetRefusesIt(GameTestHelper helper) {
		// A furnace takes only fuel from the side, and this sticky hopper has no slot for stone.
		helper.setBlock(HOPPER.east(), Blocks.FURNACE);
		Container intoFurnace = place(helper, STICKY, HOPPER, Direction.EAST, new ItemStack(Items.STONE, 3));
		Container refusing = place(helper, STICKY, new BlockPos(1, 2, 1), Direction.WEST, new ItemStack(Items.DIRT), new ItemStack(Items.SAND),
			new ItemStack(Items.GRAVEL), new ItemStack(Items.CLAY), new ItemStack(Items.COAL));
		Container intoSticky = place(helper, NORMAL, new BlockPos(1, 3, 1), Direction.DOWN, new ItemStack(Items.STONE, 1), new ItemStack(Items.STICK, 2));
		helper.runAfterDelay(100, () -> {
			expectSlots(helper, intoFurnace, 3);
			expectTotal(helper, at(helper, HOPPER.east()), 0, "furnace");
			expectSlots(helper, intoSticky, 1, 2);
			expectSlots(helper, refusing, 1, 1, 1, 1, 1);
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void normalHoppersStillPushEverything(GameTestHelper helper) {
		Container chest = chest(helper, HOPPER.below());
		Container hopper = place(helper, NORMAL, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 3));
		helper.runAfterDelay(100, () -> {
			expectTotal(helper, hopper, 0, "hopper");
			expectTotal(helper, chest, 3, "chest");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 500)
	public void ac8AStreamArrivesAtTheSameTicksAsThroughNormalHoppers(GameTestHelper helper) {
		compareLines(helper, 12, STICKY, STICKY, STICKY, STICKY);
	}

	@GameTest(maxTicks = 500)
	public void ac8ASingleItemArrivesAtTheSameTickAsThroughNormalHoppers(GameTestHelper helper) {
		compareLines(helper, 1, STICKY, STICKY, STICKY, STICKY);
	}

	@GameTest(maxTicks = 500)
	public void ac8MixedLinesAreAsFastAsNormalHoppers(GameTestHelper helper) {
		compareLines(helper, 12, NORMAL, STICKY, NORMAL, STICKY);
	}

	/** Runs the line next to one of normal hoppers, and compares when each item reaches the end. */
	private static void compareLines(GameTestHelper helper, int items, Block... hoppers) {
		List<Long> expected = new ArrayList<>();
		List<Long> actual = new ArrayList<>();
		Container normalEnd = line(helper, 1, NORMAL, NORMAL, NORMAL, NORMAL);
		Container end = line(helper, 5, hoppers);
		// Start once everything has settled, by filling the chests that feed the lines.
		helper.runAfterDelay(60, () -> {
			at(helper, new BlockPos(1, 4, 1)).setItem(0, new ItemStack(Items.STONE, items));
			at(helper, new BlockPos(1, 4, 5)).setItem(0, new ItemStack(Items.STONE, items));
		});
		helper.onEachTick(() -> {
			record(helper, normalEnd, expected);
			record(helper, end, actual);
		});
		helper.runAfterDelay(350, () -> {
			helper.assertValueEqual(expected.size(), items, "items through the normal hoppers");
			helper.assertValueEqual(actual, expected, "ticks when items arrived");
			helper.succeed();
		});
	}

	private static Container line(GameTestHelper helper, int z, Block... hoppers) {
		chest(helper, new BlockPos(1, 4, z));
		for (int i = 0; i < hoppers.length; i++) {
			BlockPos pos = new BlockPos(1 + i, 3, z);
			if (hoppers[i] == STICKY) {
				place(helper, STICKY, pos, Direction.EAST, new ItemStack(Items.STONE, 1));
			} else {
				place(helper, NORMAL, pos, Direction.EAST);
			}
		}
		return chest(helper, new BlockPos(1 + hoppers.length, 3, z));
	}

	private static void record(GameTestHelper helper, Container end, List<Long> ticks) {
		while (ticks.size() < total(end)) {
			ticks.add(helper.getTick());
		}
	}
}
