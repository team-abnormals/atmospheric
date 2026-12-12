package com.teamabnormals.atmospheric.core.registry.datapack;

import com.google.common.collect.ImmutableList;
import com.teamabnormals.atmospheric.common.levelgen.placement.InSquareCenterPlacement;
import com.teamabnormals.atmospheric.core.Atmospheric;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class AtmosphericPlacedFeatures {
	public static final ResourceKey<PlacedFeature> ROSEWOOD_BEES_0002 = createKey("rosewood_bees_0002");
	public static final ResourceKey<PlacedFeature> MORADO_BEES_0002 = createKey("morado_bees_0002");
	public static final ResourceKey<PlacedFeature> YUCCA = createKey("yucca");
	public static final ResourceKey<PlacedFeature> YUCCA_WITH_FLOWERS = createKey("yucca_with_flowers");
	public static final ResourceKey<PlacedFeature> BABY_YUCCA = createKey("baby_yucca");
	public static final ResourceKey<PlacedFeature> BABY_YUCCA_WITH_FLOWERS = createKey("baby_yucca_with_flowers");
	public static final ResourceKey<PlacedFeature> PETRIFIED_YUCCA = createKey("petrified_yucca");
	public static final ResourceKey<PlacedFeature> RED_PETRIFIED_YUCCA = createKey("red_petrified_yucca");
	public static final ResourceKey<PlacedFeature> ASPEN_BEES_0002 = createKey("aspen_bees_0002");
	public static final ResourceKey<PlacedFeature> ASPEN_WITH_VINES = createKey("aspen_with_vines");
	public static final ResourceKey<PlacedFeature> GREEN_ASPEN_BEES_0002 = createKey("green_aspen_bees_0002");
	public static final ResourceKey<PlacedFeature> GREEN_ASPEN_WITH_VINES = createKey("green_aspen_with_vines");
	public static final ResourceKey<PlacedFeature> LAUREL = createKey("laurel");
	public static final ResourceKey<PlacedFeature> LAUREL_WITH_VINES = createKey("laurel_with_vines");
	public static final ResourceKey<PlacedFeature> LARGE_LAUREL = createKey("large_laurel");
	public static final ResourceKey<PlacedFeature> LARGE_LAUREL_WITH_VINES = createKey("large_laurel_with_vines");
	public static final ResourceKey<PlacedFeature> GIANT_LAUREL = createKey("giant_laurel");
	public static final ResourceKey<PlacedFeature> GIANT_LAUREL_WITH_VINES = createKey("giant_laurel_with_vines");
	public static final ResourceKey<PlacedFeature> DRY_LAUREL = createKey("dry_laurel");
	public static final ResourceKey<PlacedFeature> DRY_LAUREL_WITH_VINES = createKey("dry_laurel_with_vines");
	public static final ResourceKey<PlacedFeature> LARGE_DRY_LAUREL = createKey("large_dry_laurel");
	public static final ResourceKey<PlacedFeature> LARGE_DRY_LAUREL_WITH_VINES = createKey("large_dry_laurel_with_vines");
	public static final ResourceKey<PlacedFeature> GIANT_DRY_LAUREL = createKey("giant_dry_laurel");
	public static final ResourceKey<PlacedFeature> GIANT_DRY_LAUREL_WITH_VINES = createKey("giant_dry_laurel_with_vines");
	public static final ResourceKey<PlacedFeature> KOUSA = createKey("kousa");
	public static final ResourceKey<PlacedFeature> GRIMWOOD = createKey("grimwood");
	public static final ResourceKey<PlacedFeature> DEAD_GRIMWOOD = createKey("dead_grimwood");
	public static final ResourceKey<PlacedFeature> DEAD_CURRANT = createKey("dead_currant");

	public static final ResourceKey<PlacedFeature> OAK_BUSH = createKey("oak_bush");
	public static final ResourceKey<PlacedFeature> DARK_OAK_BUSH = createKey("dark_oak_bush");
	public static final ResourceKey<PlacedFeature> MORADO_BUSH = createKey("morado_bush");
	public static final ResourceKey<PlacedFeature> MORADO_BUSH_SAND = createKey("morado_bush_sand");
	public static final ResourceKey<PlacedFeature> MORADO_BUSH_SAND_NO_FLOWERS = createKey("morado_bush_sand_no_flowers");
	public static final ResourceKey<PlacedFeature> DRY_LAUREL_BUSH = createKey("dry_laurel_bush");

	// Rainforest

	public static final ResourceKey<PlacedFeature> TREES_RAINFOREST = createKey("trees_rainforest");
	public static final ResourceKey<PlacedFeature> TREES_SPARSE_RAINFOREST = createKey("trees_sparse_rainforest");
	public static final ResourceKey<PlacedFeature> TREES_RAINFOREST_BASIN = createKey("trees_rainforest_basin");
	public static final ResourceKey<PlacedFeature> TREES_SPARSE_RAINFOREST_BASIN = createKey("trees_sparse_rainforest_basin");

	public static final ResourceKey<PlacedFeature> BUSHES_RAINFOREST = createKey("bushes_rainforest");
	public static final ResourceKey<PlacedFeature> BUSHES_SPARSE_RAINFOREST = createKey("bushes_sparse_rainforest");

	public static final ResourceKey<PlacedFeature> PODZOL = createKey("podzol");
	public static final ResourceKey<PlacedFeature> PASSION_VINES = createKey("passion_vines");
	public static final ResourceKey<PlacedFeature> PATCH_WATER_HYACINTH = createKey("patch_water_hyacinth");
	public static final ResourceKey<PlacedFeature> PATCH_WATER_HYACINTH_SPARSE = createKey("patch_water_hyacinth_sparse");
	public static final ResourceKey<PlacedFeature> PATCH_WATERLILY_RAINFOREST = createKey("patch_waterlily_rainforest");
	public static final ResourceKey<PlacedFeature> PATCH_WATERLILY_RAINFOREST_BASIN = createKey("patch_waterlily_rainforest_basin");

	public static final ResourceKey<PlacedFeature> WARM_MONKEY_BRUSH = createKey("warm_monkey_brush");
	public static final ResourceKey<PlacedFeature> HOT_MONKEY_BRUSH = createKey("hot_monkey_brush");
	public static final ResourceKey<PlacedFeature> SCALDING_MONKEY_BRUSH = createKey("scalding_monkey_brush");
	public static final ResourceKey<PlacedFeature> MONKEY_BRUSH = createKey("monkey_brush");

	public static final ResourceKey<PlacedFeature> OCEAN_FLOOR_RAISER = createKey("ocean_floor_raiser");

	// Dunes

	public static final ResourceKey<PlacedFeature> TREES_DUNES = createKey("trees_dunes");
	public static final ResourceKey<PlacedFeature> TREES_FLOURISHING_DUNES = createKey("trees_flourishing_dunes");
	public static final ResourceKey<PlacedFeature> TREES_ROCKY_DUNES = createKey("trees_rocky_dunes");
	public static final ResourceKey<PlacedFeature> TREES_PETRIFIED_DUNES = createKey("trees_petrified_dunes");
	public static final ResourceKey<PlacedFeature> FLOURISHING_DUNES_YUCCA_TREES = createKey("flourishing_dunes_yucca_trees");

	public static final ResourceKey<PlacedFeature> WOODED_BADLANDS_YUCCA_TREES = createKey("badlands_yucca_trees");
	public static final ResourceKey<PlacedFeature> DESERT_YUCCA_TREES = createKey("desert_yucca_trees");
	public static final ResourceKey<PlacedFeature> WINDSWEPT_SAVANNA_YUCCA_TREES = createKey("windswept_savanna_yucca_trees");

	public static final ResourceKey<PlacedFeature> DUNE_ROCK = createKey("dune_rock");
	public static final ResourceKey<PlacedFeature> DUNE_ROCK_EXTRA = createKey("dune_rock_extra");
	public static final ResourceKey<PlacedFeature> DUNE_ROCK_MANY = createKey("dune_rock_many");

	public static final ResourceKey<PlacedFeature> PATCH_BARREL_CACTUS_DUNES = createKey("patch_barrel_cactus_dunes");
	public static final ResourceKey<PlacedFeature> PATCH_BARREL_CACTUS_ROCKY_DUNES = createKey("patch_barrel_cactus_rocky_dunes");
	public static final ResourceKey<PlacedFeature> PATCH_BARREL_CACTUS_FLOURISHING_DUNES = createKey("patch_barrel_cactus_flourishing_dunes");
	public static final ResourceKey<PlacedFeature> PATCH_BARREL_CACTUS_SPINY_THICKET = createKey("patch_barrel_cactus_spiny_thicket");
	public static final ResourceKey<PlacedFeature> PATCH_BARREL_CACTUS_SCRUBLAND = createKey("patch_barrel_cactus_scrubland");
	public static final ResourceKey<PlacedFeature> PATCH_MELON_DUNES = createKey("patch_melon_dunes");

	public static final ResourceKey<PlacedFeature> PATCH_DUNE_GRASS = createKey("patch_dune_grass");
	public static final ResourceKey<PlacedFeature> PATCH_ARID_SPROUTS = createKey("patch_arid_sprouts");
	public static final ResourceKey<PlacedFeature> FLOWER_FLOURISHING_DUNES = createKey("flower_flourishing_dunes");
	public static final ResourceKey<PlacedFeature> PATCH_YUCCA_FLOWER = createKey("patch_yucca_flower");
	public static final ResourceKey<PlacedFeature> PATCH_YUCCA_FLOWER_EXTRA = createKey("patch_yucca_flower_extra");
	public static final ResourceKey<PlacedFeature> PATCH_SHORT_ALOE_VERA = createKey("patch_short_aloe_vera");
	public static final ResourceKey<PlacedFeature> PATCH_TALL_ALOE_VERA = createKey("patch_tall_aloe_vera");
	public static final ResourceKey<PlacedFeature> PATCH_ALOE_VERA = createKey("patch_aloe_vera");
	public static final ResourceKey<PlacedFeature> PATCH_ALOE_VERA_EXTRA = createKey("patch_aloe_vera_extra");

	public static final ResourceKey<PlacedFeature> FOSSIL_DUNES = createKey("fossil_dunes");

	public static final ResourceKey<PlacedFeature> SUSPICIOUS_ARID_SAND = createKey("suspicious_arid_sand");

	// Aspen Parkland

	public static final ResourceKey<PlacedFeature> CRUSTOSE = createKey("crustose");
	public static final ResourceKey<PlacedFeature> FALLEN_CRUSTOSE_LOG = createKey("fallen_crustose_log");
	public static final ResourceKey<PlacedFeature> SINGLE_AGAVE = createKey("single_agave");
	public static final ResourceKey<PlacedFeature> PATCH_AGAVE_LARGE = createKey("patch_agave_large");
	public static final ResourceKey<PlacedFeature> PATCH_AGAVE_WOODED_BADLANDS = createKey("patch_agave_wooded_badlands");
	public static final ResourceKey<PlacedFeature> PATCH_GOLDEN_GROWTHS = createKey("patch_golden_growths");
	public static final ResourceKey<PlacedFeature> TREES_ASPEN_PARKLAND = createKey("trees_aspen_parkland");

	// Laurel Forest

	public static final ResourceKey<PlacedFeature> TREES_LAUREL_FOREST = createKey("trees_laurel_forest");
	public static final ResourceKey<PlacedFeature> TREES_LAUREL_FOREST_LARGE = createKey("trees_laurel_forest_large");
	public static final ResourceKey<PlacedFeature> TREES_LAUREL_FOREST_GIANT = createKey("trees_laurel_forest_giant");
	public static final ResourceKey<PlacedFeature> OAKS_LAUREL = createKey("oaks_laurel");
	public static final ResourceKey<PlacedFeature> COARSE_DIRT = createKey("coarse_dirt");
	public static final ResourceKey<PlacedFeature> COARSE_DIRT_LAUREL_FOREST = createKey("coarse_dirt_laurel_forest");
	public static final ResourceKey<PlacedFeature> PATCH_GRASS_LAUREL_FOREST = createKey("patch_grass_laurel_forest");
	public static final ResourceKey<PlacedFeature> PATCH_DEAD_BUSH_LAUREL_FOREST = createKey("patch_dead_bush_laurel_forest");
	public static final ResourceKey<PlacedFeature> LAUREL_FOREST_MOSS = createKey("laurel_forest_moss");

	// Kousa Jungle

	public static final ResourceKey<PlacedFeature> SNOWY_BAMBOO = createKey("snowy_bamboo");
	public static final ResourceKey<PlacedFeature> TREES_KOUSA_JUNGLE = createKey("trees_kousa_jungle");
	public static final ResourceKey<PlacedFeature> CURRANT = createKey("currant");
	public static final ResourceKey<PlacedFeature> PATCH_LARGE_FERN_KOUSA = createKey("patch_large_fern_kousa");
	public static final ResourceKey<PlacedFeature> BIRCH_BUSH = createKey("birch_bush");

	// Spiny Thicket

	public static final ResourceKey<PlacedFeature> TREES_SPINY_THICKET = createKey("trees_spiny_thicket");
	public static final ResourceKey<PlacedFeature> SINGLE_YUCCA_FLOWER = createKey("single_yucca_flower");
	public static final ResourceKey<PlacedFeature> PATCH_CACTUS_SCRUBLAND = createKey("patch_cactus_scrubland");
	public static final ResourceKey<PlacedFeature> PATCH_CACTUS_SPINY_THICKET = createKey("patch_cactus_spiny_thicket");
	public static final ResourceKey<PlacedFeature> PATCH_CACTUS_SPINIER_THICKET = createKey("patch_cactus_spinier_thicket");

	// Scrubland

	public static final ResourceKey<PlacedFeature> TREES_SCRUBLAND = createKey("trees_scrubland");
	public static final ResourceKey<PlacedFeature> TREES_SCRUBLAND_SNOWY = createKey("trees_scrubland_snowy");
	public static final ResourceKey<PlacedFeature> FLOWER_SCRUBLAND = createKey("flower_scrubland");
	public static final ResourceKey<PlacedFeature> FLOWER_SCRUBLAND_RARE = createKey("flower_scrubland_rare");
	public static final ResourceKey<PlacedFeature> PATCH_ARID_SPROUTS_RARE = createKey("patch_arid_sprouts_rare");
	public static final ResourceKey<PlacedFeature> DRAGON_ROOTS = createKey("dragon_roots");

	// Grimwoods

	public static final ResourceKey<PlacedFeature> TREES_GRIMWOODS = createKey("trees_grimwoods");
	public static final ResourceKey<PlacedFeature> OMINOUS_BLOCK = createKey("ominous_block");

	// Hot Springs

	public static final ResourceKey<PlacedFeature> HOT_SPRINGS_ROCK = createKey("hot_springs_rock");

	public static void bootstrap(BootstrapContext<PlacedFeature> context) {
		register(context, ROSEWOOD_BEES_0002, AtmosphericConfiguredFeatures.ROSEWOOD_BEES_0002, List.of());
		register(context, MORADO_BEES_0002, AtmosphericConfiguredFeatures.MORADO_BEES_0002, List.of());
		register(context, YUCCA, AtmosphericConfiguredFeatures.YUCCA, List.of());
		register(context, YUCCA_WITH_FLOWERS, AtmosphericConfiguredFeatures.YUCCA_WITH_FLOWERS, List.of());
		register(context, BABY_YUCCA, AtmosphericConfiguredFeatures.BABY_YUCCA, List.of());
		register(context, BABY_YUCCA_WITH_FLOWERS, AtmosphericConfiguredFeatures.BABY_YUCCA_WITH_FLOWERS, List.of());
		register(context, PETRIFIED_YUCCA, AtmosphericConfiguredFeatures.PETRIFIED_YUCCA, List.of());
		register(context, RED_PETRIFIED_YUCCA, AtmosphericConfiguredFeatures.RED_PETRIFIED_YUCCA, List.of());
		register(context, ASPEN_BEES_0002, AtmosphericConfiguredFeatures.ASPEN_BEES_0002, List.of());
		register(context, ASPEN_WITH_VINES, AtmosphericConfiguredFeatures.ASPEN_WITH_VINES, List.of());
		register(context, GREEN_ASPEN_BEES_0002, AtmosphericConfiguredFeatures.GREEN_ASPEN_BEES_0002, List.of());
		register(context, GREEN_ASPEN_WITH_VINES, AtmosphericConfiguredFeatures.GREEN_ASPEN_WITH_VINES, List.of());
		register(context, LAUREL, AtmosphericConfiguredFeatures.LAUREL_ORANGES_0005, List.of());
		register(context, LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.LAUREL_WITH_VINES, List.of());
		register(context, LARGE_LAUREL, AtmosphericConfiguredFeatures.LARGE_LAUREL_ORANGES_0005, List.of());
		register(context, LARGE_LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.LARGE_LAUREL_WITH_VINES, List.of());
		register(context, GIANT_LAUREL, AtmosphericConfiguredFeatures.GIANT_LAUREL_ORANGES_0005, List.of());
		register(context, GIANT_LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.GIANT_LAUREL_WITH_VINES, List.of());
		register(context, DRY_LAUREL, AtmosphericConfiguredFeatures.DRY_LAUREL_ORANGES_0005, List.of());
		register(context, DRY_LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.DRY_LAUREL_WITH_VINES, List.of());
		register(context, LARGE_DRY_LAUREL, AtmosphericConfiguredFeatures.LARGE_DRY_LAUREL_ORANGES_0005, List.of());
		register(context, LARGE_DRY_LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.LARGE_DRY_LAUREL_WITH_VINES, List.of());
		register(context, GIANT_DRY_LAUREL, AtmosphericConfiguredFeatures.GIANT_DRY_LAUREL_ORANGES_0005, List.of());
		register(context, GIANT_DRY_LAUREL_WITH_VINES, AtmosphericConfiguredFeatures.GIANT_DRY_LAUREL_WITH_VINES, List.of());
		register(context, KOUSA, AtmosphericConfiguredFeatures.KOUSA, List.of());
		register(context, GRIMWOOD, AtmosphericConfiguredFeatures.GRIMWOOD, List.of());
		register(context, DEAD_GRIMWOOD, AtmosphericConfiguredFeatures.DEAD_GRIMWOOD, List.of());
		register(context, DEAD_CURRANT, AtmosphericConfiguredFeatures.DEAD_CURRANT, VegetationPlacements.treePlacement(PlacementUtils.countExtra(10, 0.2F, 15)));

		register(context, OAK_BUSH, AtmosphericConfiguredFeatures.OAK_BUSH, List.of(PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING)));
		register(context, DARK_OAK_BUSH, AtmosphericConfiguredFeatures.DARK_OAK_BUSH, List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DARK_OAK_SAPLING)));
		register(context, MORADO_BUSH, AtmosphericConfiguredFeatures.MORADO_BUSH, List.of(PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING)));
		register(context, MORADO_BUSH_SAND, AtmosphericConfiguredFeatures.MORADO_BUSH, List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DEAD_BUSH)));
		register(context, MORADO_BUSH_SAND_NO_FLOWERS, AtmosphericConfiguredFeatures.MORADO_BUSH_NO_FLOWERS, List.of(PlacementUtils.filteredByBlockSurvival(Blocks.DEAD_BUSH)));
		register(context, DRY_LAUREL_BUSH, AtmosphericConfiguredFeatures.DRY_LAUREL_BUSH, List.of());

		// Rainforest

		register(context, TREES_RAINFOREST, AtmosphericConfiguredFeatures.TREES_RAINFOREST, VegetationPlacements.treePlacement(PlacementUtils.countExtra(30, 0.1F, 1)));
		register(context, TREES_SPARSE_RAINFOREST, AtmosphericConfiguredFeatures.TREES_RAINFOREST, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 30)));
		register(context, TREES_RAINFOREST_BASIN, AtmosphericConfiguredFeatures.TREES_RAINFOREST, waterTreePlacement(PlacementUtils.countExtra(50, 0.1F, 1)));
		register(context, TREES_SPARSE_RAINFOREST_BASIN, AtmosphericConfiguredFeatures.TREES_RAINFOREST, waterTreePlacement(PlacementUtils.countExtra(3, 0.1F, 5)));

		register(context, BUSHES_RAINFOREST, AtmosphericConfiguredFeatures.BUSHES_RAINFOREST, VegetationPlacements.treePlacement(PlacementUtils.countExtra(12, 0.1F, 1)));
		register(context, BUSHES_SPARSE_RAINFOREST, AtmosphericConfiguredFeatures.BUSHES_RAINFOREST, VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1F, 3)));

		register(context, PODZOL, AtmosphericConfiguredFeatures.PODZOL, List.of(NoiseBasedCountPlacement.of(160, 80.0D, 0.3D), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, PASSION_VINES, AtmosphericConfiguredFeatures.PASSION_VINES, List.of(CountPlacement.of(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(192)), BiomeFilter.biome()));
		register(context, PATCH_WATER_HYACINTH, AtmosphericConfiguredFeatures.PATCH_WATER_HYACINTH, List.of(RarityFilter.onAverageOnceEvery(24), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, PATCH_WATER_HYACINTH_SPARSE, AtmosphericConfiguredFeatures.PATCH_WATER_HYACINTH, List.of(RarityFilter.onAverageOnceEvery(48), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, PATCH_WATERLILY_RAINFOREST, AtmosphericConfiguredFeatures.PATCH_WATERLILY, VegetationPlacements.worldSurfaceSquaredWithCount(1));
		register(context, PATCH_WATERLILY_RAINFOREST_BASIN, AtmosphericConfiguredFeatures.PATCH_WATERLILY, VegetationPlacements.worldSurfaceSquaredWithCount(4));

		register(context, WARM_MONKEY_BRUSH, AtmosphericConfiguredFeatures.WARM_MONKEY_BRUSH, List.of());
		register(context, HOT_MONKEY_BRUSH, AtmosphericConfiguredFeatures.HOT_MONKEY_BRUSH, List.of());
		register(context, SCALDING_MONKEY_BRUSH, AtmosphericConfiguredFeatures.SCALDING_MONKEY_BRUSH, List.of());
		register(context, MONKEY_BRUSH, AtmosphericConfiguredFeatures.MONKEY_BRUSH, List.of(RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		register(context, OCEAN_FLOOR_RAISER, AtmosphericConfiguredFeatures.OCEAN_FLOOR_RAISER, List.of(InSquareCenterPlacement.INSTANCE, PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome()));

		// Dunes

		register(context, TREES_DUNES, AtmosphericConfiguredFeatures.TREES_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1)));
		register(context, TREES_FLOURISHING_DUNES, AtmosphericConfiguredFeatures.TREES_FLOURISHING_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.05F, 1)));
		register(context, TREES_ROCKY_DUNES, AtmosphericConfiguredFeatures.TREES_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 1)));
		register(context, TREES_PETRIFIED_DUNES, AtmosphericConfiguredFeatures.TREES_PETRIFIED_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5F, 2)));
		register(context, FLOURISHING_DUNES_YUCCA_TREES, AtmosphericConfiguredFeatures.YUCCA_BEES_005_WITH_FLOWERS, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1)));

		register(context, WOODED_BADLANDS_YUCCA_TREES, AtmosphericConfiguredFeatures.TREES_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25F, 1), Blocks.OAK_SAPLING));
		register(context, DESERT_YUCCA_TREES, AtmosphericConfiguredFeatures.TREES_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.005F, 1)));
		register(context, WINDSWEPT_SAVANNA_YUCCA_TREES, AtmosphericConfiguredFeatures.TREES_DUNES, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.125F, 1)));

		register(context, DUNE_ROCK, AtmosphericConfiguredFeatures.DUNE_ROCK, List.of(CountPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, DUNE_ROCK_EXTRA, AtmosphericConfiguredFeatures.DUNE_ROCK, List.of(CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, DUNE_ROCK_MANY, AtmosphericConfiguredFeatures.DUNE_ROCK, List.of(CountPlacement.of(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

		register(context, PATCH_BARREL_CACTUS_DUNES, AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS, List.of(PlacementUtils.countExtra(0, 0.05F, 2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_BARREL_CACTUS_ROCKY_DUNES, AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS, List.of(PlacementUtils.countExtra(0, 0.025F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_BARREL_CACTUS_FLOURISHING_DUNES, AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS, List.of(PlacementUtils.countExtra(0, 0.5F, 3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_BARREL_CACTUS_SPINY_THICKET, AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS, List.of(PlacementUtils.countExtra(0, 0.5F, 4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_BARREL_CACTUS_SCRUBLAND, AtmosphericConfiguredFeatures.PATCH_BARREL_CACTUS, List.of(PlacementUtils.countExtra(0, 0.1F, 2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_MELON_DUNES, AtmosphericConfiguredFeatures.PATCH_MELON_DUNES, List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		register(context, PATCH_DUNE_GRASS, AtmosphericConfiguredFeatures.PATCH_DUNE_GRASS, List.of(PlacementUtils.countExtra(1, 0.05F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_ARID_SPROUTS, AtmosphericConfiguredFeatures.PATCH_ARID_SPROUTS, VegetationPlacements.worldSurfaceSquaredWithCount(2));
		register(context, FLOWER_FLOURISHING_DUNES, AtmosphericConfiguredFeatures.FLOWER_FLOURISHING_DUNES, List.of(RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_YUCCA_FLOWER, AtmosphericConfiguredFeatures.PATCH_YUCCA_FLOWER, List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_YUCCA_FLOWER_EXTRA, AtmosphericConfiguredFeatures.PATCH_YUCCA_FLOWER, List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_SHORT_ALOE_VERA, AtmosphericConfiguredFeatures.PATCH_SHORT_ALOE_VERA, List.of());
		register(context, PATCH_TALL_ALOE_VERA, AtmosphericConfiguredFeatures.PATCH_TALL_ALOE_VERA, List.of());
		register(context, PATCH_ALOE_VERA, AtmosphericConfiguredFeatures.PATCH_ALOE_VERA, List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_ALOE_VERA_EXTRA, AtmosphericConfiguredFeatures.PATCH_ALOE_VERA, List.of(RarityFilter.onAverageOnceEvery(8), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		register(context, FOSSIL_DUNES, AtmosphericConfiguredFeatures.SURFACE_FOSSIL, List.of(RarityFilter.onAverageOnceEvery(24), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(256)), BiomeFilter.biome()));

		register(context, SUSPICIOUS_ARID_SAND, AtmosphericConfiguredFeatures.SUSPICIOUS_ARID_SAND, List.of(PlacementUtils.HEIGHTMAP));

		// Aspen Parkland

		register(context, CRUSTOSE, AtmosphericConfiguredFeatures.CRUSTOSE, List.of(CountPlacement.of(128), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, FALLEN_CRUSTOSE_LOG, AtmosphericConfiguredFeatures.FALLEN_CRUSTOSE_LOG, List.of(CountPlacement.of(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, SINGLE_AGAVE, AtmosphericConfiguredFeatures.SINGLE_AGAVE, List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_AGAVE_LARGE, AtmosphericConfiguredFeatures.PATCH_AGAVE_LARGE, List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_AGAVE_WOODED_BADLANDS, AtmosphericConfiguredFeatures.PATCH_AGAVE_LARGE, List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_GOLDEN_GROWTHS, AtmosphericConfiguredFeatures.PATCH_GOLDEN_GROWTHS, VegetationPlacements.worldSurfaceSquaredWithCount(4));
		register(context, TREES_ASPEN_PARKLAND, AtmosphericConfiguredFeatures.TREES_ASPEN_PARKLAND, VegetationPlacements.treePlacement(PlacementUtils.countExtra(12, 0.1F, 1)));

		// Laurel Forest

		register(context, TREES_LAUREL_FOREST, AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST, VegetationPlacements.treePlacement(PlacementUtils.countExtra(8, 0.1F, 1)));
		register(context, TREES_LAUREL_FOREST_LARGE, AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST_LARGE, VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1F, 1)));
		register(context, TREES_LAUREL_FOREST_GIANT, AtmosphericConfiguredFeatures.TREES_LAUREL_FOREST_GIANT, VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.5F, 1)));
		register(context, OAKS_LAUREL, AtmosphericConfiguredFeatures.OAKS_LAUREL, VegetationPlacements.treePlacement(PlacementUtils.countExtra(18, 0.1F, 1)));
		register(context, COARSE_DIRT, AtmosphericConfiguredFeatures.COARSE_DIRT, List.of(CountPlacement.of(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, COARSE_DIRT_LAUREL_FOREST, AtmosphericConfiguredFeatures.COARSE_DIRT, List.of(CountPlacement.of(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, PATCH_GRASS_LAUREL_FOREST, AtmosphericConfiguredFeatures.PATCH_GRASS_LAUREL_FOREST, List.of(CountPlacement.of(32), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, PATCH_DEAD_BUSH_LAUREL_FOREST, AtmosphericConfiguredFeatures.PATCH_DEAD_BUSH, VegetationPlacements.worldSurfaceSquaredWithCount(8));
		register(context, LAUREL_FOREST_MOSS, AtmosphericConfiguredFeatures.LAUREL_FOREST_MOSS_PATCH, CountPlacement.of(16), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_PREDICATE, 12), RandomOffsetPlacement.vertical(ConstantInt.of(1)), BiomeFilter.biome());

		// Kousa Jungle

		register(context, SNOWY_BAMBOO, AtmosphericConfiguredFeatures.SNOWY_BAMBOO, List.of(NoiseBasedCountPlacement.of(120, 2.0D, 0.0D), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, TREES_KOUSA_JUNGLE, AtmosphericConfiguredFeatures.TREES_KOUSA_JUNGLE, VegetationPlacements.treePlacement(PlacementUtils.countExtra(20, 0.1F, 3)));
		register(context, CURRANT, AtmosphericConfiguredFeatures.CURRANT, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025F, 8)));
		register(context, PATCH_LARGE_FERN_KOUSA, AtmosphericConfiguredFeatures.PATCH_LARGE_FERN, List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, BIRCH_BUSH, AtmosphericConfiguredFeatures.BIRCH_BUSH, VegetationPlacements.treePlacement(PlacementUtils.countExtra(5, 0.1F, 1), Blocks.BIRCH_SAPLING));

		// Spiny Thicket

		register(context, TREES_SPINY_THICKET, AtmosphericConfiguredFeatures.TREES_SPINY_THICKET, VegetationPlacements.treePlacement(PlacementUtils.countExtra(8, 0.1F, 5)));
		register(context, SINGLE_YUCCA_FLOWER, AtmosphericConfiguredFeatures.SINGLE_YUCCA_FLOWER, List.of(CountPlacement.of(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_CACTUS_SCRUBLAND, AtmosphericConfiguredFeatures.PATCH_CACTUS, List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_CACTUS_SPINY_THICKET, AtmosphericConfiguredFeatures.PATCH_CACTUS_TALL, List.of(CountPlacement.of(9), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_CACTUS_SPINIER_THICKET, AtmosphericConfiguredFeatures.PATCH_CACTUS_VERY_TALL, List.of(RarityFilter.onAverageOnceEvery(16), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		// Scrubland

		register(context, TREES_SCRUBLAND, AtmosphericConfiguredFeatures.TREES_SCRUBLAND, VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.25F, 2)));
		register(context, TREES_SCRUBLAND_SNOWY, AtmosphericConfiguredFeatures.TREES_SCRUBLAND_SNOWY, VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.25F, 2)));
		register(context, FLOWER_SCRUBLAND, AtmosphericConfiguredFeatures.FLOWER_SCRUBLAND, List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, FLOWER_SCRUBLAND_RARE, AtmosphericConfiguredFeatures.FLOWER_SCRUBLAND, List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
		register(context, PATCH_ARID_SPROUTS_RARE, AtmosphericConfiguredFeatures.PATCH_ARID_SPROUTS, List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
		register(context, DRAGON_ROOTS, AtmosphericConfiguredFeatures.DRAGON_ROOTS, List.of(RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		// Grimwoods

		register(context, TREES_GRIMWOODS, AtmosphericConfiguredFeatures.TREES_GRIMWOODS, VegetationPlacements.treePlacement(PlacementUtils.countExtra(40, 0.1F, 3)));
		register(context, OMINOUS_BLOCK, AtmosphericConfiguredFeatures.OMINOUS_BLOCK, List.of(RarityFilter.onAverageOnceEvery(64), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

		// Hot Springs

		register(context, HOT_SPRINGS_ROCK, AtmosphericConfiguredFeatures.HOT_SPRINGS_ROCK, List.of(BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), Blocks.GRASS_BLOCK)), CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
	}

	private static ImmutableList<PlacementModifier> waterTreePlacement(PlacementModifier modifier) {
		return ImmutableList.<PlacementModifier>builder().add(modifier).add(InSquarePlacement.spread()).add(SurfaceWaterDepthFilter.forMaxDepth(10)).add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR).add(BiomeFilter.biome()).build();
	}

	public static ResourceKey<PlacedFeature> createKey(String name) {
		return ResourceKey.create(Registries.PLACED_FEATURE, Atmospheric.location(name));
	}

	public static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) {
		context.register(key, new PlacedFeature(context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(feature), modifiers));
	}

	public static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) {
		register(context, key, feature, List.of(modifiers));
	}
}
