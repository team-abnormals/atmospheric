package com.teamabnormals.atmospheric.core.mixin;

import com.teamabnormals.atmospheric.core.other.AtmosphericEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public abstract class BiomeMixin {

	@Shadow
	public abstract boolean warmEnoughToRain(BlockPos pos);

	@Inject(method = "shouldSnow", at = @At("HEAD"))
	private void shouldSnow(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (!this.warmEnoughToRain(pos)) {
			AtmosphericEvents.replaceBlocksWithSnowy(level, pos);
		}
	}
}