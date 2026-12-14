package com.teamabnormals.atmospheric.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.teamabnormals.atmospheric.core.other.AtmosphericProperties;
import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

import java.util.function.Supplier;

public class VBIntegration {
	public static final Supplier<Block> ASPEN_SHELF = () -> new ShelfBlock(AtmosphericProperties.ASPEN.shelf());
	public static final Supplier<Block> KOUSA_SHELF = () -> new ShelfBlock(AtmosphericProperties.KOUSA.shelf());
	public static final Supplier<Block> ROSEWOOD_SHELF = () -> new ShelfBlock(AtmosphericProperties.ROSEWOOD.shelf());
	public static final Supplier<Block> MORADO_SHELF = () -> new ShelfBlock(AtmosphericProperties.MORADO.shelf());
	public static final Supplier<Block> GRIMWOOD_SHELF = () -> new ShelfBlock(AtmosphericProperties.GRIMWOOD.shelf());
	public static final Supplier<Block> LAUREL_SHELF = () -> new ShelfBlock(AtmosphericProperties.LAUREL.shelf());
	public static final Supplier<Block> YUCCA_SHELF = () -> new ShelfBlock(AtmosphericProperties.YUCCA.shelf());

	public static final Supplier<Block> SNOWY_CACTUS_FLOWER = () -> new SnowyCactusFlowerBlock(Block.Properties.ofFullCopy(ModBlocks.CACTUS_FLOWER.get()));

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), AtmosphericBlocks.ASPEN_SHELF.get(), AtmosphericBlocks.KOUSA_SHELF.get(), AtmosphericBlocks.ROSEWOOD_SHELF.get(), AtmosphericBlocks.MORADO_SHELF.get(), AtmosphericBlocks.GRIMWOOD_SHELF.get(), AtmosphericBlocks.LAUREL_SHELF.get(), AtmosphericBlocks.YUCCA_SHELF.get());
	}

	public static boolean shouldGenerateCactusFlowers() {
		return VanillaBackport.COMMON_CONFIG.hasCactusFlowers.get();
	}

	public static boolean isCactusFlower(BlockState state) {
		return state.is(ModBlocks.CACTUS_FLOWER.get());
	}
}