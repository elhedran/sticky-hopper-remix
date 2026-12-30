package io.github.elhedran.stickyhopperremix.test;

import java.util.stream.IntStream;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

/** Shared steps for the hopper tests. */
final class Hoppers {
	static final Block STICKY = StickyHopperRemix.STICKY_HOPPER;
	static final Block NORMAL = Blocks.HOPPER;

	private Hoppers() {
	}

	static Container place(GameTestHelper helper, Block hopper, BlockPos pos, Direction facing, ItemStack... items) {
		helper.setBlock(pos, hopper.defaultBlockState().setValue(HopperBlock.FACING, facing));
		return fill(at(helper, pos), items);
	}

	static Container chest(GameTestHelper helper, BlockPos pos, ItemStack... items) {
		helper.setBlock(pos, Blocks.CHEST);
		return fill(at(helper, pos), items);
	}

	static Container at(GameTestHelper helper, BlockPos pos) {
		return helper.getBlockEntity(pos, BaseContainerBlockEntity.class);
	}

	private static Container fill(Container container, ItemStack... items) {
		for (int slot = 0; slot < items.length; slot++) {
			container.setItem(slot, items[slot]);
		}
		return container;
	}

	static int total(Container container) {
		return IntStream.range(0, container.getContainerSize()).map(slot -> container.getItem(slot).getCount()).sum();
	}

	static void expectSlots(GameTestHelper helper, Container container, int... counts) {
		for (int slot = 0; slot < counts.length; slot++) {
			helper.assertValueEqual(container.getItem(slot).getCount(), counts[slot], "items in slot " + slot);
		}
	}

	static void expectTotal(GameTestHelper helper, Container container, int count, String where) {
		helper.assertValueEqual(total(container), count, "items in the " + where);
	}
}
