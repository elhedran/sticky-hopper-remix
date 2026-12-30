package io.github.elhedran.stickyhopperremix.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.fabric.api.transfer.v1.item.ContainerStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;
import io.github.elhedran.stickyhopperremix.StickyRule;

@Mixin(HopperBlockEntity.class)
abstract class HopperBlockEntityMixin {
	@Shadow
	private static Container getAttachedContainer(Level level, BlockPos pos, HopperBlockEntity hopper) {
		throw new AssertionError();
	}

	@Shadow
	private static boolean isFullContainer(Container container, Direction side) {
		throw new AssertionError();
	}

	/**
	 * Takes over every push out of or into a sticky hopper, and leaves the rest alone. It has to come
	 * first in the method: Lithium and Fabric API both add their own pushes further down, and those
	 * don't know the rule.
	 */
	@Inject(method = "ejectItems", at = @At("HEAD"), cancellable = true)
	private static void sticky_hopper_remix$push(Level level, BlockPos pos, HopperBlockEntity hopper, CallbackInfoReturnable<Boolean> result) {
		Direction facing = hopper.getBlockState().getValue(HopperBlock.FACING);
		if (StickyRule.isSticky(hopper) || level.getBlockState(pos.relative(facing)).is(StickyHopperRemix.STICKY_HOPPER)) {
			result.setReturnValue(sticky_hopper_remix$pushOne(level, pos, hopper, facing));
		}
	}

	@Unique
	private static boolean sticky_hopper_remix$pushOne(Level level, BlockPos pos, HopperBlockEntity hopper, Direction facing) {
		Direction side = facing.getOpposite();
		Container target = getAttachedContainer(level, pos, hopper);
		if (target == null) {
			return sticky_hopper_remix$pushOneToStorage(level, pos.relative(facing), hopper, side);
		}
		if (isFullContainer(target, side)) {
			return false;
		}

		int kept = StickyRule.kept(hopper);
		for (int slot = 0; slot < hopper.getContainerSize(); slot++) {
			ItemStack stack = hopper.getItem(slot);
			int count = stack.getCount();
			if (count <= kept) {
				continue;
			}
			// Take the item out before offering it, so it is never in both places.
			if (HopperBlockEntity.addItem(hopper, target, hopper.removeItem(slot, 1), side).isEmpty()) {
				target.setChanged();
				return true;
			}
			stack.setCount(count);
			if (count == 1) {
				hopper.setItem(slot, stack);
			}
		}
		return false;
	}

	/** Blocks from other mods can store items without being a container. */
	@Unique
	private static boolean sticky_hopper_remix$pushOneToStorage(Level level, BlockPos targetPos, HopperBlockEntity hopper, Direction side) {
		var target = ItemStorage.SIDED.find(level, targetPos, side);
		if (target == null) {
			return false;
		}
		int kept = StickyRule.kept(hopper);
		ContainerStorage source = ContainerStorage.of(hopper, side.getOpposite());
		for (int slot = 0; slot < hopper.getContainerSize(); slot++) {
			if (hopper.getItem(slot).getCount() > kept && StorageUtil.move(source.getSlot(slot), target, item -> true, 1, null) == 1) {
				return true;
			}
		}
		return false;
	}

	/**
	 * An empty hopper that receives an item waits before passing it on. A sticky hopper with only held
	 * items has to wait too, or items would race through a line of them.
	 */
	@WrapOperation(method = "tryMoveInItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/Container;isEmpty()Z"))
	private static boolean sticky_hopper_remix$heldItemsCountAsEmpty(Container container, Operation<Boolean> isEmpty) {
		return StickyRule.isSticky(container) ? StickyRule.hasNothingToPush((HopperBlockEntity) container) : isEmpty.call(container);
	}

	@ModifyReturnValue(method = "getDefaultName", at = @At("RETURN"))
	private Component sticky_hopper_remix$name(Component name) {
		return StickyRule.isSticky((HopperBlockEntity) (Object) this) ? StickyHopperRemix.STICKY_HOPPER.getName() : name;
	}
}
