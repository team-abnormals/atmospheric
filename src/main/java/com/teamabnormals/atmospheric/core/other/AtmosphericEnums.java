package com.teamabnormals.atmospheric.core.other;

import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import com.teamabnormals.atmospheric.core.registry.AtmosphericItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.Boat.Type;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;

public class AtmosphericEnums {
	public static final EnumProxy<Type> ROSEWOOD_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.ROSEWOOD_PLANKS.get(),
			AtmosphericProperties.ROSEWOOD_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.ROSEWOOD_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.ROSEWOOD_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> MORADO_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.MORADO_PLANKS.get(),
			AtmosphericProperties.MORADO_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.MORADO_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.MORADO_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> YUCCA_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.YUCCA_PLANKS.get(),
			AtmosphericProperties.YUCCA_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.YUCCA_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.YUCCA_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> ASPEN_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.ASPEN_PLANKS.get(),
			AtmosphericProperties.ASPEN_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.ASPEN_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.ASPEN_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> KOUSA_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.KOUSA_PLANKS.get(),
			AtmosphericProperties.KOUSA_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.KOUSA_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.KOUSA_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> LAUREL_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.LAUREL_PLANKS.get(),
			AtmosphericProperties.LAUREL_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.LAUREL_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.LAUREL_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> GRIMWOOD_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AtmosphericBlocks.GRIMWOOD_PLANKS.get(),
			AtmosphericProperties.GRIMWOOD_WOOD_TYPE.name(),
			(Supplier<Item>) () -> AtmosphericItems.GRIMWOOD_BOAT.get(),
			(Supplier<Item>) () -> AtmosphericItems.GRIMWOOD_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
}