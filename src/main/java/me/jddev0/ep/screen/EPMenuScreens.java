package me.jddev0.ep.screen;

import me.jddev0.ep.api.EPAPI;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class EPMenuScreens {
    private EPMenuScreens() {}

    public static final DeferredRegister<MenuScreens.ScreenConstructor<?,?>> SCREENS = DependentDeferredRegister.create(ClientRegistries.MENU_SCREEN, EPAPI.MOD_ID);

    private static <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> DeferredHolder<MenuScreens.ScreenConstructor<?, ?>,
            MenuScreens.ScreenConstructor<T, U>> registerMenuScreen(String name, MenuScreens.ScreenConstructor<T, U> factory) {
        return SCREENS.register(name, () -> factory);
    }

    public static final Supplier<?> BASIC_ITEM_CONVEYOR_BELT_LOADER_MENU_SCREEN = registerMenuScreen("item_conveyor_belt_loader",
            ItemConveyorBeltLoaderScreen::new);
    public static final Supplier<?> FAST_ITEM_CONVEYOR_BELT_LOADER_MENU_SCREEN = registerMenuScreen("fast_item_conveyor_belt_loader",
            ItemConveyorBeltLoaderScreen::new);
    public static final Supplier<?> EXPRESS_ITEM_CONVEYOR_BELT_LOADER_MENU_SCREEN = registerMenuScreen("express_item_conveyor_belt_loader",
            ItemConveyorBeltLoaderScreen::new);
    public static final Supplier<?> TURBO_ITEM_CONVEYOR_BELT_LOADER_MENU_SCREEN = registerMenuScreen("turbo_item_conveyor_belt_loader",
            ItemConveyorBeltLoaderScreen::new);

    public static final Supplier<?> BASIC_ITEM_CONVEYOR_BELT_SORTER_MENU_SCREEN = registerMenuScreen("item_conveyor_sorter_loader",
            ItemConveyorBeltSorterScreen::new);
    public static final Supplier<?> FAST_ITEM_CONVEYOR_BELT_SORTER_MENU_SCREEN = registerMenuScreen("fast_conveyor_sorter_loader",
            ItemConveyorBeltSorterScreen::new);
    public static final Supplier<?> EXPRESS_ITEM_CONVEYOR_BELT_SORTER_MENU_SCREEN = registerMenuScreen("express_conveyor_sorter_loader",
            ItemConveyorBeltSorterScreen::new);
    public static final Supplier<?> TURBO_ITEM_CONVEYOR_BELT_SORTER_MENU_SCREEN = registerMenuScreen("turbo_conveyor_sorter_loader",
            ItemConveyorBeltSorterScreen::new);

    public static final Supplier<?> AUTO_CRAFTER_MENU_SCREEN = registerMenuScreen("auto_crafter",
            AutoCrafterScreen::new);

    public static final Supplier<?> ADVANCED_AUTO_CRAFTER_MENU_SCREEN = registerMenuScreen("advanced_auto_crafter",
            AdvancedAutoCrafterScreen::new);

    public static final Supplier<?> ELITE_AUTO_CRAFTER_MENU_SCREEN = registerMenuScreen("elite_auto_crafter",
            EliteAutoCrafterScreen::new);

    public static final Supplier<?> CRUSHER_MENU_SCREEN = registerMenuScreen("crusher",
            CrusherScreen::new);

    public static final Supplier<?> ADVANCED_CRUSHER_MENU_SCREEN = registerMenuScreen("advanced_crusher",
            AdvancedCrusherScreen::new);

    public static final Supplier<?> PULVERIZER_MENU_SCREEN = registerMenuScreen("pulverizer",
            PulverizerScreen::new);

    public static final Supplier<?> ADVANCED_PULVERIZER_MENU_SCREEN = registerMenuScreen("advanced_pulverizer",
            AdvancedPulverizerScreen::new);

    public static final Supplier<?> SAWMILL_MENU_SCREEN = registerMenuScreen("sawmill",
            SawmillScreen::new);

    public static final Supplier<?> COMPRESSOR_MENU_SCREEN = registerMenuScreen("compressor",
            CompressorScreen::new);

    public static final Supplier<?> PLANT_GROWTH_CHAMBER_MENU_SCREEN = registerMenuScreen("plant_growth_chamber",
            PlantGrowthChamberScreen::new);

    public static final Supplier<?> FLUID_FREEZER_MENU_SCREEN = registerMenuScreen("fluid_freezer",
            FluidFreezerScreen::new);

    public static final Supplier<?> STONE_LIQUEFIER_MENU_SCREEN = registerMenuScreen("stone_liquefier",
            StoneLiquefierScreen::new);

    public static final Supplier<?> STONE_SOLIDIFIER_MENU_SCREEN = registerMenuScreen("stone_solidifier",
            StoneSolidifierScreen::new);

    public static final Supplier<?> FILTRATION_PLANT_MENU_SCREEN = registerMenuScreen("filtration_plant",
            FiltrationPlantScreen::new);

    public static final Supplier<?> FLUID_TRANSPOSER_MENU_SCREEN = registerMenuScreen("fluid_transposer",
            FluidTransposerScreen::new);

    public static final Supplier<?> BLOCK_PLACER_MENU_SCREEN = registerMenuScreen("block_placer",
            BlockPlacerScreen::new);

    public static final Supplier<?> FLUID_FILLER_MENU_SCREEN = registerMenuScreen("fluid_filler",
            FluidFillerScreen::new);

    public static final Supplier<?> FLUID_DRAINER_MENU_SCREEN = registerMenuScreen("fluid_drainer",
            FluidDrainerScreen::new);

    public static final Supplier<?> FLUID_PUMP_MENU_SCREEN = registerMenuScreen("fluid_pump",
            FluidPumpScreen::new);

    public static final Supplier<?> ADVANCED_FLUID_PUMP_MENU_SCREEN = registerMenuScreen("advanced_fluid_pump",
            AdvancedFluidPumpScreen::new);

    public static final Supplier<?> DRAIN_MENU_SCREEN = registerMenuScreen("drain",
            DrainScreen::new);

    public static final Supplier<?> CHARGER_MENU_SCREEN = registerMenuScreen("charger",
            ChargerScreen::new);

    public static final Supplier<?> ADVANCED_CHARGER_MENU_SCREEN = registerMenuScreen("advanced_charger",
            AdvancedChargerScreen::new);

    public static final Supplier<?> ELITE_CHARGER_MENU_SCREEN = registerMenuScreen("elite_charger",
            EliteChargerScreen::new);

    public static final Supplier<?> UNCHARGER_MENU_SCREEN = registerMenuScreen("uncharger",
            UnchargerScreen::new);

    public static final Supplier<?> ADVANCED_UNCHARGER_MENU_SCREEN = registerMenuScreen("advanced_uncharger",
            AdvancedUnchargerScreen::new);

    public static final Supplier<?> ELITE_UNCHARGER_MENU_SCREEN = registerMenuScreen("elite_uncharger",
            EliteUnchargerScreen::new);

    public static final Supplier<?> ENERGIZER_MENU_SCREEN = registerMenuScreen("energizer",
            EnergizerScreen::new);

    public static final Supplier<?> COAL_ENGINE_MENU_SCREEN = registerMenuScreen("coal_engine",
            CoalEngineScreen::new);

    public static final Supplier<?> POWERED_FURNACE_MENU_SCREEN = registerMenuScreen("powered_furnace",
            PoweredFurnaceScreen::new);

    public static final Supplier<?> ADVANCED_POWERED_FURNACE_MENU_SCREEN = registerMenuScreen("advanced_powered_furnace",
            AdvancedPoweredFurnaceScreen::new);

    public static final Supplier<?> ELITE_POWERED_FURNACE_MENU_SCREEN = registerMenuScreen("elite_powered_furnace",
            ElitePoweredFurnaceScreen::new);

    public static final Supplier<?> WEATHER_CONTROLLER_MENU_SCREEN = registerMenuScreen("weather_controller",
            WeatherControllerScreen::new);

    public static final Supplier<?> TIME_CONTROLLER_MENU_SCREEN = registerMenuScreen("time_controller",
            TimeControllerScreen::new);

    public static final Supplier<?> TELEPORTER_MENU_SCREEN = registerMenuScreen("teleporter",
            TeleporterScreen::new);

    public static final Supplier<?> LIGHTNING_GENERATOR_MENU_SCREEN = registerMenuScreen("lightning_generator",
            LightningGeneratorScreen::new);

    public static final Supplier<?> CHARGING_STATION_MENU_SCREEN = registerMenuScreen("charging_station",
            ChargingStationScreen::new);

    public static final Supplier<?> CRYSTAL_GROWTH_CHAMBER_MENU_SCREEN = registerMenuScreen("crystal_growth_chamber",
            CrystalGrowthChamberScreen::new);

    public static final Supplier<?> HEAT_GENERATOR_MENU_SCREEN = registerMenuScreen("heat_generator",
            HeatGeneratorScreen::new);

    public static final Supplier<?> THERMAL_GENERATOR_MENU_SCREEN = registerMenuScreen("thermal_generator",
            ThermalGeneratorScreen::new);

    public static final Supplier<?> BATTERY_BOX_MENU_SCREEN = registerMenuScreen("battery_box",
            BatteryBoxScreen::new);
    public static final Supplier<?> ADVANCED_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("advanced_battery_box",
            AdvancedBatteryBoxScreen::new);
    public static final Supplier<?> ELITE_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("elite_battery_box",
            EliteBatteryBoxScreen::new);
    public static final Supplier<?> CREATIVE_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("creative_battery_box",
            CreativeBatteryBoxScreen::new);

    public static final Supplier<?> MINECART_CHARGER_MENU_SCREEN = registerMenuScreen("minecart_charger",
            MinecartChargerScreen::new);

    public static final Supplier<?> ADVANCED_MINECART_CHARGER_MENU_SCREEN = registerMenuScreen("advanced_minecart_charger",
            AdvancedMinecartChargerScreen::new);

    public static final Supplier<?> ELITE_MINECART_CHARGER_MENU_SCREEN = registerMenuScreen("elite_minecart_charger",
            EliteMinecartChargerScreen::new);

    public static final Supplier<?> MINECART_UNCHARGER_MENU_SCREEN = registerMenuScreen("minecart_uncharger",
            MinecartUnchargerScreen::new);

    public static final Supplier<?> ADVANCED_MINECART_UNCHARGER_MENU_SCREEN = registerMenuScreen("advanced_minecart_uncharger",
            AdvancedMinecartUnchargerScreen::new);

    public static final Supplier<?> ELITE_MINECART_UNCHARGER_MENU_SCREEN = registerMenuScreen("elite_minecart_uncharger",
            EliteMinecartUnchargerScreen::new);

    public static final Supplier<?> INVENTORY_CHARGER_MENU_SCREEN = registerMenuScreen("inventory_charger",
            InventoryChargerScreen::new);

    public static final Supplier<?> INVENTORY_TELEPORTER_MENU_SCREEN = registerMenuScreen("inventory_teleporter",
            InventoryTeleporterScreen::new);

    public static final Supplier<?> MINECART_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("minecart_battery_box",
            MinecartBatteryBoxScreen::new);

    public static final Supplier<?> MINECART_ADVANCED_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("minecart_advanced_battery_box",
            MinecartAdvancedBatteryBoxScreen::new);

    public static final Supplier<?> MINECART_ELITE_BATTERY_BOX_MENU_SCREEN = registerMenuScreen("minecart_elite_battery_box",
            MinecartEliteBatteryBoxScreen::new);

    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_1 = registerMenuScreen("solar_panel_1",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_2 = registerMenuScreen("solar_panel_2",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_3 = registerMenuScreen("solar_panel_3",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_4 = registerMenuScreen("solar_panel_4",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_5 = registerMenuScreen("solar_panel_5",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_6 = registerMenuScreen("solar_panel_6",
            SolarPanelScreen::new);
    public static final Supplier<?> SOLAR_PANEL_MENU_SCREEN_7 = registerMenuScreen("solar_panel_7",
            SolarPanelScreen::new);

    public static final Supplier<?> LV_TRANSFORMER_1_TO_N_MENU_SCREEN = registerMenuScreen("lv_transformer_1_to_n",
            TransformerScreen::new);
    public static final Supplier<?> LV_TRANSFORMER_3_TO_3_MENU_SCREEN = registerMenuScreen("lv_transformer_3_to_3",
            TransformerScreen::new);
    public static final Supplier<?> LV_TRANSFORMER_N_TO_1_MENU_SCREEN = registerMenuScreen("lv_transformer_n_to_1",
            TransformerScreen::new);

    public static final Supplier<?> MV_TRANSFORMER_1_TO_N_MENU_SCREEN = registerMenuScreen("mv_transformer_1_to_n",
            TransformerScreen::new);
    public static final Supplier<?> MV_TRANSFORMER_3_TO_3_MENU_SCREEN = registerMenuScreen("mv_transformer_3_to_3",
            TransformerScreen::new);
    public static final Supplier<?> MV_TRANSFORMER_N_TO_1_MENU_SCREEN = registerMenuScreen("mv_transformer_n_to_1",
            TransformerScreen::new);

    public static final Supplier<?> HV_TRANSFORMER_1_TO_N_MENU_SCREEN = registerMenuScreen("hv_transformer_1_to_n",
            TransformerScreen::new);
    public static final Supplier<?> HV_TRANSFORMER_3_TO_3_MENU_SCREEN = registerMenuScreen("hv_transformer_3_to_3",
            TransformerScreen::new);
    public static final Supplier<?> HV_TRANSFORMER_N_TO_1_MENU_SCREEN = registerMenuScreen("hv_transformer_n_to_1",
            TransformerScreen::new);

    public static final Supplier<?> EHV_TRANSFORMER_1_TO_N_MENU_SCREEN = registerMenuScreen("ehv_transformer_1_to_n",
            TransformerScreen::new);
    public static final Supplier<?> EHV_TRANSFORMER_3_TO_3_MENU_SCREEN = registerMenuScreen("ehv_transformer_3_to_3",
            TransformerScreen::new);
    public static final Supplier<?> EHV_TRANSFORMER_N_TO_1_MENU_SCREEN = registerMenuScreen("ehv_transformer_n_to_1",
            TransformerScreen::new);

    public static final Supplier<?> UHV_TRANSFORMER_1_TO_N_MENU_SCREEN = registerMenuScreen("uhv_transformer_1_to_n",
            TransformerScreen::new);
    public static final Supplier<?> UHV_TRANSFORMER_3_TO_3_MENU_SCREEN = registerMenuScreen("uhv_transformer_3_to_3",
            TransformerScreen::new);
    public static final Supplier<?> UHV_TRANSFORMER_N_TO_1_MENU_SCREEN = registerMenuScreen("uhv_transformer_n_to_1",
            TransformerScreen::new);

    public static final Supplier<?> CONFIGURABLE_LV_TRANSFORMER_MENU_SCREEN = registerMenuScreen("configurable_lv_transformer",
            TransformerScreen::new);
    public static final Supplier<?> CONFIGURABLE_MV_TRANSFORMER_MENU_SCREEN = registerMenuScreen("configurable_mv_transformer",
            TransformerScreen::new);
    public static final Supplier<?> CONFIGURABLE_HV_TRANSFORMER_MENU_SCREEN = registerMenuScreen("configurable_hv_transformer",
            TransformerScreen::new);
    public static final Supplier<?> CONFIGURABLE_EHV_TRANSFORMER_MENU_SCREEN = registerMenuScreen("configurable_ehv_transformer",
            TransformerScreen::new);
    public static final Supplier<?> CONFIGURABLE_UHV_TRANSFORMER_MENU_SCREEN = registerMenuScreen("configurable_uhv_transformer",
            TransformerScreen::new);

    public static final Supplier<?> PRESS_MOLD_MAKER_MENU_SCREEN = registerMenuScreen("press_mold_maker",
            PressMoldMakerScreen::new);

    public static final Supplier<?> ALLOY_FURNACE_MENU_SCREEN = registerMenuScreen("alloy_furnace",
            AlloyFurnaceScreen::new);

    public static final Supplier<?> METAL_PRESS_MENU_SCREEN = registerMenuScreen("metal_press",
            MetalPressScreen::new);

    public static final Supplier<?> AUTO_PRESS_MOLD_MAKER_MENU_SCREEN = registerMenuScreen("auto_press_mold_maker",
            AutoPressMoldMakerScreen::new);

    public static final Supplier<?> AUTO_STONECUTTER_MENU_SCREEN = registerMenuScreen("auto_stonecutter",
            AutoStonecutterScreen::new);

    public static final Supplier<?> ASSEMBLING_MACHINE_MENU_SCREEN = registerMenuScreen("assembling_machine",
            AssemblingMachineScreen::new);

    public static final Supplier<?> INDUCTION_SMELTER_MENU_SCREEN = registerMenuScreen("induction_smelter",
            InductionSmelterScreen::new);

    public static final Supplier<?> FLUID_TANK_SMALL_SCREEN = registerMenuScreen("fluid_tank_small",
            FluidTankScreen::new);
    public static final Supplier<?> FLUID_TANK_MEDIUM_SCREEN = registerMenuScreen("fluid_tank_medium",
            FluidTankScreen::new);
    public static final Supplier<?> FLUID_TANK_LARGE_SCREEN = registerMenuScreen("fluid_tank_large",
            FluidTankScreen::new);

    public static final Supplier<?> CREATIVE_FLUID_TANK_SCREEN = registerMenuScreen("creative_fluid_tank",
            CreativeFluidTankScreen::new);

    public static final Supplier<?> XP_STORAGE_TINY_SCREEN = registerMenuScreen("xp_storage_tiny",
            XPStorageScreen::new);
    public static final Supplier<?> XP_STORAGE_SMALL_SCREEN = registerMenuScreen("xp_storage_small",
            XPStorageScreen::new);
    public static final Supplier<?> XP_STORAGE_MEDIUM_SCREEN = registerMenuScreen("xp_storage_medium",
            XPStorageScreen::new);
    public static final Supplier<?> XP_STORAGE_LARGE_SCREEN = registerMenuScreen("xp_storage_large",
            XPStorageScreen::new);
    public static final Supplier<?> XP_STORAGE_GIANT_SCREEN = registerMenuScreen("xp_storage_giant",
            XPStorageScreen::new);

    public static final Supplier<?> ITEM_SILO_TINY_SCREEN = registerMenuScreen("item_silo_tiny",
            ItemSiloScreen::new);
    public static final Supplier<?> ITEM_SILO_SMALL_SCREEN = registerMenuScreen("item_silo_small",
            ItemSiloScreen::new);
    public static final Supplier<?> ITEM_SILO_MEDIUM_SCREEN = registerMenuScreen("item_silo_medium",
            ItemSiloScreen::new);
    public static final Supplier<?> ITEM_SILO_LARGE_SCREEN = registerMenuScreen("item_silo_large",
            ItemSiloScreen::new);
    public static final Supplier<?> ITEM_SILO_GIANT_SCREEN = registerMenuScreen("item_silo_giant",
            ItemSiloScreen::new);
    public static final Supplier<?> CREATIVE_ITEM_SILO_MENU_SCREEN = registerMenuScreen("creative_item_silo",
            CreativeItemSiloScreen::new);

    public static void register(IEventBus modEventBus) {
        SCREENS.register(modEventBus);
    }
}
