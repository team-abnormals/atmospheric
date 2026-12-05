package com.teamabnormals.atmospheric.core.registry.datapack;

import com.google.common.collect.ImmutableList;
import com.teamabnormals.atmospheric.common.levelgen.placement.InSquareCenterPlacement;
import com.teamabnormals.atmospheric.core.Atmospheric;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

public class AtmosphericPlacedFeatures {
	private static final PlacedFeatureKey.Registry KEYS = new PlacedFeatureKey.Registry(Atmospheric.MOD_ID);

	public static final PlacedFeatureKey ROSEWOOD_BEES_0002 = KEYS.create("rosewood_bees_0002", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.ROSEWOOD_BEES_0002.key()), List.of()));
	public static final PlacedFeatureKey MORADO_BEES_0002 = KEYS.create("morado_bees_0002", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.MORADO_BEES_0002.key()), List.of()));
	public static final PlacedFeatureKey YUCCA = KEYS.create("yucca", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.YUCCA.key()), List.of()));
	public static final PlacedFeatureKey YUCCA_WITH_FLOWERS = KEYS.create("yucca_with_flowers", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.YUCCA_WITH_FLOWERS.key()), List.of()));
	public static final PlacedFeatureKey BABY_YUCCA = KEYS.create("baby_yucca", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.BABY_YUCCA.key()), List.of()));
	public static final PlacedFeatureKey BABY_YUCCA_WITH_FLOWERS = KEYS.create("baby_yucca_with_flowers", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.BABY_YUCCA_WITH_FLOWERS.key()), List.of()));
	public static final PlacedFeatureKey PETRIFIED_YUCCA = KEYS.create("petrified_yucca", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PETRIFIED_YUCCA.key()), List.of()));
	public static final PlacedFeatureKey RED_PETRIFIED_YUCCA = KEYS.create("red_petrified_yucca", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.RED_PETRIFIED_YUCCA.key()), List.of()));
	public static final PlacedFeatureKey ASPEN_BEES_0002 = KEYS.create("aspen_bees_0002", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.ASPEN_BEES_0002.key()), List.of()));
	public static final PlacedFeatureKey ASPEN_WITH_VINES = KEYS.create("aspen_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.ASPEN_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey GREEN_ASPEN_BEES_0002 = KEYS.create("green_aspen_bees_0002", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GREEN_ASPEN_BEES_0002.key()), List.of()));
	public static final PlacedFeatureKey GREEN_ASPEN_WITH_VINES = KEYS.create("green_aspen_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GREEN_ASPEN_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey LAUREL = KEYS.create("laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey LAUREL_WITH_VINES = KEYS.create("laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey LARGE_LAUREL = KEYS.create("large_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LARGE_LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey LARGE_LAUREL_WITH_VINES = KEYS.create("large_laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LARGE_LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey GIANT_LAUREL = KEYS.create("giant_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GIANT_LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey GIANT_LAUREL_WITH_VINES = KEYS.create("giant_laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GIANT_LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey DRY_LAUREL = KEYS.create("dry_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DRY_LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey DRY_LAUREL_WITH_VINES = KEYS.create("dry_laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DRY_LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey LARGE_DRY_LAUREL = KEYS.create("large_dry_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LARGE_DRY_LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey LARGE_DRY_LAUREL_WITH_VINES = KEYS.create("large_dry_laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.LARGE_DRY_LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey GIANT_DRY_LAUREL = KEYS.create("giant_dry_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GIANT_DRY_LAUREL_ORANGES_0005.key()), List.of()));
	public static final PlacedFeatureKey GIANT_DRY_LAUREL_WITH_VINES = KEYS.create("giant_dry_laurel_with_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GIANT_DRY_LAUREL_WITH_VINES.key()), List.of()));
	public static final PlacedFeatureKey KOUSA = KEYS.create("kousa", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.KOUSA.key()), List.of()));
	public static final PlacedFeatureKey GRIMWOOD = KEYS.create("grimwood", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.GRIMWOOD.key()), List.of()));
	public static final PlacedFeatureKey DEAD_GRIMWOOD = KEYS.create("dead_grimwood", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DEAD_GRIMWOOD.key()), List.of()));
	public static final PlacedFeatureKey DEAD_CURRANT = KEYS.create("dead_currant", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DEAD_CURRANT.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(10, 0.2F, 15))));

	public static final PlacedFeatureKey OAK_BUSH = KEYS.create("oak_bush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.OAK_BUSH.key()), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING))));
	public static final PlacedFeatureKey DARK_OAK_BUSH = KEYS.create("dark_oak_bush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DARK_OAK_BUSH.key()), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DARK_OAK_SAPLING))));
	public static final PlacedFeatureKey MORADO_BUSH = KEYS.create("morado_bush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.MORADO_BUSH.key()), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING))));
	public static final PlacedFeatureKey MORADO_BUSH_SAND = KEYS.create("morado_bush_sand", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.MORADO_BUSH.key()), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DEAD_BUSH))));
	public static final PlacedFeatureKey MORADO_BUSH_SAND_NO_FLOWERS = KEYS.create("morado_bush_sand_no_flowers", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.MORADO_BUSH_NO_FLOWERS.key()), List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DEAD_BUSH))));
	public static final PlacedFeatureKey DRY_LAUREL_BUSH = KEYS.create("dry_laurel_bush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DRY_LAUREL_BUSH.key()), List.of()));

	// Rainforest

	public static final PlacedFeatureKey TREES_RAINFOREST = KEYS.create("trees_rainforest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_RAINFOREST.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(30, 0.1F, 1))));
	public static final PlacedFeatureKey TREES_SPARSE_RAINFOREST = KEYS.create("trees_sparse_rainforest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_RAINFOREST.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 30))));
	public static final PlacedFeatureKey TREES_RAINFOREST_BASIN = KEYS.create("trees_rainforest_basin", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_RAINFOREST.key()), waterTreePlacement(PlacementUtils.countExtra(50, 0.1F, 1))));
	public static final PlacedFeatureKey TREES_SPARSE_RAINFOREST_BASIN = KEYS.create("trees_sparse_rainforest_basin", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_RAINFOREST.key()), waterTreePlacement(PlacementUtils.countExtra(3, 0.1F, 5))));

	public static final PlacedFeatureKey BUSHES_RAINFOREST = KEYS.create("bushes_rainforest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.BUSHES_RAINFOREST.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(12, 0.1F, 1))));
	public static final PlacedFeatureKey BUSHES_SPARSE_RAINFOREST = KEYS.create("bushes_sparse_rainforest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.BUSHES_RAINFOREST.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1F, 3))));

	public static final PlacedFeatureKey PODZOL = KEYS.create("podzol", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PODZOL.key()), List.of(NoiseBasedCountPlacement.of(160, 80.0D, 0.3D), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey PASSION_VINES = KEYS.create("passion_vines", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PASSION_VINES.key()), List.of(CountPlacement.of(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(192)), BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_WATER_HYACINTH = KEYS.create("patch_water_hyacinth", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_WATER_HYACINTH.key()), List.of(RarityFilter.onAverageOnceEvery(24), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_WATER_HYACINTH_SPARSE = KEYS.create("patch_water_hyacinth_sparse", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_WATER_HYACINTH.key()), List.of(RarityFilter.onAverageOnceEvery(48), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_WATERLILY_RAINFOREST = KEYS.create("patch_waterlily_rainforest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_WATERLILY.key()), VegetationPlacements.worldSurfaceSquaredWithCount(1)));
	public static final PlacedFeatureKey PATCH_WATERLILY_RAINFOREST_BASIN = KEYS.create("patch_waterlily_rainforest_basin", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_WATERLILY.key()), VegetationPlacements.worldSurfaceSquaredWithCount(4)));

	public static final PlacedFeatureKey WARM_MONKEY_BRUSH = KEYS.create("warm_monkey_brush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.WARM_MONKEY_BRUSH.key()), List.of()));
	public static final PlacedFeatureKey HOT_MONKEY_BRUSH = KEYS.create("hot_monkey_brush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.HOT_MONKEY_BRUSH.key()), List.of()));
	public static final PlacedFeatureKey SCALDING_MONKEY_BRUSH = KEYS.create("scalding_monkey_brush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SCALDING_MONKEY_BRUSH.key()), List.of()));
	public static final PlacedFeatureKey MONKEY_BRUSH = KEYS.create("monkey_brush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.MONKEY_BRUSH.key()), List.of(RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	public static final PlacedFeatureKey OCEAN_FLOOR_RAISER = KEYS.create("ocean_floor_raiser", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.OCEAN_FLOOR_RAISER.key()), List.of(InSquareCenterPlacement.INSTANCE, PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome())));

	// Dunes

	public static final PlacedFeatureKey TREES_DUNES = KEYS.create("trees_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1))));
	public static final PlacedFeatureKey TREES_FLOURISHING_DUNES = KEYS.create("trees_flourishing_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_FLOURISHING_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.05F, 1))));
	public static final PlacedFeatureKey TREES_ROCKY_DUNES = KEYS.create("trees_rocky_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 1))));
	public static final PlacedFeatureKey TREES_PETRIFIED_DUNES = KEYS.create("trees_petrified_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_PETRIFIED_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5F, 2))));
	public static final PlacedFeatureKey FLOURISHING_DUNES_YUCCA_TREES = KEYS.create("flourishing_dunes_yucca_trees", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.YUCCA_BEES_005_WITH_FLOWERS.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1))));

	public static final PlacedFeatureKey WOODED_BADLANDS_YUCCA_TREES = KEYS.create("badlands_yucca_trees", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1), Blocks.OAK_SAPLING)));
	public static final PlacedFeatureKey DESERT_YUCCA_TREES = KEYS.create("desert_yucca_trees", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.005F, 1))));
	public static final PlacedFeatureKey WINDSWEPT_SAVANNA_YUCCA_TREES = KEYS.create("windswept_savanna_yucca_trees", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_DUNES.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.125F, 1))));

	public static final PlacedFeatureKey DUNE_ROCK = KEYS.create("dune_rock", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DUNE_ROCK.key()), List.of(CountPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey DUNE_ROCK_EXTRA = KEYS.create("dune_rock_extra", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DUNE_ROCK.key()), List.of(CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey DUNE_ROCK_MANY = KEYS.create("dune_rock_many", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DUNE_ROCK.key()), List.of(CountPlacement.of(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));

	public static final PlacedFeatureKey PATCH_BARREL_CACTUS_DUNES = KEYS.create("patch_barrel_cactus_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS.key()), List.of(PlacementUtils.countExtra(0, 0.05F, 2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_BARREL_CACTUS_ROCKY_DUNES = KEYS.create("patch_barrel_cactus_rocky_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS.key()), List.of(PlacementUtils.countExtra(0, 0.025F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_BARREL_CACTUS_FLOURISHING_DUNES = KEYS.create("patch_barrel_cactus_flourishing_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS.key()), List.of(PlacementUtils.countExtra(0, 0.5F, 3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_BARREL_CACTUS_SPINY_THICKET = KEYS.create("patch_barrel_cactus_spiny_thicket", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS.key()), List.of(PlacementUtils.countExtra(0, 0.5F, 4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_BARREL_CACTUS_SCRUBLAND = KEYS.create("patch_barrel_cactus_scrubland", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS.key()), List.of(PlacementUtils.countExtra(0, 0.1F, 2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_MELON_DUNES = KEYS.create("patch_melon_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_MELON_DUNES.key()), List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	public static final PlacedFeatureKey PATCH_DUNE_GRASS = KEYS.create("patch_dune_grass", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_DUNE_GRASS.key()), List.of(PlacementUtils.countExtra(1, 0.05F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_ARID_SPROUTS = KEYS.create("patch_arid_sprouts", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_ARID_SPROUTS.key()), VegetationPlacements.worldSurfaceSquaredWithCount(2)));
	public static final PlacedFeatureKey FLOWER_FLOURISHING_DUNES = KEYS.create("flower_flourishing_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.FLOWER_FLOURISHING_DUNES.key()), List.of(RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_YUCCA_FLOWER = KEYS.create("patch_yucca_flower", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_YUCCA_FLOWER.key()), List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_YUCCA_FLOWER_EXTRA = KEYS.create("patch_yucca_flower_extra", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_YUCCA_FLOWER.key()), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_SHORT_ALOE_VERA = KEYS.create("patch_short_aloe_vera", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_SHORT_ALOE_VERA.key()), List.of()));
	public static final PlacedFeatureKey PATCH_TALL_ALOE_VERA = KEYS.create("patch_tall_aloe_vera", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_TALL_ALOE_VERA.key()), List.of()));
	public static final PlacedFeatureKey PATCH_ALOE_VERA = KEYS.create("patch_aloe_vera", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_ALOE_VERA.key()), List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_ALOE_VERA_EXTRA = KEYS.create("patch_aloe_vera_extra", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_ALOE_VERA.key()), List.of(RarityFilter.onAverageOnceEvery(8), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	public static final PlacedFeatureKey FOSSIL_DUNES = KEYS.create("fossil_dunes", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SURFACE_FOSSIL.key()), List.of(RarityFilter.onAverageOnceEvery(24), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(256)), BiomeFilter.biome())));

	public static final PlacedFeatureKey SUSPICIOUS_ARID_SAND = KEYS.create("suspicious_arid_sand", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SUSPICIOUS_ARID_SAND.key()), List.of(PlacementUtils.HEIGHTMAP)));

	// Aspen Parkland

	public static final PlacedFeatureKey CRUSTOSE = KEYS.create("crustose", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.CRUSTOSE.key()), List.of(CountPlacement.of(128), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey FALLEN_CRUSTOSE_LOG = KEYS.create("fallen_crustose_log", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.FALLEN_CRUSTOSE_LOG.key()), List.of(CountPlacement.of(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey SINGLE_AGAVE = KEYS.create("single_agave", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SINGLE_AGAVE.key()), List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_AGAVE_LARGE = KEYS.create("patch_agave_large", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_AGAVE_LARGE.key()), List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_AGAVE_WOODED_BADLANDS = KEYS.create("patch_agave_wooded_badlands", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_AGAVE_LARGE.key()), List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_GOLDEN_GROWTHS = KEYS.create("patch_golden_growths", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_GOLDEN_GROWTHS.key()), VegetationPlacements.worldSurfaceSquaredWithCount(4)));
	public static final PlacedFeatureKey TREES_ASPEN_PARKLAND = KEYS.create("trees_aspen_parkland", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_ASPEN_PARKLAND.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(12, 0.1F, 1))));

	// Laurel Forest

	public static final PlacedFeatureKey TREES_LAUREL_FOREST = KEYS.create("trees_laurel_forest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(8, 0.1F, 1))));
	public static final PlacedFeatureKey TREES_LAUREL_FOREST_LARGE = KEYS.create("trees_laurel_forest_large", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST_LARGE.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1F, 1))));
	public static final PlacedFeatureKey TREES_LAUREL_FOREST_GIANT = KEYS.create("trees_laurel_forest_giant", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST_GIANT.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.5F, 1))));
	public static final PlacedFeatureKey OAKS_LAUREL = KEYS.create("oaks_laurel", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.OAKS_LAUREL.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(18, 0.1F, 1))));
	public static final PlacedFeatureKey COARSE_DIRT = KEYS.create("coarse_dirt", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.COARSE_DIRT.key()), List.of(CountPlacement.of(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey COARSE_DIRT_LAUREL_FOREST = KEYS.create("coarse_dirt_laurel_forest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.COARSE_DIRT.key()), List.of(CountPlacement.of(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_GRASS_LAUREL_FOREST = KEYS.create("patch_grass_laurel_forest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_GRASS_LAUREL_FOREST.key()), List.of(CountPlacement.of(32), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_DEAD_BUSH_LAUREL_FOREST = KEYS.create("patch_dead_bush_laurel_forest", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_DEAD_BUSH.key()), VegetationPlacements.worldSurfaceSquaredWithCount(8)));

	// Kousa Jungle

	public static final PlacedFeatureKey SNOWY_BAMBOO = KEYS.create("snowy_bamboo", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SNOWY_BAMBOO.key()), List.of(NoiseBasedCountPlacement.of(120, 2.0D, 0.0D), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey TREES_KOUSA_JUNGLE = KEYS.create("trees_kousa_jungle", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_KOUSA_JUNGLE.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(20, 0.1F, 3))));
	public static final PlacedFeatureKey CURRANT = KEYS.create("currant", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.CURRANT.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025F, 8))));
	public static final PlacedFeatureKey PATCH_LARGE_FERN_KOUSA = KEYS.create("patch_large_fern_kousa", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_LARGE_FERN.key()), List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey BIRCH_BUSH = KEYS.create("birch_bush", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.BIRCH_BUSH.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(5, 0.1F, 1), Blocks.BIRCH_SAPLING)));

	// Spiny Thicket

	public static final PlacedFeatureKey TREES_SPINY_THICKET = KEYS.create("trees_spiny_thicket", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_SPINY_THICKET.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(8, 0.1F, 5))));
	public static final PlacedFeatureKey SINGLE_YUCCA_FLOWER = KEYS.create("single_yucca_flower", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.SINGLE_YUCCA_FLOWER.key()), List.of(CountPlacement.of(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_CACTUS_SCRUBLAND = KEYS.create("patch_cactus_scrubland", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_CACTUS.key()), List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_CACTUS_SPINY_THICKET = KEYS.create("patch_cactus_spiny_thicket", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_CACTUS_TALL.key()), List.of(CountPlacement.of(9), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_CACTUS_SPINIER_THICKET = KEYS.create("patch_cactus_spinier_thicket", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_CACTUS_VERY_TALL.key()), List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	// Scrubland

	public static final PlacedFeatureKey TREES_SCRUBLAND = KEYS.create("trees_scrubland", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_SCRUBLAND.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.25F, 2))));
	public static final PlacedFeatureKey TREES_SCRUBLAND_SNOWY = KEYS.create("trees_scrubland_snowy", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_SCRUBLAND_SNOWY.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.25F, 2))));
	public static final PlacedFeatureKey FLOWER_SCRUBLAND = KEYS.create("flower_scrubland", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.FLOWER_SCRUBLAND.key()), List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey FLOWER_SCRUBLAND_RARE = KEYS.create("flower_scrubland_rare", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.FLOWER_SCRUBLAND.key()), List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));
	public static final PlacedFeatureKey PATCH_ARID_SPROUTS_RARE = KEYS.create("patch_arid_sprouts_rare", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.PATCH_ARID_SPROUTS.key()), List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));
	public static final PlacedFeatureKey DRAGON_ROOTS = KEYS.create("dragon_roots", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.DRAGON_ROOTS.key()), List.of(RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	// Grimwoods

	public static final PlacedFeatureKey TREES_GRIMWOODS = KEYS.create("trees_grimwoods", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.TREES_GRIMWOODS.key()), VegetationPlacements.treePlacement(PlacementUtils.countExtra(40, 0.1F, 3))));
	public static final PlacedFeatureKey OMINOUS_BLOCK = KEYS.create("ominous_block", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.OMINOUS_BLOCK.key()), List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	// Hot Springs

	public static final PlacedFeatureKey HOT_SPRINGS_ROCK = KEYS.create("hot_springs_rock", (context, configuredFeatures) -> new PlacedFeature(configuredFeatures.getOrThrow(AtmosphericConfiguredFeatures.HOT_SPRINGS_ROCK.key()), List.of(BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), Blocks.GRASS_BLOCK)), CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

	public static void bootstrap(BootstrapContext<PlacedFeature> context) {
		KEYS.bootstrap(context);
	}

	private static ImmutableList<PlacementModifier> waterTreePlacement(PlacementModifier modifier) {
		return ImmutableList.<PlacementModifier>builder().add(modifier).add(InSquarePlacement.spread()).add(SurfaceWaterDepthFilter.forMaxDepth(10)).add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR).add(BiomeFilter.biome()).build();
	}

	public record PlacedFeatureKey(ResourceKey<PlacedFeature> key, Function<BootstrapContext<PlacedFeature>, PlacedFeature> factory) {

		public void register(BootstrapContext<PlacedFeature> context) {
			context.register(this.key, this.factory.apply(context));
		}

		public static final class Registry {
			private final String namespace;
			private final Map<ResourceKey<PlacedFeature>, PlacedFeatureKey> keys = new LinkedHashMap<>();

			public Registry(String namespace) {
				this.namespace = namespace;
			}

			public synchronized PlacedFeatureKey create(String name, Function<BootstrapContext<PlacedFeature>, PlacedFeature> factory) {
				return this.add(new PlacedFeatureKey(this.createKey(name), factory));
			}

			public synchronized PlacedFeatureKey create(String name, BiFunction<BootstrapContext<PlacedFeature>, HolderGetter<ConfiguredFeature<?, ?>>, PlacedFeature> factory) {
				return this.create(name, context -> factory.apply(context, context.lookup(Registries.CONFIGURED_FEATURE)));
			}

			private PlacedFeatureKey add(PlacedFeatureKey key) {
				if (this.keys.putIfAbsent(key.key(), key) != null) {
					throw new IllegalArgumentException("Duplicate placed feature key: " + key.key().location());
				}
				return key;
			}

			private ResourceKey<PlacedFeature> createKey(String name) {
				return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(this.namespace, name));
			}

			public void bootstrap(BootstrapContext<PlacedFeature> context) {
				List<PlacedFeatureKey> keys;
				synchronized (this) {
					keys = List.copyOf(this.keys.values());
				}
				keys.forEach(key -> key.register(context));
			}
		}
	}
}
