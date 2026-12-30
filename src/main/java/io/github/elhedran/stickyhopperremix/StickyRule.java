package io.github.elhedran.stickyhopperremix;

import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

/** The one rule: a sticky hopper never pushes out the last item in a slot. */
public final class StickyRule {
	private StickyRule() {
	}

	public static boolean isSticky(Container container) {
		return container instanceof HopperBlockEntity hopper && hopper.getBlockState().is(StickyHopperRemix.STICKY_HOPPER);
	}

	/** How many items a hopper keeps in each slot when it pushes. */
	public static int kept(HopperBlockEntity hopper) {
		return isSticky(hopper) ? 1 : 0;
	}

	public static boolean hasNothingToPush(HopperBlockEntity hopper) {
		int kept = kept(hopper);
		for (int slot = 0; slot < hopper.getContainerSize(); slot++) {
			if (hopper.getItem(slot).getCount() > kept) {
				return false;
			}
		}
		return true;
	}
}
