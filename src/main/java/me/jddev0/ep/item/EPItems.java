package me.jddev0.ep.item;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.config.ModConfigs;
import me.jddev0.ep.entity.EPEntityTypes;
import me.jddev0.ep.item.base.ItemWithShiftTooltip;
import me.jddev0.ep.machine.tier.BatteryTier;
import net.minecraft.ChatFormatting;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public final class EPItems {
    private EPItems() {}

    public static DeferredItem<Item> registerItem(String name) {
        return registerItem(name, Item::new, new Item.Properties());
    }

    public static DeferredItem<Item> registerItem(String name, Item.Properties props) {
        return registerItem(name, Item::new, props);
    }

    public static DeferredItem<Item> registerItem(String name, Function<Item.Properties, Item> factory) {
        return registerItem(name, factory, new Item.Properties());
    }

    public static DeferredItem<Item> registerItemWithShiftTooltip(String name, Component... shiftTooltip) {
        return registerItemWithShiftTooltip(name, new Item.Properties(), shiftTooltip);
    }

    public static DeferredItem<Item> registerItemWithShiftTooltip(String name, Item.Properties props, Component... shiftTooltip) {
        return registerItem(name, p -> new ItemWithShiftTooltip(p, shiftTooltip), props);
    }

    public static <T extends Item> DeferredItem<T> registerItem(String name, Function<Item.Properties, T> factory, Item.Properties props) {
        Identifier itemId = EPAPI.id(name);
        return ITEMS.register(name, () -> factory.apply(props.setId(ResourceKey.create(Registries.ITEM, itemId))));
    }

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(EPAPI.MOD_ID);

    public static final DeferredItem<Item> ENERGIZED_COPPER_INGOT = registerItem("energized_copper_ingot");
    public static final DeferredItem<Item> ENERGIZED_GOLD_INGOT = registerItem("energized_gold_ingot");
    public static final DeferredItem<Item> ENERGIZED_ALLOY_INGOT = registerItemWithShiftTooltip(
            "energized_alloy_ingot",
            Component.translatable("tooltip.energizedpower.energized_alloy_ingot.txt.shift.1").withStyle(ChatFormatting.GRAY)
    );

    public static final DeferredItem<Item> ENERGIZED_COPPER_PLATE = registerItem("energized_copper_plate");
    public static final DeferredItem<Item> ENERGIZED_GOLD_PLATE = registerItem("energized_gold_plate");
    public static final DeferredItem<Item> ENERGIZED_ALLOY_PLATE = registerItem("energized_alloy_plate");

    public static final DeferredItem<Item> ENERGIZED_COPPER_WIRE = registerItem("energized_copper_wire");
    public static final DeferredItem<Item> ENERGIZED_GOLD_WIRE = registerItem("energized_gold_wire");

    public static final DeferredItem<Item> SILICON = registerItem("silicon");

    public static final DeferredItem<Item> STONE_PEBBLE = registerItem("stone_pebble");

    public static final DeferredItem<Item> RAW_TIN = registerItem("raw_tin");

    public static final DeferredItem<Item> TIN_DUST = registerItem("tin_dust");
    public static final DeferredItem<Item> COPPER_DUST = registerItem("copper_dust");
    public static final DeferredItem<Item> IRON_DUST = registerItem("iron_dust");
    public static final DeferredItem<Item> GOLD_DUST = registerItem("gold_dust");

    public static final DeferredItem<Item> TIN_NUGGET = registerItem("tin_nugget");

    public static final DeferredItem<Item> TIN_INGOT = registerItem("tin_ingot");

    public static final DeferredItem<Item> TIN_PLATE = registerItem("tin_plate");
    public static final DeferredItem<Item> COPPER_PLATE = registerItem("copper_plate");
    public static final DeferredItem<Item> IRON_PLATE = registerItem("iron_plate");
    public static final DeferredItem<Item> GOLD_PLATE = registerItem("gold_plate");

    public static final DeferredItem<Item> STEEL_NUGGET = registerItem("steel_nugget");

    public static final DeferredItem<Item> STEEL_INGOT = registerItem("steel_ingot");

    public static final DeferredItem<Item> REDSTONE_ALLOY_INGOT = registerItem("redstone_alloy_ingot");

    public static final DeferredItem<Item> ADVANCED_ALLOY_INGOT = registerItem("advanced_alloy_ingot");

    public static final DeferredItem<Item> CRYSTALLIZED_ALLOY_INGOT = registerItem("crystallized_alloy_ingot");

    public static final DeferredItem<Item> STEEL_PLATE = registerItem("steel_plate");

    public static final DeferredItem<Item> ADVANCED_ALLOY_PLATE = registerItem("advanced_alloy_plate");

    public static final DeferredItem<Item> CRYSTALLIZED_ALLOY_PLATE = registerItem("crystallized_alloy_plate");

    public static final DeferredItem<Item> IRON_GEAR = registerItem("iron_gear");
    public static final DeferredItem<Item> STEEL_GEAR = registerItem("steel_gear");

    public static final DeferredItem<Item> IRON_ROD = registerItem("iron_rod");
    public static final DeferredItem<Item> STEEL_ROD = registerItem("steel_rod");

    public static final DeferredItem<Item> TIN_WIRE = registerItem("tin_wire");
    public static final DeferredItem<Item> COPPER_WIRE = registerItem("copper_wire");
    public static final DeferredItem<Item> GOLD_WIRE = registerItem("gold_wire");

    public static final DeferredItem<Item> CRYSTALLIZED_LAPIS_LAZULI = registerItemWithShiftTooltip(
            "crystallized_lapis_lazuli",
            Component.translatable("tooltip.energizedpower.crystallized_lapis_lazuli.txt.shift.1").withStyle(ChatFormatting.GRAY)
    );

    public static final DeferredItem<Item> SAWDUST = registerItem("sawdust");

    public static final DeferredItem<Item> CHARCOAL_DUST = registerItem("charcoal_dust");

    public static final DeferredItem<Item> BASIC_FERTILIZER = registerItem("basic_fertilizer");
    public static final DeferredItem<Item> GOOD_FERTILIZER = registerItem("good_fertilizer");
    public static final DeferredItem<Item> ADVANCED_FERTILIZER = registerItem("advanced_fertilizer");

    public static final DeferredItem<Item> RAW_GEAR_PRESS_MOLD = registerItem("raw_gear_press_mold");
    public static final DeferredItem<Item> RAW_ROD_PRESS_MOLD = registerItem("raw_rod_press_mold");
    public static final DeferredItem<Item> RAW_WIRE_PRESS_MOLD = registerItem("raw_wire_press_mold");

    private static DeferredItem<Item> registerPressMoldItem(String name, int maxDamage) {
        return registerItem(name, maxDamage > 0?new Item.Properties().durability(maxDamage):new Item.Properties());
    }
    public static final DeferredItem<Item> BASIC_GEAR_PRESS_MOLD = registerPressMoldItem("gear_press_mold",
            ModConfigs.COMMON_BASIC_GEAR_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> HARDENED_GEAR_PRESS_MOLD = registerPressMoldItem("hardened_gear_press_mold",
            ModConfigs.COMMON_HARDENED_GEAR_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ADVANCED_GEAR_PRESS_MOLD = registerPressMoldItem("advanced_gear_press_mold",
            ModConfigs.COMMON_ADVANCED_GEAR_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ELITE_GEAR_PRESS_MOLD = registerPressMoldItem("elite_gear_press_mold",
            ModConfigs.COMMON_ELITE_GEAR_PRESS_MOLD_MAX_DURABILITY.getValue());

    public static final DeferredItem<Item> BASIC_ROD_PRESS_MOLD = registerPressMoldItem("rod_press_mold",
            ModConfigs.COMMON_BASIC_ROD_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> HARDENED_ROD_PRESS_MOLD = registerPressMoldItem("hardened_rod_press_mold",
            ModConfigs.COMMON_HARDENED_ROD_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ADVANCED_ROD_PRESS_MOLD = registerPressMoldItem("advanced_rod_press_mold",
            ModConfigs.COMMON_ADVANCED_ROD_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ELITE_ROD_PRESS_MOLD = registerPressMoldItem("elite_rod_press_mold",
            ModConfigs.COMMON_ELITE_ROD_PRESS_MOLD_MAX_DURABILITY.getValue());

    public static final DeferredItem<Item> BASIC_WIRE_PRESS_MOLD = registerPressMoldItem("wire_press_mold",
            ModConfigs.COMMON_BASIC_WIRE_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> HARDENED_WIRE_PRESS_MOLD = registerPressMoldItem("hardened_wire_press_mold",
            ModConfigs.COMMON_HARDENED_WIRE_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ADVANCED_WIRE_PRESS_MOLD = registerPressMoldItem("advanced_wire_press_mold",
            ModConfigs.COMMON_ADVANCED_WIRE_PRESS_MOLD_MAX_DURABILITY.getValue());
    public static final DeferredItem<Item> ELITE_WIRE_PRESS_MOLD = registerPressMoldItem("elite_wire_press_mold",
            ModConfigs.COMMON_ELITE_WIRE_PRESS_MOLD_MAX_DURABILITY.getValue());

    public static final DeferredItem<Item> BASIC_SOLAR_CELL = registerItem("basic_solar_cell");
    public static final DeferredItem<Item> ADVANCED_SOLAR_CELL = registerItem("advanced_solar_cell");
    public static final DeferredItem<Item> REINFORCED_ADVANCED_SOLAR_CELL = registerItem("reinforced_advanced_solar_cell");
    public static final DeferredItem<Item> ELITE_SOLAR_CELL = registerItem("elite_solar_cell");

    public static final DeferredItem<Item> BASIC_CIRCUIT = registerItem("basic_circuit");
    public static final DeferredItem<Item> ADVANCED_CIRCUIT = registerItem("advanced_circuit");
    public static final DeferredItem<Item> PROCESSING_UNIT = registerItem("processing_unit");
    public static final DeferredItem<Item> QUANTUM_PROCESSING_UNIT = registerItem("quantum_processing_unit");

    public static final DeferredItem<Item> TELEPORTER_MATRIX = registerItem("teleporter_matrix", TeleporterMatrixItem::new);
    public static final DeferredItem<Item> TELEPORTER_PROCESSING_UNIT = registerItem("teleporter_processing_unit");

    public static final DeferredItem<Item> BASIC_UPGRADE_MODULE = registerItem("basic_upgrade_module");
    public static final DeferredItem<Item> ADVANCED_UPGRADE_MODULE = registerItem("advanced_upgrade_module");
    public static final DeferredItem<Item> REINFORCED_ADVANCED_UPGRADE_MODULE = registerItem("reinforced_advanced_upgrade_module");
    public static final DeferredItem<Item> ELITE_UPGRADE_MODULE = registerItem("elite_upgrade_module");

    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_1 = registerItem("speed_upgrade_module_1",
            props -> new SpeedUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_2 = registerItem("speed_upgrade_module_2",
            props -> new SpeedUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_3 = registerItem("speed_upgrade_module_3",
            props -> new SpeedUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_4 = registerItem("speed_upgrade_module_4",
            props -> new SpeedUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_5 = registerItem("speed_upgrade_module_5",
            props -> new SpeedUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_6 = registerItem("speed_upgrade_module_6",
            props -> new SpeedUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_7 = registerItem("speed_upgrade_module_7",
            props -> new SpeedUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> SPEED_UPGRADE_MODULE_8 = registerItem("speed_upgrade_module_8",
            props -> new SpeedUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_1 = registerItem("energizing_speed_upgrade_module_1",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_2 = registerItem("energizing_speed_upgrade_module_2",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_3 = registerItem("energizing_speed_upgrade_module_3",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_4 = registerItem("energizing_speed_upgrade_module_4",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_5 = registerItem("energizing_speed_upgrade_module_5",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_6 = registerItem("energizing_speed_upgrade_module_6",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_7 = registerItem("energizing_speed_upgrade_module_7",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ENERGIZING_SPEED_UPGRADE_MODULE_8 = registerItem("energizing_speed_upgrade_module_8",
            props -> new EnergizingSpeedUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_1 = registerItem("energy_efficiency_upgrade_module_1",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_2 = registerItem("energy_efficiency_upgrade_module_2",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_3 = registerItem("energy_efficiency_upgrade_module_3",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_4 = registerItem("energy_efficiency_upgrade_module_4",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_5 = registerItem("energy_efficiency_upgrade_module_5",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_6 = registerItem("energy_efficiency_upgrade_module_6",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_7 = registerItem("energy_efficiency_upgrade_module_7",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ENERGY_EFFICIENCY_UPGRADE_MODULE_8 = registerItem("energy_efficiency_upgrade_module_8",
            props -> new EnergyEfficiencyUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_1 = registerItem("energy_production_upgrade_module_1",
            props -> new EnergyProductionUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_2 = registerItem("energy_production_upgrade_module_2",
            props -> new EnergyProductionUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_3 = registerItem("energy_production_upgrade_module_3",
            props -> new EnergyProductionUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_4 = registerItem("energy_production_upgrade_module_4",
            props -> new EnergyProductionUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_5 = registerItem("energy_production_upgrade_module_5",
            props -> new EnergyProductionUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_6 = registerItem("energy_production_upgrade_module_6",
            props -> new EnergyProductionUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_7 = registerItem("energy_production_upgrade_module_7",
            props -> new EnergyProductionUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ENERGY_PRODUCTION_UPGRADE_MODULE_8 = registerItem("energy_production_upgrade_module_8",
            props -> new EnergyProductionUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_1 = registerItem("energy_capacity_upgrade_module_1",
            props -> new EnergyCapacityUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_2 = registerItem("energy_capacity_upgrade_module_2",
            props -> new EnergyCapacityUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_3 = registerItem("energy_capacity_upgrade_module_3",
            props -> new EnergyCapacityUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_4 = registerItem("energy_capacity_upgrade_module_4",
            props -> new EnergyCapacityUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_5 = registerItem("energy_capacity_upgrade_module_5",
            props -> new EnergyCapacityUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_6 = registerItem("energy_capacity_upgrade_module_6",
            props -> new EnergyCapacityUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_7 = registerItem("energy_capacity_upgrade_module_7",
            props -> new EnergyCapacityUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ENERGY_CAPACITY_UPGRADE_MODULE_8 = registerItem("energy_capacity_upgrade_module_8",
            props -> new EnergyCapacityUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_1 = registerItem("duration_upgrade_module_1",
            props -> new DurationUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_2 = registerItem("duration_upgrade_module_2",
            props -> new DurationUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_3 = registerItem("duration_upgrade_module_3",
            props -> new DurationUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_4 = registerItem("duration_upgrade_module_4",
            props -> new DurationUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_5 = registerItem("duration_upgrade_module_5",
            props -> new DurationUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> DURATION_UPGRADE_MODULE_6 = registerItem("duration_upgrade_module_6",
            props -> new DurationUpgradeModuleItem(props, 6));

    public static final DeferredItem<Item> RANGE_UPGRADE_MODULE_1 = registerItem("range_upgrade_module_1",
            props -> new RangeUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> RANGE_UPGRADE_MODULE_2 = registerItem("range_upgrade_module_2",
            props -> new RangeUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> RANGE_UPGRADE_MODULE_3 = registerItem("range_upgrade_module_3",
            props -> new RangeUpgradeModuleItem(props, 3));

    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_1 = registerItem("extraction_depth_upgrade_module_1",
            props -> new ExtractionDepthUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_2 = registerItem("extraction_depth_upgrade_module_2",
            props -> new ExtractionDepthUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_3 = registerItem("extraction_depth_upgrade_module_3",
            props -> new ExtractionDepthUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_4 = registerItem("extraction_depth_upgrade_module_4",
            props -> new ExtractionDepthUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_5 = registerItem("extraction_depth_upgrade_module_5",
            props -> new ExtractionDepthUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> EXTRACTION_DEPTH_UPGRADE_MODULE_6 = registerItem("extraction_depth_upgrade_module_6",
            props -> new ExtractionDepthUpgradeModuleItem(props, 6));

    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_1 = registerItem("extraction_range_upgrade_module_1",
            props -> new ExtractionRangeUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_2 = registerItem("extraction_range_upgrade_module_2",
            props -> new ExtractionRangeUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_3 = registerItem("extraction_range_upgrade_module_3",
            props -> new ExtractionRangeUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_4 = registerItem("extraction_range_upgrade_module_4",
            props -> new ExtractionRangeUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_5 = registerItem("extraction_range_upgrade_module_5",
            props -> new ExtractionRangeUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> EXTRACTION_RANGE_UPGRADE_MODULE_6 = registerItem("extraction_range_upgrade_module_6",
            props -> new ExtractionRangeUpgradeModuleItem(props, 6));

    public static final DeferredItem<Item> BLAST_FURNACE_UPGRADE_MODULE = registerItem("blast_furnace_upgrade_module",
            props -> new FurnaceModeUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> SMOKER_UPGRADE_MODULE = registerItem("smoker_upgrade_module",
            props -> new FurnaceModeUpgradeModuleItem(props, 2));

    public static final DeferredItem<Item> MOON_LIGHT_UPGRADE_MODULE_1 = registerItem("moon_light_upgrade_module_1",
            props -> new MoonLightUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> MOON_LIGHT_UPGRADE_MODULE_2 = registerItem("moon_light_upgrade_module_2",
            props -> new MoonLightUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> MOON_LIGHT_UPGRADE_MODULE_3 = registerItem("moon_light_upgrade_module_3",
            props -> new MoonLightUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> MOON_LIGHT_UPGRADE_MODULE_4 = registerItem("moon_light_upgrade_module_4",
            props -> new MoonLightUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> MOON_LIGHT_UPGRADE_MODULE_5 = registerItem("moon_light_upgrade_module_5",
            props -> new MoonLightUpgradeModuleItem(props, 5));

    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_1 = registerItem("item_ejector_upgrade_module_1",
            props -> new ItemEjectorUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_2 = registerItem("item_ejector_upgrade_module_2",
            props -> new ItemEjectorUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_3 = registerItem("item_ejector_upgrade_module_3",
            props -> new ItemEjectorUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_4 = registerItem("item_ejector_upgrade_module_4",
            props -> new ItemEjectorUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_5 = registerItem("item_ejector_upgrade_module_5",
            props -> new ItemEjectorUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_6 = registerItem("item_ejector_upgrade_module_6",
            props -> new ItemEjectorUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_7 = registerItem("item_ejector_upgrade_module_7",
            props -> new ItemEjectorUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ITEM_EJECTOR_UPGRADE_MODULE_8 = registerItem("item_ejector_upgrade_module_8",
            props -> new ItemEjectorUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_1 = registerItem("item_pulling_upgrade_module_1",
            props -> new ItemPullingUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_2 = registerItem("item_pulling_upgrade_module_2",
            props -> new ItemPullingUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_3 = registerItem("item_pulling_upgrade_module_3",
            props -> new ItemPullingUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_4 = registerItem("item_pulling_upgrade_module_4",
            props -> new ItemPullingUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_5 = registerItem("item_pulling_upgrade_module_5",
            props -> new ItemPullingUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_6 = registerItem("item_pulling_upgrade_module_6",
            props -> new ItemPullingUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_7 = registerItem("item_pulling_upgrade_module_7",
            props -> new ItemPullingUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> ITEM_PULLING_UPGRADE_MODULE_8 = registerItem("item_pulling_upgrade_module_8",
            props -> new ItemPullingUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_1 = registerItem("xp_extraction_upgrade_module_1",
            props -> new XPExtractionUpgradeModuleItem(props, 1));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_2 = registerItem("xp_extraction_upgrade_module_2",
            props -> new XPExtractionUpgradeModuleItem(props, 2));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_3 = registerItem("xp_extraction_upgrade_module_3",
            props -> new XPExtractionUpgradeModuleItem(props, 3));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_4 = registerItem("xp_extraction_upgrade_module_4",
            props -> new XPExtractionUpgradeModuleItem(props, 4));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_5 = registerItem("xp_extraction_upgrade_module_5",
            props -> new XPExtractionUpgradeModuleItem(props, 5));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_6 = registerItem("xp_extraction_upgrade_module_6",
            props -> new XPExtractionUpgradeModuleItem(props, 6));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_7 = registerItem("xp_extraction_upgrade_module_7",
            props -> new XPExtractionUpgradeModuleItem(props, 7));
    public static final DeferredItem<Item> XP_EXTRACTION_UPGRADE_MODULE_8 = registerItem("xp_extraction_upgrade_module_8",
            props -> new XPExtractionUpgradeModuleItem(props, 8));

    public static final DeferredItem<Item> ENERGIZED_POWER_BOOK = registerItem("energized_power_book",
            EnergizedPowerBookItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> CABLE_INSULATOR = registerItemWithShiftTooltip(
            "cable_insulator",
            Component.translatable("tooltip.energizedpower.cable_insulator.txt.shift.1").withStyle(ChatFormatting.GRAY)
    );

    public static final DeferredItem<Item> CHARCOAL_FILTER = registerItem("charcoal_filter",
            new Item.Properties().durability(200));

    public static final DeferredItem<Item> SAW_BLADE = registerItem("saw_blade");

    public static final DeferredItem<Item> COOLANT_CELL = registerItem("coolant_cell");

    public static final DeferredItem<Item> CRYSTAL_MATRIX = registerItem("crystal_matrix");

    public static final DeferredItem<Item> ENERGIZED_CRYSTAL_MATRIX = registerItem("energized_crystal_matrix");

    public static final DeferredItem<Item> SUPERCONDUCTOR = registerItem("superconductor");

    public static final DeferredItem<Item> INVENTORY_COAL_ENGINE = registerItem("inventory_coal_engine",
            InventoryCoalEngineItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> INVENTORY_CHARGER = registerItem("inventory_charger",
            InventoryChargerItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> INVENTORY_TELEPORTER = registerItem("inventory_teleporter",
            InventoryTeleporterItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> BATTERY_1 = registerItem("battery_1",
            props -> new BatteryItem(props, BatteryTier.BATTERY_1));
    public static final DeferredItem<Item> BATTERY_2 = registerItem("battery_2",
            props -> new BatteryItem(props, BatteryTier.BATTERY_2));
    public static final DeferredItem<Item> BATTERY_3 = registerItem("battery_3",
            props -> new BatteryItem(props, BatteryTier.BATTERY_3));
    public static final DeferredItem<Item> BATTERY_4 = registerItem("battery_4",
            props -> new BatteryItem(props, BatteryTier.BATTERY_4));
    public static final DeferredItem<Item> BATTERY_5 = registerItem("battery_5",
            props -> new BatteryItem(props, BatteryTier.BATTERY_5));
    public static final DeferredItem<Item> BATTERY_6 = registerItem("battery_6",
            props -> new BatteryItem(props, BatteryTier.BATTERY_6));
    public static final DeferredItem<Item> BATTERY_7 = registerItem("battery_7",
            props -> new BatteryItem(props, BatteryTier.BATTERY_7));
    public static final DeferredItem<Item> BATTERY_8 = registerItem("battery_8",
            props -> new BatteryItem(props, BatteryTier.BATTERY_8));
    public static final DeferredItem<Item> BATTERY_9 = registerItem("battery_9",
            props -> new BatteryItem(props, BatteryTier.BATTERY_9));
    public static final DeferredItem<Item> BATTERY_10 = registerItem("battery_10",
            props -> new BatteryItem(props, BatteryTier.BATTERY_10));
    public static final DeferredItem<Item> CREATIVE_BATTERY = registerItem("creative_battery",
            CreativeBatteryItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> ENERGY_ANALYZER = registerItem("energy_analyzer",
            EnergyAnalyzerItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> FLUID_ANALYZER = registerItem("fluid_analyzer",
            FluidAnalyzerItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> WOODEN_HAMMER = registerItem("wooden_hammer",
            props -> new HammerItem(ToolMaterial.WOOD, props));
    public static final DeferredItem<Item> STONE_HAMMER = registerItem("stone_hammer",
            props -> new HammerItem(ToolMaterial.STONE, props));
    public static final DeferredItem<Item> COPPER_HAMMER = registerItem("copper_hammer",
            props -> new HammerItem(ToolMaterial.COPPER, props));
    public static final DeferredItem<Item> IRON_HAMMER = registerItem("iron_hammer",
            props -> new HammerItem(ToolMaterial.IRON, props));
    public static final DeferredItem<Item> GOLDEN_HAMMER = registerItem("golden_hammer",
            props -> new HammerItem(ToolMaterial.GOLD, props));
    public static final DeferredItem<Item> DIAMOND_HAMMER = registerItem("diamond_hammer",
            props -> new HammerItem(ToolMaterial.DIAMOND, props));
    public static final DeferredItem<Item> NETHERITE_HAMMER = registerItem("netherite_hammer",
            props -> new HammerItem(ToolMaterial.NETHERITE, props), new Item.Properties().fireResistant());

    public static final DeferredItem<Item> CUTTER = registerItem("cutter",
            props -> new CutterItem(ToolMaterial.IRON, props));

    public static final DeferredItem<Item> WRENCH = registerItem("wrench",
            WrenchItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> MACHINE_CONFIGURATOR = registerItem("machine_configurator",
            MachineConfiguratorItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> BATTERY_BOX_MINECART = registerItem("battery_box_minecart",
            props -> new BatteryBoxMinecartItem(props.spawns(EPEntityTypes.BATTERY_BOX_MINECART.get())), new Item.Properties().stacksTo(1).
                    dispensed(DispenseBehaviorIds.MINECART));
    public static final DeferredItem<Item> ADVANCED_BATTERY_BOX_MINECART = registerItem("advanced_battery_box_minecart",
            props -> new AdvancedBatteryBoxMinecartItem(props.spawns(EPEntityTypes.ADVANCED_BATTERY_BOX_MINECART.get())), new Item.Properties().stacksTo(1).
                    dispensed(DispenseBehaviorIds.MINECART));
    public static final DeferredItem<Item> ELITE_BATTERY_BOX_MINECART = registerItem("elite_battery_box_minecart",
            props -> new EliteBatteryBoxMinecartItem(props.spawns(EPEntityTypes.ELITE_BATTERY_BOX_MINECART.get())), new Item.Properties().stacksTo(1).
                    dispensed(DispenseBehaviorIds.MINECART));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
