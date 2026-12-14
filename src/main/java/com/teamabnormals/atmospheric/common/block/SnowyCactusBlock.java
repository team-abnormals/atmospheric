package com.teamabnormals.atmospheric.common.block;

import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import com.teamabnormals.atmospheric.integration.vanillabackport.VBIntegration;
import com.teamabnormals.blueprint.core.util.BlockUtil;
import com.teamabnormals.blueprint.core.util.CompatUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;

public class SnowyCactusBlock extends CactusBlock {

	public SnowyCactusBlock(Properties properties) {
		super(properties);
	}

	@Override
	public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		BlockPos abovePos = pos.above();
		if (level.isEmptyBlock(abovePos)) {
			int height;
			for (height = 1; level.getBlockState(pos.below(height)).getBlock() instanceof CactusBlock; ++height) {
			}

			int age = state.getValue(AGE);

			if (CompatUtil.vanillaBackport() && VBIntegration.shouldGenerateCactusFlowers()) {
				if (age == 8 && this.canSurvive(this.defaultBlockState(), level, abovePos)) {
					double flowerChance = height >= 3 ? 0.25 : 0.1;
					if (random.nextDouble() <= flowerChance) {
						level.setBlockAndUpdate(abovePos, AtmosphericBlocks.SNOWY_CACTUS_FLOWER.get().defaultBlockState());
					}
				}
			}

			if (height < 3) {
				if (CommonHooks.canCropGrow(level, abovePos, state, true)) {
					if (age == 15) {
						level.setBlockAndUpdate(abovePos, this.defaultBlockState());
						BlockState newState = Blocks.CACTUS.defaultBlockState().setValue(AGE, 0);
						level.setBlockAndUpdate(pos, newState);
						level.neighborChanged(newState, abovePos, this, pos, false);
					} else {
						level.setBlock(pos, state.setValue(AGE, age + 1), 4);
					}
					CommonHooks.fireCropGrowPost(level, pos, state);
				}
			}
		}
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
		return new ItemStack(Blocks.CACTUS);
	}

	@Override
	public BlockState updateShape(BlockState state, Direction direction, BlockState offsetState, LevelAccessor level, BlockPos pos, BlockPos offsetPos) {
		if (direction == Direction.UP && offsetState.is(Blocks.CACTUS)) {
			level.setBlock(pos.above(), BlockUtil.transferAllBlockStates(offsetState, this.defaultBlockState()), 2);
			return BlockUtil.transferAllBlockStates(state, Blocks.CACTUS.defaultBlockState());
		}

		return super.updateShape(state, direction, offsetState, level, pos, offsetPos);
	}
}
