package me.jddev0.ep;

import me.jddev0.ep.block.EPBlocks;
import me.jddev0.ep.block.behavior.ModBlockBehaviors;
import me.jddev0.ep.block.entity.EPBlockEntities;
import me.jddev0.ep.component.EPDataComponentTypes;
import me.jddev0.ep.config.ModConfigs;
import me.jddev0.ep.entity.EPEntityTypes;
import me.jddev0.ep.event.PlayerInteractHandler;
import me.jddev0.ep.event.ServerStartingHandler;
import me.jddev0.ep.fluid.EPFluids;
import me.jddev0.ep.integration.cctweaked.EnergizedPowerCCTweakedIntegration;
import me.jddev0.ep.integration.cctweaked.EnergizedPowerCCTweakedUtils;
import me.jddev0.ep.integration.jei.EnergizedPowerJEIUtils;
import me.jddev0.ep.integration.rei.EnergizedPowerREIUtils;
import me.jddev0.ep.integration.rrv.EnergizedPowerRRVUtils;
import me.jddev0.ep.item.*;
import me.jddev0.ep.machine.tier.BatteryTier;
import me.jddev0.ep.networking.ModMessages;
import me.jddev0.ep.recipe.*;
import me.jddev0.ep.registry.EPRegistries;
import me.jddev0.ep.screen.EPMenuTypes;
import me.jddev0.ep.villager.EPPoiTypes;
import me.jddev0.ep.villager.EPVillagerProfessions;
import me.jddev0.ep.world.EPLootContextParamSets;
import me.jddev0.ep.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import java.util.function.Consumer;

public class EnergizedPowerMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfigs.registerConfigs(true);

        EPDataComponentTypes.register();
        EPLootContextParamSets.register();

        EPRegistries.register();

        EPItems.register();
        EPBlocks.register();
        EPBlockEntities.register();
        EPRecipes.register();
        EPMenuTypes.register();
        EPPoiTypes.register();
        EPVillagerProfessions.register();
        EPEntityTypes.register();

        EPFluids.register();

        ModBlockBehaviors.register();

        EPCreativeModeTab.register();
        addCreativeTab();

        ModWorldGeneration.register();

        ModMessages.registerTypedPayloads();
        ModMessages.registerPacketsC2S();

        PlayerInteractHandler.EVENT.register(new PlayerInteractHandler());
        ServerLifecycleEvents.SERVER_STARTING.register(new ServerStartingHandler());

        FlammableBlockRegistry.getDefaultInstance().add(EPBlocks.SAWDUST_BLOCK, 5, 20);

        if(EnergizedPowerCCTweakedUtils.isCCTweakedAvailable())
            EnergizedPowerCCTweakedIntegration.register();

        if(EnergizedPowerJEIUtils.isJEIAvailable() || EnergizedPowerREIUtils.isREIAvailable() || EnergizedPowerRRVUtils.isRRVAvailable()) {
            RecipeSynchronization.synchronizeRecipeSerializer(ChargerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(CrusherRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(PulverizerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(SawmillRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(CompressorRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(MetalPressRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(AssemblingMachineRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(PlantGrowthChamberRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(PlantGrowthChamberFertilizerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(PlantGrowthChamberSoilRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(EnergizerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(CrystalGrowthChamberRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(PressMoldMakerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(AlloyFurnaceRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(FluidFreezerRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(StoneLiquefierRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(StoneSolidifierRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(FiltrationPlantRecipe.Serializer.INSTANCE);
            RecipeSynchronization.synchronizeRecipeSerializer(FluidTransposerRecipe.Serializer.INSTANCE);

            //Special crafting recipes must be synced manually in Fabric
            RecipeSynchronization.synchronizeRecipeSerializer(FarmlandCraftingRecipe.SERIALIZER);
        }
    }

    private ItemStack getChargedItemStack(Item item, long energy) {
        ItemStack itemStack = new ItemStack(item);
        itemStack.set(EPDataComponentTypes.ENERGY, energy);

        return itemStack;
    }

    private void addEmptyAndFullyChargedItem(CreativeTabEntriesHelper event, Item item, long capacity) {
        event.accept(item);
        event.accept(getChargedItemStack(item, capacity));
    }

    private void addCreativeTab() {
        addCreativeTabFor(EPCreativeModeTab.ENERGIZED_POWER_TAB_REG_KEY, event -> {
            event.accept(EPItems.ENERGIZED_POWER_BOOK);
            addEmptyAndFullyChargedItem(event, EPItems.ENERGY_ANALYZER, EnergyAnalyzerItem.ENERGY_CAPACITY);
            addEmptyAndFullyChargedItem(event, EPItems.FLUID_ANALYZER, FluidAnalyzerItem.ENERGY_CAPACITY);

            event.accept(EPItems.WOODEN_HAMMER);
            event.accept(EPItems.STONE_HAMMER);
            event.accept(EPItems.COPPER_HAMMER);
            event.accept(EPItems.IRON_HAMMER);
            event.accept(EPItems.GOLDEN_HAMMER);
            event.accept(EPItems.DIAMOND_HAMMER);
            event.accept(EPItems.NETHERITE_HAMMER);

            event.accept(EPItems.CUTTER);

            event.accept(EPItems.WRENCH);

            event.accept(EPItems.MACHINE_CONFIGURATOR);

            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM);
            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_LOADER_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_LOADER_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_LOADER_ITEM);
            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SORTER_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SORTER_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SORTER_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SORTER_ITEM);
            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SWITCH_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SWITCH_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SWITCH_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SWITCH_ITEM);
            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SPLITTER_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SPLITTER_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SPLITTER_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SPLITTER_ITEM);
            event.accept(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_MERGER_ITEM);
            event.accept(EPBlocks.FAST_ITEM_CONVEYOR_BELT_MERGER_ITEM);
            event.accept(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_MERGER_ITEM);
            event.accept(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_MERGER_ITEM);

            event.accept(EPBlocks.ITEM_SILO_TINY_ITEM);
            event.accept(EPBlocks.ITEM_SILO_SMALL_ITEM);
            event.accept(EPBlocks.ITEM_SILO_MEDIUM_ITEM);
            event.accept(EPBlocks.ITEM_SILO_LARGE_ITEM);
            event.accept(EPBlocks.ITEM_SILO_GIANT_ITEM);
            event.accept(EPBlocks.CREATIVE_ITEM_SILO_ITEM);

            event.accept(EPBlocks.COPPER_FLUID_PIPE_ITEM);
            event.accept(EPBlocks.IRON_FLUID_PIPE_ITEM);
            event.accept(EPBlocks.GOLDEN_FLUID_PIPE_ITEM);
            event.accept(EPBlocks.STEEL_FLUID_PIPE_ITEM);
            event.accept(EPBlocks.PRESSURIZED_FLUID_PIPE_ITEM);

            event.accept(EPBlocks.TIN_CABLE_ITEM);
            event.accept(EPBlocks.COPPER_CABLE_ITEM);
            event.accept(EPBlocks.GOLD_CABLE_ITEM);
            event.accept(EPBlocks.ENERGIZED_COPPER_CABLE_ITEM);
            event.accept(EPBlocks.ENERGIZED_GOLD_CABLE_ITEM);
            event.accept(EPBlocks.ENERGIZED_CRYSTAL_MATRIX_CABLE_ITEM);
            event.accept(EPBlocks.SUPERCONDUCTIVE_CABLE_ITEM);

            event.accept(EPBlocks.LV_TRANSFORMER_1_TO_N_ITEM);
            event.accept(EPBlocks.LV_TRANSFORMER_3_TO_3_ITEM);
            event.accept(EPBlocks.LV_TRANSFORMER_N_TO_1_ITEM);
            event.accept(EPBlocks.CONFIGURABLE_LV_TRANSFORMER_ITEM);
            event.accept(EPBlocks.MV_TRANSFORMER_1_TO_N_ITEM);
            event.accept(EPBlocks.MV_TRANSFORMER_3_TO_3_ITEM);
            event.accept(EPBlocks.MV_TRANSFORMER_N_TO_1_ITEM);
            event.accept(EPBlocks.CONFIGURABLE_MV_TRANSFORMER_ITEM);
            event.accept(EPBlocks.HV_TRANSFORMER_1_TO_N_ITEM);
            event.accept(EPBlocks.HV_TRANSFORMER_3_TO_3_ITEM);
            event.accept(EPBlocks.HV_TRANSFORMER_N_TO_1_ITEM);
            event.accept(EPBlocks.CONFIGURABLE_HV_TRANSFORMER_ITEM);
            event.accept(EPBlocks.EHV_TRANSFORMER_1_TO_N_ITEM);
            event.accept(EPBlocks.EHV_TRANSFORMER_3_TO_3_ITEM);
            event.accept(EPBlocks.EHV_TRANSFORMER_N_TO_1_ITEM);
            event.accept(EPBlocks.CONFIGURABLE_EHV_TRANSFORMER_ITEM);
            event.accept(EPBlocks.UHV_TRANSFORMER_1_TO_N_ITEM);
            event.accept(EPBlocks.UHV_TRANSFORMER_3_TO_3_ITEM);
            event.accept(EPBlocks.UHV_TRANSFORMER_N_TO_1_ITEM);
            event.accept(EPBlocks.CONFIGURABLE_UHV_TRANSFORMER_ITEM);

            event.accept(EPBlocks.PRESS_MOLD_MAKER_ITEM);
            event.accept(EPBlocks.ALLOY_FURNACE_ITEM);

            event.accept(EPBlocks.COAL_ENGINE_ITEM);
            event.accept(EPBlocks.HEAT_GENERATOR_ITEM);
            event.accept(EPBlocks.THERMAL_GENERATOR_ITEM);
            event.accept(EPBlocks.LIGHTNING_GENERATOR_ITEM);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_1);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_2);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_3);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_4);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_5);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_6);
            event.accept(EPBlocks.SOLAR_PANEL_ITEM_7);

            event.accept(EPBlocks.BATTERY_BOX_ITEM);
            event.accept(EPBlocks.ADVANCED_BATTERY_BOX_ITEM);
            event.accept(EPBlocks.ELITE_BATTERY_BOX_ITEM);
            event.accept(EPBlocks.CREATIVE_BATTERY_BOX_ITEM);

            event.accept(EPBlocks.POWERED_LAMP_ITEM);
            event.accept(EPBlocks.POWERED_FURNACE_ITEM);
            event.accept(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM);
            event.accept(EPBlocks.ELITE_POWERED_FURNACE_ITEM);
            event.accept(EPBlocks.AUTO_CRAFTER_ITEM);
            event.accept(EPBlocks.ADVANCED_AUTO_CRAFTER_ITEM);
            event.accept(EPBlocks.ELITE_AUTO_CRAFTER_ITEM);
            event.accept(EPBlocks.CRUSHER_ITEM);
            event.accept(EPBlocks.ADVANCED_CRUSHER_ITEM);
            event.accept(EPBlocks.PULVERIZER_ITEM);
            event.accept(EPBlocks.ADVANCED_PULVERIZER_ITEM);
            event.accept(EPBlocks.SAWMILL_ITEM);
            event.accept(EPBlocks.COMPRESSOR_ITEM);
            event.accept(EPBlocks.METAL_PRESS_ITEM);
            event.accept(EPBlocks.AUTO_PRESS_MOLD_MAKER_ITEM);
            event.accept(EPBlocks.AUTO_STONECUTTER_ITEM);
            event.accept(EPBlocks.ASSEMBLING_MACHINE_ITEM);
            event.accept(EPBlocks.INDUCTION_SMELTER_ITEM);
            event.accept(EPBlocks.PLANT_GROWTH_CHAMBER_ITEM);
            event.accept(EPBlocks.FLUID_FREEZER_ITEM);
            event.accept(EPBlocks.STONE_LIQUEFIER_ITEM);
            event.accept(EPBlocks.STONE_SOLIDIFIER_ITEM);
            event.accept(EPBlocks.FILTRATION_PLANT_ITEM);
            event.accept(EPBlocks.FLUID_TRANSPOSER_ITEM);
            event.accept(EPBlocks.BLOCK_PLACER_ITEM);
            event.accept(EPBlocks.FLUID_TANK_SMALL_ITEM);
            event.accept(EPBlocks.FLUID_TANK_MEDIUM_ITEM);
            event.accept(EPBlocks.FLUID_TANK_LARGE_ITEM);
            event.accept(EPBlocks.CREATIVE_FLUID_TANK_ITEM);
            event.accept(EPBlocks.XP_STORAGE_TINY_ITEM);
            event.accept(EPBlocks.XP_STORAGE_SMALL_ITEM);
            event.accept(EPBlocks.XP_STORAGE_MEDIUM_ITEM);
            event.accept(EPBlocks.XP_STORAGE_LARGE_ITEM);
            event.accept(EPBlocks.XP_STORAGE_GIANT_ITEM);
            event.accept(EPBlocks.FLUID_FILLER_ITEM);
            event.accept(EPBlocks.FLUID_DRAINER_ITEM);
            event.accept(EPBlocks.FLUID_PUMP_ITEM);
            event.accept(EPBlocks.ADVANCED_FLUID_PUMP_ITEM);
            event.accept(EPBlocks.DRAIN_ITEM);
            event.accept(EPBlocks.XP_DRAIN_ITEM);
            event.accept(EPBlocks.CHARGER_ITEM);
            event.accept(EPBlocks.ADVANCED_CHARGER_ITEM);
            event.accept(EPBlocks.ELITE_CHARGER_ITEM);
            event.accept(EPBlocks.UNCHARGER_ITEM);
            event.accept(EPBlocks.ADVANCED_UNCHARGER_ITEM);
            event.accept(EPBlocks.ELITE_UNCHARGER_ITEM);
            event.accept(EPBlocks.MINECART_CHARGER_ITEM);
            event.accept(EPBlocks.ADVANCED_MINECART_CHARGER_ITEM);
            event.accept(EPBlocks.ELITE_MINECART_CHARGER_ITEM);
            event.accept(EPBlocks.MINECART_UNCHARGER_ITEM);
            event.accept(EPBlocks.ADVANCED_MINECART_UNCHARGER_ITEM);
            event.accept(EPBlocks.ELITE_MINECART_UNCHARGER_ITEM);

            event.accept(EPBlocks.ENERGIZER_ITEM);
            event.accept(EPBlocks.CHARGING_STATION_ITEM);
            event.accept(EPBlocks.CRYSTAL_GROWTH_CHAMBER);

            event.accept(EPBlocks.WEATHER_CONTROLLER_ITEM);
            event.accept(EPBlocks.TIME_CONTROLLER_ITEM);
            event.accept(EPBlocks.TELEPORTER_ITEM);

            addEmptyAndFullyChargedItem(event, EPItems.INVENTORY_COAL_ENGINE, InventoryCoalEngineItem.CAPACITY);
            event.accept(EPItems.INVENTORY_CHARGER);

            addEmptyAndFullyChargedItem(event, EPItems.INVENTORY_TELEPORTER, InventoryTeleporterItem.CAPACITY);

            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_1, BatteryTier.BATTERY_1.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_2, BatteryTier.BATTERY_2.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_3, BatteryTier.BATTERY_3.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_4, BatteryTier.BATTERY_4.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_5, BatteryTier.BATTERY_5.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_6, BatteryTier.BATTERY_6.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_7, BatteryTier.BATTERY_7.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_8, BatteryTier.BATTERY_8.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_9, BatteryTier.BATTERY_9.getCapacity());
            addEmptyAndFullyChargedItem(event, EPItems.BATTERY_10, BatteryTier.BATTERY_10.getCapacity());
            event.accept(EPItems.CREATIVE_BATTERY);

            event.accept(EPItems.BATTERY_BOX_MINECART);
            event.accept(EPItems.ADVANCED_BATTERY_BOX_MINECART);
            event.accept(EPItems.ELITE_BATTERY_BOX_MINECART);

            event.accept(EPBlocks.BASIC_MACHINE_FRAME_ITEM);
            event.accept(EPBlocks.HARDENED_MACHINE_FRAME_ITEM);
            event.accept(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM);
            event.accept(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM);
            event.accept(EPBlocks.ELITE_MACHINE_FRAME_ITEM);

            event.accept(EPItems.BASIC_SOLAR_CELL);
            event.accept(EPItems.ADVANCED_SOLAR_CELL);
            event.accept(EPItems.REINFORCED_ADVANCED_SOLAR_CELL);
            event.accept(EPItems.ELITE_SOLAR_CELL);

            event.accept(EPItems.BASIC_CIRCUIT);
            event.accept(EPItems.ADVANCED_CIRCUIT);
            event.accept(EPItems.PROCESSING_UNIT);
            event.accept(EPItems.QUANTUM_PROCESSING_UNIT);

            event.accept(EPItems.TELEPORTER_PROCESSING_UNIT);
            event.accept(EPItems.TELEPORTER_MATRIX);

            event.accept(EPItems.BASIC_UPGRADE_MODULE);
            event.accept(EPItems.ADVANCED_UPGRADE_MODULE);
            event.accept(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE);
            event.accept(EPItems.ELITE_UPGRADE_MODULE);

            event.accept(EPBlocks.SILICON_BLOCK_ITEM);
            event.accept(EPBlocks.TIN_BLOCK_ITEM);
            event.accept(EPBlocks.STEEL_BLOCK_ITEM);
            event.accept(EPBlocks.ADVANCED_ALLOY_BLOCK_ITEM);
            event.accept(EPBlocks.SAWDUST_BLOCK_ITEM);
            event.accept(EPItems.CABLE_INSULATOR);
            event.accept(EPItems.CHARCOAL_FILTER);
            event.accept(EPItems.SAW_BLADE);
            event.accept(EPItems.CRYSTAL_MATRIX);
            event.accept(EPItems.COOLANT_CELL);
            event.accept(EPItems.SAWDUST);
            event.accept(EPItems.CHARCOAL_DUST);
            event.accept(EPItems.BASIC_FERTILIZER);
            event.accept(EPItems.GOOD_FERTILIZER);
            event.accept(EPItems.ADVANCED_FERTILIZER);
            event.accept(EPItems.RAW_GEAR_PRESS_MOLD);
            event.accept(EPItems.RAW_ROD_PRESS_MOLD);
            event.accept(EPItems.RAW_WIRE_PRESS_MOLD);
            event.accept(EPItems.BASIC_GEAR_PRESS_MOLD);
            event.accept(EPItems.HARDENED_GEAR_PRESS_MOLD);
            event.accept(EPItems.ADVANCED_GEAR_PRESS_MOLD);
            event.accept(EPItems.ELITE_GEAR_PRESS_MOLD);
            event.accept(EPItems.BASIC_ROD_PRESS_MOLD);
            event.accept(EPItems.HARDENED_ROD_PRESS_MOLD);
            event.accept(EPItems.ADVANCED_ROD_PRESS_MOLD);
            event.accept(EPItems.ELITE_ROD_PRESS_MOLD);
            event.accept(EPItems.BASIC_WIRE_PRESS_MOLD);
            event.accept(EPItems.HARDENED_WIRE_PRESS_MOLD);
            event.accept(EPItems.ADVANCED_WIRE_PRESS_MOLD);
            event.accept(EPItems.ELITE_WIRE_PRESS_MOLD);
            event.accept(EPItems.SILICON);
            event.accept(EPItems.TIN_DUST);
            event.accept(EPItems.COPPER_DUST);
            event.accept(EPItems.IRON_DUST);
            event.accept(EPItems.GOLD_DUST);
            event.accept(EPItems.TIN_NUGGET);
            event.accept(EPItems.TIN_INGOT);
            event.accept(EPItems.TIN_PLATE);
            event.accept(EPItems.COPPER_PLATE);
            event.accept(EPItems.IRON_PLATE);
            event.accept(EPItems.GOLD_PLATE);
            event.accept(EPItems.STEEL_NUGGET);
            event.accept(EPItems.STEEL_INGOT);
            event.accept(EPItems.REDSTONE_ALLOY_INGOT);
            event.accept(EPItems.ADVANCED_ALLOY_INGOT);
            event.accept(EPItems.CRYSTALLIZED_ALLOY_INGOT);
            event.accept(EPItems.STEEL_PLATE);
            event.accept(EPItems.ADVANCED_ALLOY_PLATE);
            event.accept(EPItems.CRYSTALLIZED_ALLOY_PLATE);
            event.accept(EPItems.IRON_GEAR);
            event.accept(EPItems.STEEL_GEAR);
            event.accept(EPItems.IRON_ROD);
            event.accept(EPItems.STEEL_ROD);
            event.accept(EPItems.TIN_WIRE);
            event.accept(EPItems.COPPER_WIRE);
            event.accept(EPItems.GOLD_WIRE);
            event.accept(EPItems.CRYSTALLIZED_LAPIS_LAZULI);
            event.accept(EPItems.ENERGIZED_COPPER_INGOT);
            event.accept(EPItems.ENERGIZED_GOLD_INGOT);
            event.accept(EPItems.ENERGIZED_ALLOY_INGOT);
            event.accept(EPItems.ENERGIZED_COPPER_PLATE);
            event.accept(EPItems.ENERGIZED_GOLD_PLATE);
            event.accept(EPItems.ENERGIZED_ALLOY_PLATE);
            event.accept(EPItems.ENERGIZED_COPPER_WIRE);
            event.accept(EPItems.ENERGIZED_GOLD_WIRE);
            event.accept(EPItems.ENERGIZED_CRYSTAL_MATRIX);
            event.accept(EPItems.SUPERCONDUCTOR);

            event.accept(EPFluids.DIRTY_WATER_BUCKET_ITEM);
            event.accept(EPFluids.LIQUID_XP_BUCKET_ITEM);

            event.accept(EPItems.STONE_PEBBLE);

            event.accept(EPItems.RAW_TIN);
            event.accept(EPBlocks.TIN_ORE_ITEM);
            event.accept(EPBlocks.DEEPSLATE_TIN_ORE_ITEM);
            event.accept(EPBlocks.RAW_TIN_BLOCK_ITEM);
        });
        addCreativeTabFor(EPCreativeModeTab.ENERGIZED_POWER_UPGRADES_TAB_REG_KEY, event -> {
            event.accept(EPItems.SPEED_UPGRADE_MODULE_1);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_2);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_3);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_4);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_5);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_6);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_7);
            event.accept(EPItems.SPEED_UPGRADE_MODULE_8);

            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_1);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_2);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_3);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_4);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_5);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_6);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_7);
            event.accept(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_8);

            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_1);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_2);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_3);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_4);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_5);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_6);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_7);
            event.accept(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_8);

            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_1);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_2);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_3);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_4);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_5);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_6);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_7);
            event.accept(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_8);

            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_1);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_2);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_3);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_4);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_5);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_6);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_7);
            event.accept(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_8);

            event.accept(EPItems.DURATION_UPGRADE_MODULE_1);
            event.accept(EPItems.DURATION_UPGRADE_MODULE_2);
            event.accept(EPItems.DURATION_UPGRADE_MODULE_3);
            event.accept(EPItems.DURATION_UPGRADE_MODULE_4);
            event.accept(EPItems.DURATION_UPGRADE_MODULE_5);
            event.accept(EPItems.DURATION_UPGRADE_MODULE_6);

            event.accept(EPItems.RANGE_UPGRADE_MODULE_1);
            event.accept(EPItems.RANGE_UPGRADE_MODULE_2);
            event.accept(EPItems.RANGE_UPGRADE_MODULE_3);

            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_1);
            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_2);
            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_3);
            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_4);
            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_5);
            event.accept(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_6);

            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_1);
            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_2);
            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_3);
            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_4);
            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_5);
            event.accept(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_6);

            event.accept(EPItems.BLAST_FURNACE_UPGRADE_MODULE);
            event.accept(EPItems.SMOKER_UPGRADE_MODULE);

            event.accept(EPItems.MOON_LIGHT_UPGRADE_MODULE_1);
            event.accept(EPItems.MOON_LIGHT_UPGRADE_MODULE_2);
            event.accept(EPItems.MOON_LIGHT_UPGRADE_MODULE_3);
            event.accept(EPItems.MOON_LIGHT_UPGRADE_MODULE_4);
            event.accept(EPItems.MOON_LIGHT_UPGRADE_MODULE_5);

            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_1);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_2);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_3);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_4);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_5);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_6);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_7);
            event.accept(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_8);

            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_1);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_2);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_3);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_4);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_5);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_6);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_7);
            event.accept(EPItems.ITEM_PULLING_UPGRADE_MODULE_8);

            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_1);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_2);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_3);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_4);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_5);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_6);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_7);
            event.accept(EPItems.XP_EXTRACTION_UPGRADE_MODULE_8);
        });
    }

    private void addCreativeTabFor(ResourceKey<CreativeModeTab> groupKey,
                                   Consumer<CreativeTabEntriesHelper> consumer) {
        CreativeModeTabEvents.modifyOutputEvent(groupKey).
                register(entries -> consumer.accept(new CreativeTabEntriesHelper(entries)));
    }
}
