package com.teamabnormals.atmospheric.core.registry.datapack;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.teamabnormals.atmospheric.common.block.AloeVeraBlock;
import com.teamabnormals.atmospheric.common.block.AloeVeraTallBlock;
import com.teamabnormals.atmospheric.common.block.BarrelCactusBlock;
import com.teamabnormals.atmospheric.common.block.YuccaBranchBlock;
import com.teamabnormals.atmospheric.common.levelgen.feature.configurations.LargeDiskConfiguration;
import com.teamabnormals.atmospheric.common.levelgen.feature.treedecorators.*;
import com.teamabnormals.atmospheric.core.Atmospheric;
import com.teamabnormals.atmospheric.core.registry.AtmosphericBlocks;
import com.teamabnormals.atmospheric.core.registry.AtmosphericFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.TreePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.BiasedToBottomInt;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FossilFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration.TreeConfigurationBuilder;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BushFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

public class AtmosphericConfiguredFeatures {
	private static final ConfiguredFeatureKey.Registry KEYS = new ConfiguredFeatureKey.Registry(Atmospheric.MOD_ID);

	private static final List<ResourceLocation> FOSSIL_STRUCTURES = List.of(ResourceLocation.withDefaultNamespace("fossil/spine_1"), ResourceLocation.withDefaultNamespace("fossil/spine_2"), ResourceLocation.withDefaultNamespace("fossil/spine_3"), ResourceLocation.withDefaultNamespace("fossil/spine_4"), ResourceLocation.withDefaultNamespace("fossil/skull_1"), ResourceLocation.withDefaultNamespace("fossil/skull_2"), ResourceLocation.withDefaultNamespace("fossil/skull_3"), ResourceLocation.withDefaultNamespace("fossil/skull_4"));
	private static final List<ResourceLocation> FOSSIL_COAL_STRUCTURES = List.of(ResourceLocation.withDefaultNamespace("fossil/spine_1_coal"), ResourceLocation.withDefaultNamespace("fossil/spine_2_coal"), ResourceLocation.withDefaultNamespace("fossil/spine_3_coal"), ResourceLocation.withDefaultNamespace("fossil/spine_4_coal"), ResourceLocation.withDefaultNamespace("fossil/skull_1_coal"), ResourceLocation.withDefaultNamespace("fossil/skull_2_coal"), ResourceLocation.withDefaultNamespace("fossil/skull_3_coal"), ResourceLocation.withDefaultNamespace("fossil/skull_4_coal"));

	public static final ConfiguredFeatureKey ROSEWOOD = KEYS.create("rosewood", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.ROSEWOOD));
	public static final ConfiguredFeatureKey ROSEWOOD_BEES_0002 = KEYS.create("rosewood_bees_0002", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.ROSEWOOD_BEES_0002));
	public static final ConfiguredFeatureKey ROSEWOOD_BEES_005 = KEYS.create("rosewood_bees_005", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.ROSEWOOD_BEES_005));

	public static final ConfiguredFeatureKey MORADO = KEYS.create("morado", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.MORADO));
	public static final ConfiguredFeatureKey MORADO_BEES_0002 = KEYS.create("morado_bees_0002", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.MORADO_BEES_0002));
	public static final ConfiguredFeatureKey MORADO_BEES_005 = KEYS.create("morado_bees_005", context -> new ConfiguredFeature<>(AtmosphericFeatures.ROSEWOOD_TREE.get(), Configs.MORADO_BEES_005));

	public static final ConfiguredFeatureKey YUCCA = KEYS.create("yucca", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.YUCCA));
	public static final ConfiguredFeatureKey YUCCA_WITH_FLOWERS = KEYS.create("yucca_with_flowers", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.YUCCA_WITH_FLOWERS));
	public static final ConfiguredFeatureKey BABY_YUCCA = KEYS.create("baby_yucca", context -> new ConfiguredFeature<>(AtmosphericFeatures.BABY_YUCCA_TREE.get(), Configs.BABY_YUCCA));
	public static final ConfiguredFeatureKey BABY_YUCCA_WITH_FLOWERS = KEYS.create("baby_yucca_with_flowers", context -> new ConfiguredFeature<>(AtmosphericFeatures.BABY_YUCCA_TREE.get(), Configs.BABY_YUCCA_WITH_FLOWERS));
	public static final ConfiguredFeatureKey YUCCA_BEES_005 = KEYS.create("yucca_bees_005", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.YUCCA_BEES_005));
	public static final ConfiguredFeatureKey YUCCA_BEES_005_WITH_FLOWERS = KEYS.create("yucca_bees_005_with_flowers", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.YUCCA_BEES_005_WITH_FLOWERS));
	public static final ConfiguredFeatureKey PETRIFIED_YUCCA = KEYS.create("petrified_yucca", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.PETRIFIED_YUCCA));
	public static final ConfiguredFeatureKey RED_PETRIFIED_YUCCA = KEYS.create("red_petrified_yucca", context -> new ConfiguredFeature<>(AtmosphericFeatures.YUCCA_TREE.get(), Configs.RED_PETRIFIED_YUCCA));

	public static final ConfiguredFeatureKey ASPEN = KEYS.create("aspen", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.ASPEN));
	public static final ConfiguredFeatureKey ASPEN_BEES_0002 = KEYS.create("aspen_bees_0002", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.ASPEN_BEES_0002));
	public static final ConfiguredFeatureKey ASPEN_BEES_005 = KEYS.create("aspen_bees_005", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.ASPEN_BEES_005));
	public static final ConfiguredFeatureKey ASPEN_WITH_VINES = KEYS.create("aspen_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.ASPEN_WITH_VINES));

	public static final ConfiguredFeatureKey GREEN_ASPEN = KEYS.create("green_aspen", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.GREEN_ASPEN));
	public static final ConfiguredFeatureKey GREEN_ASPEN_BEES_0002 = KEYS.create("green_aspen_bees_0002", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.GREEN_ASPEN_BEES_0002));
	public static final ConfiguredFeatureKey GREEN_ASPEN_BEES_005 = KEYS.create("green_aspen_bees_005", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.GREEN_ASPEN_BEES_005));
	public static final ConfiguredFeatureKey GREEN_ASPEN_WITH_VINES = KEYS.create("green_aspen_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.ASPEN_TREE.get(), Configs.GREEN_ASPEN_WITH_VINES));

	public static final ConfiguredFeatureKey LAUREL = KEYS.create("laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.LAUREL));
	public static final ConfiguredFeatureKey LAUREL_ORANGES_0005 = KEYS.create("laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey LAUREL_ORANGES_08 = KEYS.create("laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey LAUREL_WITH_VINES = KEYS.create("laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey LAUREL_BLOOD_ORANGES_08 = KEYS.create("laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.LAUREL_BLOOD_ORANGES_08));
	public static final ConfiguredFeatureKey LARGE_LAUREL = KEYS.create("large_laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.LAUREL));
	public static final ConfiguredFeatureKey LARGE_LAUREL_ORANGES_0005 = KEYS.create("large_laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey LARGE_LAUREL_ORANGES_08 = KEYS.create("large_laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey LARGE_LAUREL_WITH_VINES = KEYS.create("large_laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey LARGE_LAUREL_BLOOD_ORANGES_08 = KEYS.create("large_laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.LAUREL_BLOOD_ORANGES_08));
	public static final ConfiguredFeatureKey GIANT_LAUREL = KEYS.create("giant_laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.LAUREL));
	public static final ConfiguredFeatureKey GIANT_LAUREL_ORANGES_0005 = KEYS.create("giant_laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey GIANT_LAUREL_ORANGES_08 = KEYS.create("giant_laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey GIANT_LAUREL_WITH_VINES = KEYS.create("giant_laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey GIANT_LAUREL_BLOOD_ORANGES_08 = KEYS.create("giant_laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.LAUREL_BLOOD_ORANGES_08));

	public static final ConfiguredFeatureKey DRY_LAUREL = KEYS.create("dry_laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.DRY_LAUREL));
	public static final ConfiguredFeatureKey DRY_LAUREL_ORANGES_0005 = KEYS.create("dry_laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey DRY_LAUREL_ORANGES_08 = KEYS.create("dry_laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey DRY_LAUREL_WITH_VINES = KEYS.create("dry_laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.DRY_LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey DRY_LAUREL_BLOOD_ORANGES_08 = KEYS.create("dry_laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LAUREL_TREE.get(), Configs.DRY_LAUREL_BLOOD_ORANGES_08));
	public static final ConfiguredFeatureKey LARGE_DRY_LAUREL = KEYS.create("large_dry_laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.DRY_LAUREL));
	public static final ConfiguredFeatureKey LARGE_DRY_LAUREL_ORANGES_0005 = KEYS.create("large_dry_laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey LARGE_DRY_LAUREL_ORANGES_08 = KEYS.create("large_dry_laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey LARGE_DRY_LAUREL_WITH_VINES = KEYS.create("large_dry_laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.DRY_LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey LARGE_DRY_LAUREL_BLOOD_ORANGES_08 = KEYS.create("large_dry_laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.LARGE_LAUREL_TREE.get(), Configs.DRY_LAUREL_BLOOD_ORANGES_08));
	public static final ConfiguredFeatureKey GIANT_DRY_LAUREL = KEYS.create("giant_dry_laurel", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.DRY_LAUREL));
	public static final ConfiguredFeatureKey GIANT_DRY_LAUREL_ORANGES_0005 = KEYS.create("giant_dry_laurel_oranges_0005", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_0005));
	public static final ConfiguredFeatureKey GIANT_DRY_LAUREL_ORANGES_08 = KEYS.create("giant_dry_laurel_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.DRY_LAUREL_ORANGES_08));
	public static final ConfiguredFeatureKey GIANT_DRY_LAUREL_WITH_VINES = KEYS.create("giant_dry_laurel_with_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.DRY_LAUREL_WITH_VINES));
	public static final ConfiguredFeatureKey GIANT_DRY_LAUREL_BLOOD_ORANGES_08 = KEYS.create("giant_dry_laurel_blood_oranges_08", context -> new ConfiguredFeature<>(AtmosphericFeatures.GIANT_LAUREL_TREE.get(), Configs.DRY_LAUREL_BLOOD_ORANGES_08));

	public static final ConfiguredFeatureKey KOUSA = KEYS.create("kousa", context -> new ConfiguredFeature<>(AtmosphericFeatures.KOUSA_TREE.get(), Configs.KOUSA));
	public static final ConfiguredFeatureKey BABY_KOUSA = KEYS.create("baby_kousa", context -> new ConfiguredFeature<>(AtmosphericFeatures.BABY_KOUSA_TREE.get(), Configs.BABY_KOUSA));
	public static final ConfiguredFeatureKey CURRANT = KEYS.create("currant", context -> new ConfiguredFeature<>(AtmosphericFeatures.CURRANT_TREE.get(), Configs.CURRANT));
	public static final ConfiguredFeatureKey DEAD_CURRANT = KEYS.create("dead_currant", context -> new ConfiguredFeature<>(AtmosphericFeatures.CURRANT_TREE.get(), Configs.DEAD_CURRANT));

	public static final ConfiguredFeatureKey GRIMWOOD = KEYS.create("grimwood", context -> new ConfiguredFeature<>(AtmosphericFeatures.GRIMWOOD_TREE.get(), Configs.GRIMWOOD));
	public static final ConfiguredFeatureKey DEAD_GRIMWOOD = KEYS.create("dead_grimwood", context -> new ConfiguredFeature<>(AtmosphericFeatures.GRIMWOOD_TREE.get(), Configs.DEAD_GRIMWOOD));

	public static final ConfiguredFeatureKey OAK_BUSH = KEYS.create("oak_bush", context -> new ConfiguredFeature<>(Feature.TREE, (new TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG), new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.simple(Blocks.OAK_LEAVES), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0))).build()));
	public static final ConfiguredFeatureKey DARK_OAK_BUSH = KEYS.create("dark_oak_bush", context -> new ConfiguredFeature<>(Feature.TREE, (new TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.DARK_OAK_LOG), new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.simple(Blocks.DARK_OAK_LEAVES), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0))).build()));
	public static final ConfiguredFeatureKey MORADO_BUSH = KEYS.create("morado_bush", context -> new ConfiguredFeature<>(Feature.TREE, (new TreeConfigurationBuilder(BlockStateProvider.simple(AtmosphericBlocks.MORADO_LOG.get()), new StraightTrunkPlacer(1, 0, 0), new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.MORADO_LEAVES.get().defaultBlockState(), 2).add(AtmosphericBlocks.FLOWERING_MORADO_LEAVES.get().defaultBlockState(), 6).build()), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0))).build()));
	public static final ConfiguredFeatureKey MORADO_BUSH_NO_FLOWERS = KEYS.create("morado_bush_no_flowers", context -> new ConfiguredFeature<>(Feature.TREE, (new TreeConfigurationBuilder(BlockStateProvider.simple(AtmosphericBlocks.MORADO_LOG.get()), new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.simple(AtmosphericBlocks.MORADO_LEAVES.get()), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0))).build()));
	public static final ConfiguredFeatureKey DRY_LAUREL_BUSH = KEYS.create("dry_laurel_bush", context -> new ConfiguredFeature<>(AtmosphericFeatures.SMALL_BUSH.get(), Configs.DRY_LAUREL_BUSH));

	// Rainforest

	public static final ConfiguredFeatureKey TREES_RAINFOREST = KEYS.create("trees_rainforest", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.MORADO_BEES_0002.key()), 0.025F)), lookup.getOrThrow(AtmosphericPlacedFeatures.ROSEWOOD_BEES_0002.key()))));
	public static final ConfiguredFeatureKey BUSHES_RAINFOREST = KEYS.create("bushes_rainforest", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.MORADO_BUSH.key()), 0.15F)), lookup.getOrThrow(AtmosphericPlacedFeatures.OAK_BUSH.key()))));

	public static final ConfiguredFeatureKey PODZOL = KEYS.create("podzol", context -> new ConfiguredFeature<>(AtmosphericFeatures.PODZOL.get(), new ProbabilityFeatureConfiguration(0.2F)));
	public static final ConfiguredFeatureKey PASSION_VINES = KEYS.create("passion_vines", context -> new ConfiguredFeature<>(AtmosphericFeatures.PASSION_VINE.get(), NoneFeatureConfiguration.INSTANCE));
	public static final ConfiguredFeatureKey PATCH_WATER_HYACINTH = KEYS.create("patch_water_hyacinth", context -> new ConfiguredFeature<>(AtmosphericFeatures.WATER_HYACINTH_PATCH.get(), NoneFeatureConfiguration.INSTANCE));
	public static final ConfiguredFeatureKey PATCH_WATERLILY = KEYS.create("patch_waterlily_rainforest", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(10, 7, 3, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.LILY_PAD))))));

	public static final ConfiguredFeatureKey WARM_MONKEY_BRUSH = KEYS.create("warm_monkey_brush", context -> new ConfiguredFeature<>(AtmosphericFeatures.MONKEY_BRUSH.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.WARM_MONKEY_BRUSH.get()))));
	public static final ConfiguredFeatureKey HOT_MONKEY_BRUSH = KEYS.create("hot_monkey_brush", context -> new ConfiguredFeature<>(AtmosphericFeatures.MONKEY_BRUSH.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.HOT_MONKEY_BRUSH.get()))));
	public static final ConfiguredFeatureKey SCALDING_MONKEY_BRUSH = KEYS.create("scalding_monkey_brush", context -> new ConfiguredFeature<>(AtmosphericFeatures.MONKEY_BRUSH.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.SCALDING_MONKEY_BRUSH.get()))));
	public static final ConfiguredFeatureKey MONKEY_BRUSH = KEYS.create("monkey_brush", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.SCALDING_MONKEY_BRUSH.key()), 0.166666667F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.HOT_MONKEY_BRUSH.key()), 0.333333334F)), lookup.getOrThrow(AtmosphericPlacedFeatures.WARM_MONKEY_BRUSH.key()))));

	public static final ConfiguredFeatureKey OCEAN_FLOOR_RAISER = KEYS.create("ocean_floor_raiser", context -> new ConfiguredFeature<>(AtmosphericFeatures.OCEAN_FLOOR_RAISER.get(), NoneFeatureConfiguration.INSTANCE));

	// Dunes

	public static final ConfiguredFeatureKey DUNE_ROCK = KEYS.create("forest_rock", context -> new ConfiguredFeature<>(AtmosphericFeatures.DUNE_ROCK.get(), new BlockStateConfiguration(AtmosphericBlocks.ARID_SANDSTONE.get().defaultBlockState())));
	public static final ConfiguredFeatureKey SURFACE_FOSSIL = KEYS.create("surface_fossil", context -> new ConfiguredFeature<>(AtmosphericFeatures.SURFACE_FOSSIL.get(), new FossilFeatureConfiguration(FOSSIL_STRUCTURES, FOSSIL_COAL_STRUCTURES, context.lookup(Registries.PROCESSOR_LIST).getOrThrow(ProcessorLists.FOSSIL_ROT), context.lookup(Registries.PROCESSOR_LIST).getOrThrow(ProcessorLists.FOSSIL_COAL), 4)));
	public static final ConfiguredFeatureKey PATCH_BARREL_CACTUS = KEYS.create("patch_barrel_cactus", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new RandomizedIntStateProvider(BlockStateProvider.simple(AtmosphericBlocks.BARREL_CACTUS.get()), BarrelCactusBlock.AGE, UniformInt.of(0, 3))), List.of(Blocks.SAND, Blocks.RED_SAND, AtmosphericBlocks.ARID_SAND.get(), AtmosphericBlocks.RED_ARID_SAND.get()))));
	public static final ConfiguredFeatureKey PATCH_DUNE_GRASS = KEYS.create("patch_dune_grass", context -> new ConfiguredFeature<>(AtmosphericFeatures.COARSE_DIRT_PATCH.get(), new LargeDiskConfiguration(Blocks.COARSE_DIRT.defaultBlockState(), UniformInt.of(1, 7), 2, Lists.newArrayList(AtmosphericBlocks.RED_ARID_SAND.get().defaultBlockState(), AtmosphericBlocks.ARID_SAND.get().defaultBlockState()))));
	public static final ConfiguredFeatureKey PATCH_ARID_SPROUTS = KEYS.create("patch_arid_sprouts", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simpleRandomPatchConfiguration(32, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.ARID_SPROUTS.get()))))));
	public static final ConfiguredFeatureKey FLOWER_FLOURISHING_DUNES = KEYS.create("flower_flourishing_dunes", context -> new ConfiguredFeature<>(Feature.FLOWER, new RandomPatchConfiguration(64, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.GILIA.get()))))));
	public static final ConfiguredFeatureKey PATCH_MELON_DUNES = KEYS.create("patch_melon_dunes", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(64, 7, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.MELON)), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), List.of(AtmosphericBlocks.ARID_SAND.get(), AtmosphericBlocks.RED_ARID_SAND.get())))))));

	public static final ConfiguredFeatureKey TREES_DUNES = KEYS.create("trees_dunes", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.YUCCA_WITH_FLOWERS.key()), 0.25F)), lookup.getOrThrow(AtmosphericPlacedFeatures.YUCCA.key()))));
	public static final ConfiguredFeatureKey TREES_PETRIFIED_DUNES = KEYS.create("trees_petrified_dunes", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.RED_PETRIFIED_YUCCA.key()), 0.25F)), lookup.getOrThrow(AtmosphericPlacedFeatures.PETRIFIED_YUCCA.key()))));
	public static final ConfiguredFeatureKey TREES_FLOURISHING_DUNES = KEYS.create("trees_flourishing_dunes", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.BABY_YUCCA_WITH_FLOWERS.key()), 0.25F)), lookup.getOrThrow(AtmosphericPlacedFeatures.BABY_YUCCA.key()))));

	public static final ConfiguredFeatureKey PATCH_YUCCA_FLOWER = KEYS.create("patch_yucca_flower", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.YUCCA_FLOWER.get().defaultBlockState(), 1).add(AtmosphericBlocks.TALL_YUCCA_FLOWER.get().defaultBlockState(), 2).build())), List.of(AtmosphericBlocks.ARID_SAND.get(), AtmosphericBlocks.RED_ARID_SAND.get()))));

	public static final ConfiguredFeatureKey PATCH_SHORT_ALOE_VERA = KEYS.create("patch_short_aloe_vera", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.ALOE_VERA.get().defaultBlockState().setValue(AloeVeraBlock.AGE, 5))), List.of(AtmosphericBlocks.RED_ARID_SAND.get()))));
	public static final ConfiguredFeatureKey PATCH_TALL_ALOE_VERA = KEYS.create("patch_tall_aloe_vera", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.TALL_ALOE_VERA.get().defaultBlockState().setValue(AloeVeraTallBlock.AGE, 8))), List.of(AtmosphericBlocks.ARID_SAND.get()))));
	public static final ConfiguredFeatureKey PATCH_ALOE_VERA = KEYS.create("patch_aloe_vera", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.PATCH_TALL_ALOE_VERA.key()), 0.5F)), lookup.getOrThrow(AtmosphericPlacedFeatures.PATCH_SHORT_ALOE_VERA.key()))));

	public static final ConfiguredFeatureKey SUSPICIOUS_ARID_SAND = KEYS.create("suspicious_arid_sand", context -> new ConfiguredFeature<>(AtmosphericFeatures.SUSPICIOUS_ARID_SAND.get(), NoneFeatureConfiguration.INSTANCE));

	// Aspen Parkland

	public static final ConfiguredFeatureKey CRUSTOSE = KEYS.create("crustose", context -> new ConfiguredFeature<>(AtmosphericFeatures.CRUSTOSE.get(), new ProbabilityFeatureConfiguration(0.1F)));
	public static final ConfiguredFeatureKey FALLEN_CRUSTOSE_LOG = KEYS.create("fallen_crustose_log", context -> new ConfiguredFeature<>(AtmosphericFeatures.FALLEN_LOG.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.CRUSTOSE_LOG.get()))));
	public static final ConfiguredFeatureKey TREES_ASPEN_PARKLAND = KEYS.create("trees_aspen_parkland", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.MORADO_BUSH.key()), 0.1F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.ASPEN_WITH_VINES.key()), 0.075F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GREEN_ASPEN_WITH_VINES.key()), 0.025F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GREEN_ASPEN_BEES_0002.key()), 0.2F)), lookup.getOrThrow(AtmosphericPlacedFeatures.ASPEN_BEES_0002.key()))));
	public static final ConfiguredFeatureKey SINGLE_AGAVE = KEYS.create("single_agave", context -> new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.AGAVE.get()))));
	public static final ConfiguredFeatureKey PATCH_AGAVE_LARGE = KEYS.create("patch_agave_large", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(512, 12, 5, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.AGAVE.get()))))));
	public static final ConfiguredFeatureKey PATCH_GOLDEN_GROWTHS = KEYS.create("patch_golden_growths", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simpleRandomPatchConfiguration(32, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.GOLDEN_GROWTHS.get()))))));

	// Laurel Forest

	public static final ConfiguredFeatureKey TREES_LAUREL_FOREST = KEYS.create("trees_laurel_forest", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL_WITH_VINES.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.LAUREL_WITH_VINES.key()), 0.45F)), lookup.getOrThrow(AtmosphericPlacedFeatures.LAUREL.key()))));
	public static final ConfiguredFeatureKey TREES_LAUREL_FOREST_LARGE = KEYS.create("trees_laurel_forest_large", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.LARGE_DRY_LAUREL_WITH_VINES.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.LARGE_DRY_LAUREL.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.LARGE_LAUREL_WITH_VINES.key()), 0.45F)), lookup.getOrThrow(AtmosphericPlacedFeatures.LARGE_LAUREL.key()))));
	public static final ConfiguredFeatureKey TREES_LAUREL_FOREST_GIANT = KEYS.create("trees_laurel_forest_giant", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GIANT_DRY_LAUREL_WITH_VINES.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GIANT_DRY_LAUREL.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GIANT_LAUREL_WITH_VINES.key()), 0.45F)), lookup.getOrThrow(AtmosphericPlacedFeatures.GIANT_LAUREL.key()))));
	public static final ConfiguredFeatureKey OAKS_LAUREL = KEYS.create("oaks_laurel", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.25F), new WeightedPlacedFeature(lookup.getOrThrow(TreePlacements.OAK_CHECKED), 0.1F)), lookup.getOrThrow(AtmosphericPlacedFeatures.OAK_BUSH.key()))));
	public static final ConfiguredFeatureKey PATCH_GRASS_LAUREL_FOREST = KEYS.create("patch_grass_laurel_forest", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, grassPatch(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(Blocks.SHORT_GRASS.defaultBlockState(), 1).add(Blocks.FERN.defaultBlockState(), 6)), 32)));

	// Kousa Jungle

	public static final ConfiguredFeatureKey SNOWY_BAMBOO = KEYS.create("snowy_bamboo", context -> new ConfiguredFeature<>(AtmosphericFeatures.SNOWY_BAMBOO.get(), new ProbabilityFeatureConfiguration(1.0F)));
	public static final ConfiguredFeatureKey TREES_KOUSA_JUNGLE = KEYS.create("trees_kousa_jungle", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(TreePlacements.BIRCH_CHECKED), 0.3F)), lookup.getOrThrow(AtmosphericPlacedFeatures.KOUSA.key()))));

	// Grimwoods

	public static final ConfiguredFeatureKey TREES_GRIMWOODS = KEYS.create("trees_grimwoods", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DARK_OAK_BUSH.key()), 0.1F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.GRIMWOOD.key()), 0.0001F)), lookup.getOrThrow(AtmosphericPlacedFeatures.DEAD_GRIMWOOD.key()))));
	public static final ConfiguredFeatureKey OMINOUS_BLOCK = KEYS.create("ominous_block", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(1, 0, 0, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(Configs.ominousGrimwoodsBlocks()), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), Blocks.GRASS_BLOCK, Blocks.COARSE_DIRT))))));

	// Spiny Thicket

	public static final ConfiguredFeatureKey TREES_SPINY_THICKET = KEYS.create("trees_spiny_thicket", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(TreePlacements.ACACIA_CHECKED), 0.25F)), lookup.getOrThrow(AtmosphericPlacedFeatures.ROSEWOOD_BEES_0002.key()))));
	public static final ConfiguredFeatureKey SINGLE_YUCCA_FLOWER = KEYS.create("single_yucca_flower", context -> new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AtmosphericBlocks.YUCCA_FLOWER.get()))));

	// Scrubland

	public static final ConfiguredFeatureKey TREES_SCRUBLAND = KEYS.create("trees_scrubland", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.BABY_YUCCA_WITH_FLOWERS.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.MORADO_BUSH_SAND.key()), 0.2F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL.key()), 0.08F)), lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL_BUSH.key()))));
	public static final ConfiguredFeatureKey TREES_SCRUBLAND_SNOWY = KEYS.create("trees_scrubland_snowy", (context, lookup) -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.BABY_YUCCA_WITH_FLOWERS.key()), 0.05F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.MORADO_BUSH_SAND_NO_FLOWERS.key()), 0.2F), new WeightedPlacedFeature(lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL.key()), 0.08F)), lookup.getOrThrow(AtmosphericPlacedFeatures.DRY_LAUREL_BUSH.key()))));
	public static final ConfiguredFeatureKey FLOWER_SCRUBLAND = KEYS.create("flower_scrubland", context -> new ConfiguredFeature<>(Feature.FLOWER, new RandomPatchConfiguration(64, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.FIRETHORN.get().defaultBlockState(), 1).add(AtmosphericBlocks.FORSYTHIA.get().defaultBlockState(), 1).build()))))));
	public static final ConfiguredFeatureKey DRAGON_ROOTS = KEYS.create("dragon_roots", context -> new ConfiguredFeature<>(AtmosphericFeatures.DRAGON_ROOTS.get(), NoneFeatureConfiguration.INSTANCE));

	// Hot Springs

	public static final ConfiguredFeatureKey HOT_SPRINGS_ROCK = KEYS.create("hot_springs_rock", context -> new ConfiguredFeature<>(Feature.FOREST_ROCK, new BlockStateConfiguration(Blocks.MOSSY_COBBLESTONE.defaultBlockState())));

	// Generic

	public static final ConfiguredFeatureKey COARSE_DIRT = KEYS.create("coarse_dirt", context -> new ConfiguredFeature<>(AtmosphericFeatures.COARSE_DIRT.get(), new ProbabilityFeatureConfiguration(0.1F)));

	public static final ConfiguredFeatureKey BIRCH_BUSH = KEYS.create("birch_bush", context -> new ConfiguredFeature<>(Feature.TREE, (new TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.BIRCH_LOG), new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.simple(Blocks.BIRCH_LEAVES), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0))).build()));

	public static final ConfiguredFeatureKey PATCH_DEAD_BUSH = KEYS.create("patch_dead_bush", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, grassPatch(BlockStateProvider.simple(Blocks.DEAD_BUSH), 4)));
	public static final ConfiguredFeatureKey PATCH_LARGE_FERN = KEYS.create("patch_large_fern", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.LARGE_FERN)))));
	public static final ConfiguredFeatureKey PATCH_CACTUS = KEYS.create("patch_cactus", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simpleRandomPatchConfiguration(10, PlacementUtils.inlinePlaced(Feature.BLOCK_COLUMN, BlockColumnConfiguration.simple(BiasedToBottomInt.of(1, 3), BlockStateProvider.simple(Blocks.CACTUS)), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.wouldSurvive(Blocks.CACTUS.defaultBlockState(), BlockPos.ZERO)))))));
	public static final ConfiguredFeatureKey PATCH_CACTUS_TALL = KEYS.create("patch_cactus_tall", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simpleRandomPatchConfiguration(10, PlacementUtils.inlinePlaced(Feature.BLOCK_COLUMN, BlockColumnConfiguration.simple(BiasedToBottomInt.of(3, 6), BlockStateProvider.simple(Blocks.CACTUS)), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.wouldSurvive(Blocks.CACTUS.defaultBlockState(), BlockPos.ZERO)))))));
	public static final ConfiguredFeatureKey PATCH_CACTUS_VERY_TALL = KEYS.create("patch_cactus_very_tall", context -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(70, 12, 4, PlacementUtils.inlinePlaced(Feature.BLOCK_COLUMN, BlockColumnConfiguration.simple(BiasedToBottomInt.of(9, 12), BlockStateProvider.simple(Blocks.CACTUS)), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.wouldSurvive(Blocks.CACTUS.defaultBlockState(), BlockPos.ZERO)))))));

	public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
		KEYS.bootstrap(context);
	}

	public record ConfiguredFeatureKey(ResourceKey<ConfiguredFeature<?, ?>> key, Function<BootstrapContext<ConfiguredFeature<?, ?>>, ConfiguredFeature<?, ?>> factory) {

		public void register(BootstrapContext<ConfiguredFeature<?, ?>> context) {
			context.register(this.key, this.factory.apply(context));
		}

		public static final class Registry {
			private final String namespace;
			private final Map<ResourceKey<ConfiguredFeature<?, ?>>, ConfiguredFeatureKey> keys = new LinkedHashMap<>();

			public Registry(String namespace) {
				this.namespace = namespace;
			}

			public synchronized ConfiguredFeatureKey create(String name, Function<BootstrapContext<ConfiguredFeature<?, ?>>, ConfiguredFeature<?, ?>> factory) {
				return this.add(new ConfiguredFeatureKey(this.createKey(name), factory));
			}

			public synchronized ConfiguredFeatureKey create(String name, BiFunction<BootstrapContext<ConfiguredFeature<?, ?>>, HolderGetter<PlacedFeature>, ConfiguredFeature<?, ?>> factory) {
				return this.create(name, context -> factory.apply(context, context.lookup(Registries.PLACED_FEATURE)));
			}

			private ConfiguredFeatureKey add(ConfiguredFeatureKey key) {
				if (this.keys.putIfAbsent(key.key(), key) != null) {
					throw new IllegalArgumentException("Duplicate configured feature key: " + key.key().location());
				}
				return key;
			}

			private ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
				return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(this.namespace, name));
			}

			public void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
				List<ConfiguredFeatureKey> keys;
				synchronized (this) {
					keys = List.copyOf(this.keys.values());
				}
				keys.forEach(key -> key.register(context));
			}
		}
	}

	public static final class Configs {
		private static final MonkeyBrushDecorator MONKEY_BRUSH = new MonkeyBrushDecorator(0.004F);
		private static final BeehiveDecorator BEEHIVE_0002 = new BeehiveDecorator(0.002F);
		private static final BeehiveDecorator BEEHIVE_005 = new BeehiveDecorator(0.05F);

		private static final OrangesDecorator ORANGES_0005 = orangesDecorator(0.005F, false);
		private static final OrangesDecorator ORANGES_08 = orangesDecorator(0.8F, false);
		private static final OrangesDecorator BLOOD_ORANGES_08 = orangesDecorator(0.8F, true);

		private static final YuccaBundleDecorator YUCCA_BUNDLE = new YuccaBundleDecorator(0.0625F, BlockStateProvider.simple(AtmosphericBlocks.YUCCA_BUNDLE.get()), BlockStateProvider.simple(AtmosphericBlocks.YUCCA_BRANCH.get().defaultBlockState().setValue(YuccaBranchBlock.SNAPPED, false)));
		private static final YuccaFlowersDecorator YUCCA_FLOWERS = new YuccaFlowersDecorator(0.125F, new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.YUCCA_FLOWER.get().defaultBlockState(), 3).add(AtmosphericBlocks.TALL_YUCCA_FLOWER.get().defaultBlockState(), 1).build()));
		private static final YuccaFlowerPatchDecorator YUCCA_FLOWER_PATCH = new YuccaFlowerPatchDecorator(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.YUCCA_FLOWER.get().defaultBlockState(), 3).add(AtmosphericBlocks.TALL_YUCCA_FLOWER.get().defaultBlockState(), 1).build()));
		private static final RoastedYuccaBundleDecorator ROASTED_YUCCA_BUNDLE = new RoastedYuccaBundleDecorator(0.125F, BlockStateProvider.simple(AtmosphericBlocks.ROASTED_YUCCA_BUNDLE.get()));

		private static final ExtendPetrifiedYuccaTreeDecorator PETRIFIED_YUCCA_TREE_EXTENDER = new ExtendPetrifiedYuccaTreeDecorator(BlockStateProvider.simple(AtmosphericBlocks.ARID_SANDSTONE.get()));
		private static final ExtendPetrifiedYuccaTreeDecorator RED_PETRIFIED_YUCCA_TREE_EXTENDER = new ExtendPetrifiedYuccaTreeDecorator(BlockStateProvider.simple(AtmosphericBlocks.RED_ARID_SANDSTONE.get()));

		private static OrangesDecorator orangesDecorator(float probability, boolean blood) {
			return new OrangesDecorator(probability, BlockStateProvider.simple(blood ? AtmosphericBlocks.BLOOD_ORANGE.get() : AtmosphericBlocks.ORANGE.get()), (float) 0.25, (float) 0.3);
		}

		public static final TreeConfiguration ROSEWOOD = createRosewood().decorators(List.of(MONKEY_BRUSH)).build();
		public static final TreeConfiguration ROSEWOOD_BEES_0002 = createRosewood().decorators(List.of(BEEHIVE_0002, MONKEY_BRUSH)).build();
		public static final TreeConfiguration ROSEWOOD_BEES_005 = createRosewood().decorators(List.of(BEEHIVE_005, MONKEY_BRUSH)).build();

		public static final TreeConfiguration MORADO = createMorado().decorators(List.of(MONKEY_BRUSH)).build();
		public static final TreeConfiguration MORADO_BEES_0002 = createMorado().decorators(List.of(BEEHIVE_0002, MONKEY_BRUSH)).build();
		public static final TreeConfiguration MORADO_BEES_005 = createMorado().decorators(List.of(BEEHIVE_005, MONKEY_BRUSH)).build();

		public static final TreeConfiguration YUCCA = createYucca().decorators(List.of(YUCCA_FLOWERS, YUCCA_BUNDLE)).build();
		public static final TreeConfiguration YUCCA_WITH_FLOWERS = createYucca().decorators(List.of(YUCCA_FLOWERS, YUCCA_BUNDLE, YUCCA_FLOWER_PATCH)).build();
		public static final TreeConfiguration YUCCA_BEES_005 = createYucca().decorators(List.of(YUCCA_FLOWERS, YUCCA_BUNDLE, BEEHIVE_005)).build();
		public static final TreeConfiguration YUCCA_BEES_005_WITH_FLOWERS = createYucca().decorators(List.of(YUCCA_FLOWERS, YUCCA_BUNDLE, YUCCA_FLOWER_PATCH, BEEHIVE_005)).build();
		public static final TreeConfiguration BABY_YUCCA = createBabyYucca().decorators(List.of(YUCCA_FLOWERS)).build();
		public static final TreeConfiguration BABY_YUCCA_WITH_FLOWERS = createBabyYucca().decorators(List.of(YUCCA_FLOWERS, YUCCA_FLOWER_PATCH)).build();

		public static final TreeConfiguration PETRIFIED_YUCCA = createCustomTree(BlockStateProvider.simple(AtmosphericBlocks.ARID_SANDSTONE.get()), new StraightTrunkPlacer(2, 1, 1), BlockStateProvider.simple(Blocks.AIR)).decorators(List.of(PETRIFIED_YUCCA_TREE_EXTENDER, ROASTED_YUCCA_BUNDLE)).build();
		public static final TreeConfiguration RED_PETRIFIED_YUCCA = createCustomTree(BlockStateProvider.simple(AtmosphericBlocks.RED_ARID_SANDSTONE.get()), new StraightTrunkPlacer(2, 1, 1), BlockStateProvider.simple(Blocks.AIR)).decorators(List.of(RED_PETRIFIED_YUCCA_TREE_EXTENDER, ROASTED_YUCCA_BUNDLE)).build();

		public static final TreeConfiguration ASPEN = createAspen().build();
		public static final TreeConfiguration ASPEN_BEES_0002 = createAspen().decorators(List.of(BEEHIVE_0002)).build();
		public static final TreeConfiguration ASPEN_BEES_005 = createAspen().decorators(List.of(BEEHIVE_005)).build();
		public static final TreeConfiguration ASPEN_WITH_VINES = createAspen().decorators(ImmutableList.of(BEEHIVE_0002, new LeaveVineDecorator(0.25F))).build();

		public static final TreeConfiguration GREEN_ASPEN = createGreenAspen().build();
		public static final TreeConfiguration GREEN_ASPEN_BEES_0002 = createGreenAspen().decorators(List.of(BEEHIVE_0002)).build();
		public static final TreeConfiguration GREEN_ASPEN_BEES_005 = createGreenAspen().decorators(List.of(BEEHIVE_005)).build();
		public static final TreeConfiguration GREEN_ASPEN_WITH_VINES = createGreenAspen().decorators(ImmutableList.of(BEEHIVE_0002, new LeaveVineDecorator(0.25F))).build();

		public static final TreeConfiguration KOUSA = createCustomTree(AtmosphericBlocks.KOUSA_LOG.get(), new StraightTrunkPlacer(4, 2, 1), AtmosphericBlocks.KOUSA_LEAVES.get()).build();
		public static final TreeConfiguration BABY_KOUSA = createCustomTree(AtmosphericBlocks.KOUSA_LOG.get(), new StraightTrunkPlacer(2, 1, 1), AtmosphericBlocks.KOUSA_LEAVES.get()).build();
		public static final TreeConfiguration CURRANT = createCustomTree(AtmosphericBlocks.CURRANT_STALK.get(), new StraightTrunkPlacer(3, 0, 0), AtmosphericBlocks.CURRANT_LEAVES.get()).decorators(List.of(new HangingCurrantDecorator(0.20F))).build();
		public static final TreeConfiguration DEAD_CURRANT = createCustomTree(AtmosphericBlocks.CURRANT_STALK.get(), new StraightTrunkPlacer(1, 1, 1), Blocks.AIR).build();

		public static final TreeConfiguration GRIMWOOD = createCustomTree(AtmosphericBlocks.GRIMWOOD_LOG.get(), new StraightTrunkPlacer(2, 1, 0), AtmosphericBlocks.GRIMWOOD_LEAVES.get()).build();
		public static final TreeConfiguration DEAD_GRIMWOOD = createCustomTree(AtmosphericBlocks.GRIMWOOD_LOG.get(), new StraightTrunkPlacer(2, 1, 0), Blocks.AIR).decorators(List.of(new CobwebDecorator(0.025F))).build();

		public static final TreeConfiguration LAUREL = createLaurel(AtmosphericBlocks.LAUREL_LEAVES.get()).build();
		public static final TreeConfiguration LAUREL_ORANGES_0005 = createLaurel(AtmosphericBlocks.LAUREL_LEAVES.get()).decorators(ImmutableList.of(ORANGES_0005)).build();
		public static final TreeConfiguration LAUREL_ORANGES_08 = createLaurel(AtmosphericBlocks.LAUREL_LEAVES.get()).decorators(ImmutableList.of(ORANGES_08)).build();
		public static final TreeConfiguration LAUREL_WITH_VINES = createLaurel(AtmosphericBlocks.LAUREL_LEAVES.get()).decorators(ImmutableList.of(new LeaveVineDecorator(0.15F))).build();
		public static final TreeConfiguration LAUREL_BLOOD_ORANGES_08 = createLaurel(AtmosphericBlocks.LAUREL_LEAVES.get()).decorators(ImmutableList.of(BLOOD_ORANGES_08)).build();

		public static final TreeConfiguration DRY_LAUREL = createLaurel(AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).build();
		public static final TreeConfiguration DRY_LAUREL_ORANGES_0005 = createLaurel(AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).decorators(ImmutableList.of(ORANGES_0005)).build();
		public static final TreeConfiguration DRY_LAUREL_ORANGES_08 = createLaurel(AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).decorators(ImmutableList.of(ORANGES_08)).build();
		public static final TreeConfiguration DRY_LAUREL_WITH_VINES = createLaurel(AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).decorators(ImmutableList.of(new LeaveVineDecorator(0.15F))).build();
		public static final TreeConfiguration DRY_LAUREL_BLOOD_ORANGES_08 = createLaurel(AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).decorators(ImmutableList.of(BLOOD_ORANGES_08)).build();

		public static final TreeConfiguration DRY_LAUREL_BUSH = createCustomTree(AtmosphericBlocks.LAUREL_LOG.get(), new StraightTrunkPlacer(1, 0, 0), AtmosphericBlocks.DRY_LAUREL_LEAVES.get()).build();

		private static TreeConfigurationBuilder createLaurel(Block leaves) {
			return createCustomTree(AtmosphericBlocks.LAUREL_LOG.get(), new StraightTrunkPlacer(3, 1, 0), leaves);
		}

		private static TreeConfigurationBuilder createRosewood() {
			return createCustomTree(AtmosphericBlocks.ROSEWOOD_LOG.get(), new StraightTrunkPlacer(4, 2, 2), AtmosphericBlocks.ROSEWOOD_LEAVES.get());
		}

		private static TreeConfigurationBuilder createMorado() {
			return createCustomTree(BlockStateProvider.simple(AtmosphericBlocks.MORADO_LOG.get()), new StraightTrunkPlacer(2, 1, 0), new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.MORADO_LEAVES.get().defaultBlockState(), 2).add(AtmosphericBlocks.FLOWERING_MORADO_LEAVES.get().defaultBlockState(), 6).build()));
		}

		private static TreeConfigurationBuilder createYucca() {
			return createCustomTree(BlockStateProvider.simple(AtmosphericBlocks.YUCCA_LOG.get()), new StraightTrunkPlacer(4, 1, 1), BlockStateProvider.simple(AtmosphericBlocks.YUCCA_LEAVES.get()));
		}

		private static TreeConfigurationBuilder createBabyYucca() {
			return createCustomTree(BlockStateProvider.simple(AtmosphericBlocks.YUCCA_LOG.get()), new StraightTrunkPlacer(3, 1, 0), BlockStateProvider.simple(AtmosphericBlocks.YUCCA_LEAVES.get()));
		}

		private static TreeConfigurationBuilder createAspen(Block leaves) {
			return createCustomTree(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(AtmosphericBlocks.ASPEN_LOG.get().defaultBlockState(), 4).add(AtmosphericBlocks.WATCHFUL_ASPEN_LOG.get().defaultBlockState(), 1).build()), new StraightTrunkPlacer(13, 5, 6), BlockStateProvider.simple(leaves));
		}

		private static TreeConfigurationBuilder createAspen() {
			return createAspen(AtmosphericBlocks.ASPEN_LEAVES.get());
		}

		private static TreeConfigurationBuilder createGreenAspen() {
			return createAspen(AtmosphericBlocks.GREEN_ASPEN_LEAVES.get());
		}

		private static TreeConfigurationBuilder createCustomTree(Block log, TrunkPlacer trunkPlacer, Block leaves) {
			return createCustomTree(BlockStateProvider.simple(log), trunkPlacer, BlockStateProvider.simple(leaves));
		}

		private static TreeConfigurationBuilder createCustomTree(BlockStateProvider logProvider, TrunkPlacer trunkPlacer, BlockStateProvider leavesProvider) {
			return new TreeConfigurationBuilder(logProvider, trunkPlacer, leavesProvider, new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), 0), new TwoLayersFeatureSize(0, 0, 0)).ignoreVines();
		}

		private static WeightedStateProvider ominousGrimwoodsBlocks() {
			SimpleWeightedRandomList.Builder<BlockState> builder = SimpleWeightedRandomList.builder();
			builder.add(Blocks.TORCH.defaultBlockState(), 12);
			builder.add(Blocks.LANTERN.defaultBlockState(), 12);

			for (Direction direction : Plane.HORIZONTAL) {
				builder.add(Blocks.CAMPFIRE.defaultBlockState().setValue(CampfireBlock.FACING, direction), 1);
				builder.add(Blocks.CAMPFIRE.defaultBlockState().setValue(CampfireBlock.LIT, false).setValue(CampfireBlock.FACING, direction), 2);
				builder.add(Blocks.CARVED_PUMPKIN.defaultBlockState().setValue(CampfireBlock.FACING, direction), 1);
				builder.add(Blocks.JACK_O_LANTERN.defaultBlockState().setValue(CampfireBlock.FACING, direction), 2);
			}

			return new WeightedStateProvider(builder.build());
		}
	}

	private static RandomPatchConfiguration grassPatch(BlockStateProvider p_195203_, int p_195204_) {
		return FeatureUtils.simpleRandomPatchConfiguration(p_195204_, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(p_195203_)));
	}

	public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, Atmospheric.location(name));
	}

	public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
		context.register(key, new ConfiguredFeature<>(feature, config));
	}
}