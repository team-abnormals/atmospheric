package com.teamabnormals.atmospheric.core.other.tags;

import com.teamabnormals.atmospheric.core.Atmospheric;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class AtmosphericBlockTags {
	public static final TagKey<Block> ROSEWOOD_LOGS = blockTag("rosewood_logs");
	public static final TagKey<Block> MORADO_LOGS = blockTag("morado_logs");
	public static final TagKey<Block> YUCCA_LOGS = blockTag("yucca_logs");
	public static final TagKey<Block> ASPEN_LOGS = blockTag("aspen_logs");
	public static final TagKey<Block> KOUSA_LOGS = blockTag("kousa_logs");
	public static final TagKey<Block> GRIMWOOD_LOGS = blockTag("grimwood_logs");
	public static final TagKey<Block> LAUREL_LOGS = blockTag("laurel_logs");

	public static final TagKey<Block> CANDLE_YUCCA_GATEAUS = blockTag("candle_yucca_gateaus");
	public static final TagKey<Block> DROPS_YUCCA_GATEAU_SLICE = TagUtil.blockTag("abnormals_delight", "drops_yucca_gateau_slice");

	public static final TagKey<Block> TRAVERTINE = blockTag("travertine");
	public static final TagKey<Block> MONKEY_BRUSH_PLACEABLE = blockTag("monkey_brush_placeable");
	public static final TagKey<Block> PASSION_VINE_GROWABLE_ON = blockTag("passion_vine_growable_on");
	public static final TagKey<Block> ALOE_PLACEABLE = blockTag("aloe_placeable");
	public static final TagKey<Block> TALL_ALOE_GROWABLE_ON = blockTag("tall_aloe_growable_on");
	public static final TagKey<Block> DESERT_PLANT_PLACEABLE = blockTag("desert_plant_placeable");
	public static final TagKey<Block> YUCCA_FLOWER_PLACEABLE = blockTag("yucca_flower_placeable");
	public static final TagKey<Block> BARREL_CACTUS_PLACEABLE = blockTag("barrel_cactus_placeable");
	public static final TagKey<Block> SNOWY_BAMBOO_PLANTABLE_ON = blockTag("snowy_bamboo_plantable_on");
	public static final TagKey<Block> GOLDEN_GROWTHS_PLACEABLE = blockTag("golden_growths_placeable");
	public static final TagKey<Block> ORANGES = blockTag("oranges");
	public static final TagKey<Block> MONKEY_BRUSH = blockTag("monkey_brush");
	public static final TagKey<Block> COCHINEALS_CAN_FEED_ON = blockTag("cochineals_can_feed_on");
	public static final TagKey<Block> CRUSTOSE_CANNOT_SPREAD_UNDER = blockTag("crustose_cannot_spread_under");
	public static final TagKey<Block> CAMEL_ARID_SAND_STEP_SOUND_BLOCKS = blockTag("camel_arid_sand_step_sound_blocks");

	public static final TagKey<Block> MINEABLE_WITH_KNIFE = TagUtil.blockTag("farmersdelight", "mineable/knife");

	public static final TagKey<Block> SUPPORT_OVERRIDE_CACTUS_FLOWER = TagUtil.blockTag("minecraft", "support_override_cactus_flower");

	private static TagKey<Block> blockTag(String name) {
		return TagUtil.blockTag(Atmospheric.MOD_ID, name);
	}
}