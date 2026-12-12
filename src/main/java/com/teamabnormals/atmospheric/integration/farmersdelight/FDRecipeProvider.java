package com.teamabnormals.atmospheric.integration.farmersdelight;

import com.teamabnormals.atmospheric.core.data.server.AtmosphericRecipeProvider;
import com.teamabnormals.atmospheric.core.other.AtmosphericProperties;
import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import com.teamabnormals.atmospheric.integration.boatload.AtmosphericBoatTypes;
import com.teamabnormals.blueprint.core.api.conditions.BlueprintAndCondition;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks.*;
import static com.teamabnormals.atmospheric.core.registry.AtmosphericItems.*;

public abstract class FDRecipeProvider extends AtmosphericRecipeProvider {

	public FDRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output) {
		cuttingRecipe(output, AtmosphericBlocks.FIRETHORN, Items.RED_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.FORSYTHIA, Items.YELLOW_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.GILIA, Items.PURPLE_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.HOT_MONKEY_BRUSH, Items.ORANGE_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.SCALDING_MONKEY_BRUSH, Items.RED_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.WARM_MONKEY_BRUSH, Items.YELLOW_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.WATER_HYACINTH, Items.PURPLE_DYE, 2);
		cuttingRecipe(output, AtmosphericBlocks.YUCCA_FLOWER, Items.LIGHT_GRAY_DYE, 2);

		salvagePlankFromFurniture(output, AtmosphericProperties.ASPEN_WOOD_TYPE, ASPEN_PLANKS, List.of(ASPEN_DOOR, ASPEN_TRAPDOOR, ASPEN_SIGNS.getFirst(), ASPEN_HANGING_SIGNS.getFirst(), ASPEN_FENCE, ASPEN_FENCE_GATE, ASPEN_PRESSURE_PLATE, ASPEN_BUTTON, ASPEN_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.ASPEN);
		stripLogForBark(output, ASPEN_LOG, STRIPPED_ASPEN_LOG);
		stripLogForBark(output, ASPEN_WOOD, STRIPPED_ASPEN_WOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.KOUSA_WOOD_TYPE, KOUSA_PLANKS, List.of(KOUSA_DOOR, KOUSA_TRAPDOOR, KOUSA_SIGNS.getFirst(), KOUSA_HANGING_SIGNS.getFirst(), KOUSA_FENCE, KOUSA_FENCE_GATE, KOUSA_PRESSURE_PLATE, KOUSA_BUTTON, KOUSA_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.KOUSA);
		stripLogForBark(output, KOUSA_LOG, STRIPPED_KOUSA_LOG);
		stripLogForBark(output, KOUSA_WOOD, STRIPPED_KOUSA_WOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.ROSEWOOD_WOOD_TYPE, ROSEWOOD_PLANKS, List.of(ROSEWOOD_DOOR, ROSEWOOD_TRAPDOOR, ROSEWOOD_SIGNS.getFirst(), ROSEWOOD_HANGING_SIGNS.getFirst(), ROSEWOOD_FENCE, ROSEWOOD_FENCE_GATE, ROSEWOOD_PRESSURE_PLATE, ROSEWOOD_BUTTON, ROSEWOOD_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.ROSEWOOD);
		stripLogForBark(output, ROSEWOOD_LOG, STRIPPED_ROSEWOOD_LOG);
		stripLogForBark(output, ROSEWOOD, STRIPPED_ROSEWOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.MORADO_WOOD_TYPE, MORADO_PLANKS, List.of(MORADO_DOOR, MORADO_TRAPDOOR, MORADO_SIGNS.getFirst(), MORADO_HANGING_SIGNS.getFirst(), MORADO_FENCE, MORADO_FENCE_GATE, MORADO_PRESSURE_PLATE, MORADO_BUTTON, MORADO_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.MORADO);
		stripLogForBark(output, MORADO_LOG, STRIPPED_MORADO_LOG);
		stripLogForBark(output, MORADO_WOOD, STRIPPED_MORADO_WOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.LAUREL_WOOD_TYPE, LAUREL_PLANKS, List.of(LAUREL_DOOR, LAUREL_TRAPDOOR, LAUREL_SIGNS.getFirst(), LAUREL_HANGING_SIGNS.getFirst(), LAUREL_FENCE, LAUREL_FENCE_GATE, LAUREL_PRESSURE_PLATE, LAUREL_BUTTON, LAUREL_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.LAUREL);
		stripLogForBark(output, LAUREL_LOG, STRIPPED_LAUREL_LOG);
		stripLogForBark(output, LAUREL_WOOD, STRIPPED_LAUREL_WOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.GRIMWOOD_WOOD_TYPE, GRIMWOOD_PLANKS, List.of(GRIMWOOD_DOOR, GRIMWOOD_TRAPDOOR, GRIMWOOD_SIGNS.getFirst(), GRIMWOOD_HANGING_SIGNS.getFirst(), GRIMWOOD_FENCE, GRIMWOOD_FENCE_GATE, GRIMWOOD_PRESSURE_PLATE, GRIMWOOD_BUTTON, GRIMWOOD_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.GRIMWOOD);
		stripLogForBark(output, GRIMWOOD_LOG, STRIPPED_GRIMWOOD_LOG);
		stripLogForBark(output, GRIMWOOD, STRIPPED_GRIMWOOD);

		salvagePlankFromFurniture(output, AtmosphericProperties.YUCCA_WOOD_TYPE, YUCCA_PLANKS, List.of(YUCCA_DOOR, YUCCA_TRAPDOOR, YUCCA_SIGNS.getFirst(), YUCCA_HANGING_SIGNS.getFirst(), YUCCA_FENCE, YUCCA_FENCE_GATE, YUCCA_PRESSURE_PLATE, YUCCA_BUTTON, YUCCA_BOAT));
		salvageBlockFromVehicle(output, AtmosphericBoatTypes.YUCCA);
		stripLogForBark(output, YUCCA_LOG, STRIPPED_YUCCA_LOG);
		stripLogForBark(output, YUCCA_WOOD, STRIPPED_YUCCA_WOOD);
	}

	public static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	public static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(new BlueprintAndCondition(BOATLOADED, FARMERS_DELIGHT_LOADED)));
	}

	public static void stripLogForBark(RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), CuttingRecipes.AXES_STRIP, strippedLog).addResult(ModItems.TREE_BARK.get()).addSound(SoundEvents.AXE_STRIP).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}
}