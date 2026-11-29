package me.jddev0.ep.datagen;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import me.jddev0.ep.registry.tags.CommonBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, EPAPI.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider lookupProvider) {
        buildTag(BlockTags.MINEABLE_WITH_AXE).
                add(EPBlocks.SAWDUST_BLOCK);

        buildTag(BlockTags.PREVENT_MOB_SPAWNING_INSIDE).
                add(
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT
                );

        buildTag(BlockTags.MINEABLE_WITH_PICKAXE).
                add(
                        EPBlocks.SILICON_BLOCK,
                        EPBlocks.TIN_BLOCK,
                        EPBlocks.STEEL_BLOCK,
                        EPBlocks.ADVANCED_ALLOY_BLOCK,

                        EPBlocks.TIN_ORE,
                        EPBlocks.DEEPSLATE_TIN_ORE,

                        EPBlocks.RAW_TIN_BLOCK,

                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT,
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.BASIC_ITEM_CONVEYOR_BELT_MERGER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_MERGER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_MERGER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_MERGER,

                        EPBlocks.COPPER_FLUID_PIPE,
                        EPBlocks.IRON_FLUID_PIPE,
                        EPBlocks.GOLDEN_FLUID_PIPE,
                        EPBlocks.STEEL_FLUID_PIPE,
                        EPBlocks.PRESSURIZED_FLUID_PIPE,

                        EPBlocks.FLUID_TANK_SMALL,
                        EPBlocks.FLUID_TANK_MEDIUM,
                        EPBlocks.FLUID_TANK_LARGE,

                        EPBlocks.XP_STORAGE_TINY,
                        EPBlocks.XP_STORAGE_SMALL,
                        EPBlocks.XP_STORAGE_MEDIUM,
                        EPBlocks.XP_STORAGE_LARGE,
                        EPBlocks.XP_STORAGE_GIANT,

                        EPBlocks.ITEM_SILO_TINY,
                        EPBlocks.ITEM_SILO_SMALL,
                        EPBlocks.ITEM_SILO_MEDIUM,
                        EPBlocks.ITEM_SILO_LARGE,
                        EPBlocks.ITEM_SILO_GIANT,

                        EPBlocks.AUTO_CRAFTER,
                        EPBlocks.ADVANCED_AUTO_CRAFTER,
                        EPBlocks.ELITE_AUTO_CRAFTER,

                        EPBlocks.PRESS_MOLD_MAKER,

                        EPBlocks.ALLOY_FURNACE,

                        EPBlocks.CHARGER,
                        EPBlocks.ADVANCED_CHARGER,
                        EPBlocks.ELITE_CHARGER,

                        EPBlocks.UNCHARGER,
                        EPBlocks.ADVANCED_UNCHARGER,
                        EPBlocks.ELITE_UNCHARGER,

                        EPBlocks.MINECART_CHARGER,
                        EPBlocks.ADVANCED_MINECART_CHARGER,
                        EPBlocks.ELITE_MINECART_CHARGER,

                        EPBlocks.MINECART_UNCHARGER,
                        EPBlocks.ADVANCED_MINECART_UNCHARGER,
                        EPBlocks.ELITE_MINECART_UNCHARGER,

                        EPBlocks.SOLAR_PANEL_1,
                        EPBlocks.SOLAR_PANEL_2,
                        EPBlocks.SOLAR_PANEL_3,
                        EPBlocks.SOLAR_PANEL_4,
                        EPBlocks.SOLAR_PANEL_5,
                        EPBlocks.SOLAR_PANEL_6,
                        EPBlocks.SOLAR_PANEL_7,

                        EPBlocks.COAL_ENGINE,

                        EPBlocks.HEAT_GENERATOR,

                        EPBlocks.THERMAL_GENERATOR,

                        EPBlocks.POWERED_FURNACE,
                        EPBlocks.ADVANCED_POWERED_FURNACE,
                        EPBlocks.ELITE_POWERED_FURNACE,

                        EPBlocks.LV_TRANSFORMER_1_TO_N,
                        EPBlocks.LV_TRANSFORMER_3_TO_3,
                        EPBlocks.LV_TRANSFORMER_N_TO_1,
                        EPBlocks.MV_TRANSFORMER_1_TO_N,
                        EPBlocks.MV_TRANSFORMER_3_TO_3,
                        EPBlocks.MV_TRANSFORMER_N_TO_1,
                        EPBlocks.HV_TRANSFORMER_1_TO_N,
                        EPBlocks.HV_TRANSFORMER_3_TO_3,
                        EPBlocks.HV_TRANSFORMER_N_TO_1,
                        EPBlocks.EHV_TRANSFORMER_1_TO_N,
                        EPBlocks.EHV_TRANSFORMER_3_TO_3,
                        EPBlocks.EHV_TRANSFORMER_N_TO_1,
                        EPBlocks.UHV_TRANSFORMER_1_TO_N,
                        EPBlocks.UHV_TRANSFORMER_3_TO_3,
                        EPBlocks.UHV_TRANSFORMER_N_TO_1,

                        EPBlocks.CONFIGURABLE_LV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_MV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_HV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_EHV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_UHV_TRANSFORMER,

                        EPBlocks.BATTERY_BOX,
                        EPBlocks.ADVANCED_BATTERY_BOX,
                        EPBlocks.ELITE_BATTERY_BOX,

                        EPBlocks.CRUSHER,
                        EPBlocks.ADVANCED_CRUSHER,

                        EPBlocks.PULVERIZER,
                        EPBlocks.ADVANCED_PULVERIZER,

                        EPBlocks.SAWMILL,

                        EPBlocks.COMPRESSOR,

                        EPBlocks.METAL_PRESS,

                        EPBlocks.AUTO_PRESS_MOLD_MAKER,

                        EPBlocks.AUTO_STONECUTTER,

                        EPBlocks.ASSEMBLING_MACHINE,

                        EPBlocks.INDUCTION_SMELTER,

                        EPBlocks.PLANT_GROWTH_CHAMBER,

                        EPBlocks.BLOCK_PLACER,

                        EPBlocks.FLUID_FILLER,

                        EPBlocks.FLUID_DRAINER,

                        EPBlocks.FLUID_PUMP,
                        EPBlocks.ADVANCED_FLUID_PUMP,

                        EPBlocks.DRAIN,

                        EPBlocks.XP_DRAIN,

                        EPBlocks.FLUID_FREEZER,
                        EPBlocks.STONE_LIQUEFIER,
                        EPBlocks.STONE_SOLIDIFIER,

                        EPBlocks.FILTRATION_PLANT,

                        EPBlocks.FLUID_TRANSPOSER,

                        EPBlocks.LIGHTNING_GENERATOR,

                        EPBlocks.ENERGIZER,

                        EPBlocks.CHARGING_STATION,

                        EPBlocks.CRYSTAL_GROWTH_CHAMBER,

                        EPBlocks.WEATHER_CONTROLLER,

                        EPBlocks.TIME_CONTROLLER,

                        EPBlocks.TELEPORTER,

                        EPBlocks.BASIC_MACHINE_FRAME,
                        EPBlocks.HARDENED_MACHINE_FRAME,
                        EPBlocks.ADVANCED_MACHINE_FRAME,
                        EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME,
                        EPBlocks.ELITE_MACHINE_FRAME
                );

        buildTag(BlockTags.NEEDS_STONE_TOOL).
                add(
                        EPBlocks.SILICON_BLOCK,
                        EPBlocks.TIN_BLOCK,
                        EPBlocks.STEEL_BLOCK,
                        EPBlocks.ADVANCED_ALLOY_BLOCK,

                        EPBlocks.TIN_ORE,
                        EPBlocks.DEEPSLATE_TIN_ORE,

                        EPBlocks.RAW_TIN_BLOCK,

                        //Basic Item Conveyor Belts and Belt Machines do not require stone tools
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_LOADER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SORTER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SWITCH,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SPLITTER,
                        EPBlocks.FAST_ITEM_CONVEYOR_BELT_MERGER,
                        EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_MERGER,
                        EPBlocks.TURBO_ITEM_CONVEYOR_BELT_MERGER,

                        EPBlocks.COPPER_FLUID_PIPE,
                        EPBlocks.IRON_FLUID_PIPE,
                        EPBlocks.GOLDEN_FLUID_PIPE,
                        EPBlocks.STEEL_FLUID_PIPE,
                        EPBlocks.PRESSURIZED_FLUID_PIPE,

                        EPBlocks.FLUID_TANK_SMALL,
                        EPBlocks.FLUID_TANK_MEDIUM,
                        EPBlocks.FLUID_TANK_LARGE,

                        EPBlocks.XP_STORAGE_TINY,
                        EPBlocks.XP_STORAGE_SMALL,
                        EPBlocks.XP_STORAGE_MEDIUM,
                        EPBlocks.XP_STORAGE_LARGE,
                        EPBlocks.XP_STORAGE_GIANT,

                        EPBlocks.ITEM_SILO_TINY,
                        EPBlocks.ITEM_SILO_SMALL,
                        EPBlocks.ITEM_SILO_MEDIUM,
                        EPBlocks.ITEM_SILO_LARGE,
                        EPBlocks.ITEM_SILO_GIANT,

                        EPBlocks.AUTO_CRAFTER,
                        EPBlocks.ADVANCED_AUTO_CRAFTER,
                        EPBlocks.ELITE_AUTO_CRAFTER,

                        EPBlocks.CHARGER,
                        EPBlocks.ADVANCED_CHARGER,
                        EPBlocks.ELITE_CHARGER,

                        EPBlocks.UNCHARGER,
                        EPBlocks.ADVANCED_UNCHARGER,
                        EPBlocks.ELITE_UNCHARGER,

                        EPBlocks.MINECART_CHARGER,
                        EPBlocks.ADVANCED_MINECART_CHARGER,
                        EPBlocks.ELITE_MINECART_CHARGER,

                        EPBlocks.MINECART_UNCHARGER,
                        EPBlocks.ADVANCED_MINECART_UNCHARGER,
                        EPBlocks.ELITE_MINECART_UNCHARGER,

                        EPBlocks.SOLAR_PANEL_1,
                        EPBlocks.SOLAR_PANEL_2,
                        EPBlocks.SOLAR_PANEL_3,
                        EPBlocks.SOLAR_PANEL_4,
                        EPBlocks.SOLAR_PANEL_5,
                        EPBlocks.SOLAR_PANEL_6,
                        EPBlocks.SOLAR_PANEL_7,

                        EPBlocks.COAL_ENGINE,

                        EPBlocks.HEAT_GENERATOR,

                        EPBlocks.THERMAL_GENERATOR,

                        EPBlocks.POWERED_FURNACE,
                        EPBlocks.ADVANCED_POWERED_FURNACE,
                        EPBlocks.ELITE_POWERED_FURNACE,

                        EPBlocks.LV_TRANSFORMER_1_TO_N,
                        EPBlocks.LV_TRANSFORMER_3_TO_3,
                        EPBlocks.LV_TRANSFORMER_N_TO_1,
                        EPBlocks.MV_TRANSFORMER_1_TO_N,
                        EPBlocks.MV_TRANSFORMER_3_TO_3,
                        EPBlocks.MV_TRANSFORMER_N_TO_1,
                        EPBlocks.HV_TRANSFORMER_1_TO_N,
                        EPBlocks.HV_TRANSFORMER_3_TO_3,
                        EPBlocks.HV_TRANSFORMER_N_TO_1,
                        EPBlocks.EHV_TRANSFORMER_1_TO_N,
                        EPBlocks.EHV_TRANSFORMER_3_TO_3,
                        EPBlocks.EHV_TRANSFORMER_N_TO_1,
                        EPBlocks.UHV_TRANSFORMER_1_TO_N,
                        EPBlocks.UHV_TRANSFORMER_3_TO_3,
                        EPBlocks.UHV_TRANSFORMER_N_TO_1,

                        EPBlocks.CONFIGURABLE_LV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_MV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_HV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_EHV_TRANSFORMER,
                        EPBlocks.CONFIGURABLE_UHV_TRANSFORMER,

                        EPBlocks.BATTERY_BOX,
                        EPBlocks.ADVANCED_BATTERY_BOX,
                        EPBlocks.ELITE_BATTERY_BOX,

                        EPBlocks.CRUSHER,
                        EPBlocks.ADVANCED_CRUSHER,

                        EPBlocks.PULVERIZER,
                        EPBlocks.ADVANCED_PULVERIZER,

                        EPBlocks.SAWMILL,

                        EPBlocks.COMPRESSOR,

                        EPBlocks.METAL_PRESS,

                        EPBlocks.AUTO_PRESS_MOLD_MAKER,

                        EPBlocks.AUTO_STONECUTTER,

                        EPBlocks.ASSEMBLING_MACHINE,

                        EPBlocks.INDUCTION_SMELTER,

                        EPBlocks.PLANT_GROWTH_CHAMBER,

                        EPBlocks.BLOCK_PLACER,

                        EPBlocks.FLUID_FILLER,

                        EPBlocks.FLUID_DRAINER,

                        EPBlocks.FLUID_PUMP,
                        EPBlocks.ADVANCED_FLUID_PUMP,

                        EPBlocks.DRAIN,

                        EPBlocks.XP_DRAIN,

                        EPBlocks.FLUID_FREEZER,
                        EPBlocks.STONE_LIQUEFIER,
                        EPBlocks.STONE_SOLIDIFIER,

                        EPBlocks.FILTRATION_PLANT,

                        EPBlocks.FLUID_TRANSPOSER,

                        EPBlocks.LIGHTNING_GENERATOR,

                        EPBlocks.ENERGIZER,

                        EPBlocks.CHARGING_STATION,

                        EPBlocks.CRYSTAL_GROWTH_CHAMBER,

                        EPBlocks.WEATHER_CONTROLLER,

                        EPBlocks.TIME_CONTROLLER,

                        EPBlocks.TELEPORTER,

                        EPBlocks.BASIC_MACHINE_FRAME,
                        EPBlocks.HARDENED_MACHINE_FRAME,
                        EPBlocks.ADVANCED_MACHINE_FRAME,
                        EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME,
                        EPBlocks.ELITE_MACHINE_FRAME
                );

        buildTag(Tags.Blocks.ORES).
                addTag(CommonBlockTags.ORES_TIN);
        buildTag(CommonBlockTags.ORES_TIN).
                add(EPBlocks.TIN_ORE,
                        EPBlocks.DEEPSLATE_TIN_ORE);

        buildTag(Tags.Blocks.ORES_IN_GROUND_STONE).
                add(EPBlocks.TIN_ORE);
        buildTag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).
                add(EPBlocks.DEEPSLATE_TIN_ORE);

        buildTag(Tags.Blocks.STORAGE_BLOCKS).
                addTag(CommonBlockTags.STORAGE_BLOCKS_SILICON).
                addTag(CommonBlockTags.STORAGE_BLOCKS_TIN).
                addTag(CommonBlockTags.STORAGE_BLOCKS_STEEL).
                addTag(CommonBlockTags.STORAGE_BLOCKS_ADVANCED_ALLOY).
                addTag(CommonBlockTags.STORAGE_BLOCKS_RAW_TIN);
        buildTag(CommonBlockTags.STORAGE_BLOCKS_SILICON).
                add(EPBlocks.SILICON_BLOCK);
        buildTag(CommonBlockTags.STORAGE_BLOCKS_TIN).
                add(EPBlocks.TIN_BLOCK);
        buildTag(CommonBlockTags.STORAGE_BLOCKS_STEEL).
                add(EPBlocks.STEEL_BLOCK);
        buildTag(CommonBlockTags.STORAGE_BLOCKS_ADVANCED_ALLOY).
                add(EPBlocks.ADVANCED_ALLOY_BLOCK);
        buildTag(CommonBlockTags.STORAGE_BLOCKS_RAW_TIN).
                add(EPBlocks.RAW_TIN_BLOCK);

        buildTag(BlockTags.DRAGON_IMMUNE).
                add(EPBlocks.CREATIVE_FLUID_TANK,
                        EPBlocks.CREATIVE_ITEM_SILO,
                        EPBlocks.CREATIVE_BATTERY_BOX);

        buildTag(BlockTags.WITHER_IMMUNE).
                add(EPBlocks.CREATIVE_FLUID_TANK,
                        EPBlocks.CREATIVE_ITEM_SILO,
                        EPBlocks.CREATIVE_BATTERY_BOX);
    }

    private TagBuilderFix buildTag(final TagKey<Block> tagKey) {
        return new TagBuilderFix(tag(tagKey));
    }

    public final static class TagBuilderFix {
        private final IntrinsicTagAppender<Block> tagAppender;

        public TagBuilderFix(IntrinsicTagAppender<Block> tagAppender) {
            this.tagAppender = tagAppender;
        }

        public TagBuilderFix add(final Block element) {
            tagAppender.add(element);

            return this;
        }

        public TagBuilderFix add(final Supplier<? extends Block> element) {
            add(element.get());

            return this;
        }

        public TagBuilderFix add(final Block... element) {
            Arrays.stream(element).forEach(this::add);

            return this;
        }

        @SafeVarargs
        public final TagBuilderFix add(final Supplier<? extends Block>... element) {
            Arrays.stream(element).forEach(this::add);

            return this;
        }

        public TagBuilderFix addTag(final TagKey<Block> tag) {
            tagAppender.addTag(tag);

            return this;
        }

        public TagBuilderFix addOptionalTag(final TagKey<Block> tag) {
            tagAppender.addOptionalTag(tag);

            return this;
        }
    }
}
