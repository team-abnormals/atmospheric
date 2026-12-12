package com.teamabnormals.atmospheric.integration.farmersdelight;

import com.teamabnormals.atmospheric.core.other.AtmosphericProperties;
import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.function.Supplier;

public class FDIntegration {
	public static final Supplier<Block> ROSEWOOD_CABINET = () -> new CabinetBlock(AtmosphericProperties.ROSEWOOD.chest());
	public static final Supplier<Block> MORADO_CABINET = () -> new CabinetBlock(AtmosphericProperties.MORADO.chest());
	public static final Supplier<Block> YUCCA_CABINET = () -> new CabinetBlock(AtmosphericProperties.YUCCA.chest());
	public static final Supplier<Block> ASPEN_CABINET = () -> new CabinetBlock(AtmosphericProperties.ASPEN.chest());
	public static final Supplier<Block> KOUSA_CABINET = () -> new CabinetBlock(AtmosphericProperties.KOUSA.chest());
	public static final Supplier<Block> LAUREL_CABINET = () -> new CabinetBlock(AtmosphericProperties.LAUREL.chest());
	public static final Supplier<Block> GRIMWOOD_CABINET = () -> new CabinetBlock(AtmosphericProperties.GRIMWOOD.chest());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(), AtmosphericBlocks.ROSEWOOD_CABINET.get(), AtmosphericBlocks.MORADO_CABINET.get(), AtmosphericBlocks.YUCCA_CABINET.get(), AtmosphericBlocks.ASPEN_CABINET.get(), AtmosphericBlocks.KOUSA_CABINET.get(), AtmosphericBlocks.LAUREL_CABINET.get(), AtmosphericBlocks.GRIMWOOD_CABINET.get());
	}
}