package com.teamabnormals.atmospheric.core.other;

import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.biome.OverworldBiomes;
import net.minecraft.data.worldgen.placement.AquaticPlacements;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

import static com.teamabnormals.atmospheric.core.registry.datapack.AtmosphericPlacedFeatures.*;

public class AtmosphericGeneration {

	public static void rainforest(BiomeGenerationSettings.Builder generation, boolean basin, boolean sparse) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addMossyStoneBlock(generation);
		BiomeDefaultFeatures.addSavannaGrass(generation);
		BiomeDefaultFeatures.addForestFlowers(generation);
		BiomeDefaultFeatures.addFerns(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		BiomeDefaultFeatures.addJungleGrass(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, PODZOL.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PASSION_VINES.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, MONKEY_BRUSH.key());

		if (!basin) {
			if (!sparse) {
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_RAINFOREST.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, BUSHES_RAINFOREST.key());
			} else {
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_SPARSE_RAINFOREST.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, BUSHES_SPARSE_RAINFOREST.key());
			}

			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_WATER_HYACINTH.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_WATERLILY_RAINFOREST.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, AquaticPlacements.SEAGRASS_SWAMP);
		} else {
			generation.addFeature(Decoration.VEGETAL_DECORATION, BUSHES_RAINFOREST.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, AquaticPlacements.SEAGRASS_DEEP_WARM);
			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_WATERLILY_RAINFOREST_BASIN.key());
			if (!sparse) {
				generation.addFeature(Decoration.LOCAL_MODIFICATIONS, OCEAN_FLOOR_RAISER.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_RAINFOREST_BASIN.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_WATER_HYACINTH.key());
			} else {
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_SPARSE_RAINFOREST_BASIN.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_WATER_HYACINTH_SPARSE.key());
			}
		}
	}

	public static void dunes(BiomeGenerationSettings.Builder generation, boolean rocky, boolean variant) {
		BiomeDefaultFeatures.addFossilDecoration(generation);
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_DEAD_BUSH_2);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ARID_SPROUTS.key());

		if (!rocky) {
			if (!variant) {
				generation.addFeature(Decoration.LOCAL_MODIFICATIONS, DUNE_ROCK.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_YUCCA_FLOWER.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ALOE_VERA.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_BARREL_CACTUS_DUNES.key());
			} else {
				generation.addFeature(Decoration.LOCAL_MODIFICATIONS, DUNE_ROCK_EXTRA.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_MELON_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, FLOWER_FLOURISHING_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_DUNE_GRASS.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, FLOURISHING_DUNES_YUCCA_TREES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_FLOURISHING_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_YUCCA_FLOWER_EXTRA.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ALOE_VERA_EXTRA.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_BARREL_CACTUS_FLOURISHING_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_AGAVE_LARGE.key());
			}
		} else {
			if (!variant) {
				generation.addFeature(Decoration.LOCAL_MODIFICATIONS, DUNE_ROCK_MANY.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_ROCKY_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ALOE_VERA.key());
			} else {
				generation.addFeature(Decoration.LOCAL_MODIFICATIONS, DUNE_ROCK.key());
				generation.addFeature(Decoration.UNDERGROUND_DECORATION, FOSSIL_DUNES.key());
				generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_PETRIFIED_DUNES.key());
			}
			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_BARREL_CACTUS_ROCKY_DUNES.key());
		}
	}

	public static void spinyThicket(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, COARSE_DIRT.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_DEAD_BUSH_BADLANDS);
		BiomeDefaultFeatures.addSavannaExtraGrass(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_CACTUS_SPINY_THICKET.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_CACTUS_SPINIER_THICKET.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_SPINY_THICKET.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_FLOURISHING_DUNES.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_BARREL_CACTUS_SPINY_THICKET.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, SINGLE_YUCCA_FLOWER.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_AGAVE_LARGE.key());
	}

	public static void scrubland(BiomeGenerationSettings.Builder generation, boolean snowy) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, !snowy ? VegetationPlacements.PATCH_DEAD_BUSH_BADLANDS : PATCH_DEAD_BUSH_LAUREL_FOREST.key());
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);
		if (!snowy) {
			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ARID_SPROUTS.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_SCRUBLAND.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, FLOWER_SCRUBLAND.key());
		} else {
			generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_ARID_SPROUTS_RARE.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_SCRUBLAND_SNOWY.key());
			generation.addFeature(Decoration.VEGETAL_DECORATION, FLOWER_SCRUBLAND_RARE.key());
		}
		generation.addFeature(Decoration.VEGETAL_DECORATION, DRAGON_ROOTS.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_CACTUS_SCRUBLAND.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_BARREL_CACTUS_SCRUBLAND.key());
	}

	public static void aspenParkland(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		BiomeDefaultFeatures.addDefaultFlowers(generation);
		BiomeDefaultFeatures.addShatteredSavannaGrass(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

		generation.addFeature(Decoration.VEGETAL_DECORATION, CRUSTOSE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_ASPEN_PARKLAND.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, FALLEN_CRUSTOSE_LOG.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, SINGLE_AGAVE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_AGAVE_LARGE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_GOLDEN_GROWTHS.key());
	}

	public static void kousaJungle(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addMossyStoneBlock(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		BiomeDefaultFeatures.addDefaultFlowers(generation);
		BiomeDefaultFeatures.addTaigaGrass(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_LARGE_FERN_KOUSA.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, CURRANT.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, SNOWY_BAMBOO.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, BIRCH_BUSH.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_KOUSA_JUNGLE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PASSION_VINES.key());
	}

	public static void grimwoods(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, COARSE_DIRT.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_DEAD_BUSH_BADLANDS);
		BiomeDefaultFeatures.addSavannaExtraGrass(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_GRIMWOODS.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, OMINOUS_BLOCK.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, DEAD_CURRANT.key());
	}

	public static void laurelForest(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addSavannaGrass(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		BiomeDefaultFeatures.addDefaultFlowers(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, COARSE_DIRT_LAUREL_FOREST.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_DEAD_BUSH_LAUREL_FOREST.key());
		BiomeDefaultFeatures.addForestGrass(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_LAUREL_FOREST_GIANT.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_LAUREL_FOREST_LARGE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, TREES_LAUREL_FOREST.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, OAKS_LAUREL.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_AGAVE_LARGE.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_LARGE_FERN_KOUSA.key());
		generation.addFeature(Decoration.VEGETAL_DECORATION, PATCH_GRASS_LAUREL_FOREST.key());
	}

	public static void hotSprings(BiomeGenerationSettings.Builder generation) {
		OverworldBiomes.globalOverworldGeneration(generation);
		BiomeDefaultFeatures.addDefaultOres(generation);
		BiomeDefaultFeatures.addDefaultSoftDisks(generation);
		BiomeDefaultFeatures.addDefaultMushrooms(generation);
		BiomeDefaultFeatures.addDefaultExtraVegetation(generation);
		BiomeDefaultFeatures.addFerns(generation);
		BiomeDefaultFeatures.addTaigaTrees(generation);
		BiomeDefaultFeatures.addGiantTaigaVegetation(generation);
		BiomeDefaultFeatures.addCommonBerryBushes(generation);
		generation.addFeature(Decoration.VEGETAL_DECORATION, VegetationPlacements.TREES_OLD_GROWTH_SPRUCE_TAIGA);
		generation.addFeature(Decoration.VEGETAL_DECORATION, HOT_SPRINGS_ROCK.key());
	}
}
