package io.github.elhedran.stickyhopperremix.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

@Mixin(RedstoneWireBlock.class)
abstract class RedstoneWireBlockMixin {
	/** Minecraft names the hopper itself here, not a tag, so dust would refuse to sit on ours. */
	@ModifyReturnValue(method = "canSurviveOn", at = @At("RETURN"))
	private boolean sticky_hopper_remix$sitsOnStickyHoppers(boolean canSurvive, BlockGetter level, BlockPos pos, BlockState state) {
		return canSurvive || state.is(StickyHopperRemix.STICKY_HOPPER);
	}
}
