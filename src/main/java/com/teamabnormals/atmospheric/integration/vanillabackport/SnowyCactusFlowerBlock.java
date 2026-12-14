package com.teamabnormals.atmospheric.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.CactusFlowerBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;

public class SnowyCactusFlowerBlock extends CactusFlowerBlock {
	public SnowyCactusFlowerBlock(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
		return new ItemStack(ModBlocks.CACTUS_FLOWER.get());
	}
}