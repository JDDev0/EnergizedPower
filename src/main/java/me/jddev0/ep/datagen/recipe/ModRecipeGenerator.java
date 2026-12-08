package me.jddev0.ep.datagen.recipe;

import com.mojang.datafixers.util.Either;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import me.jddev0.ep.block.entity.FluidTransposerBlockEntity;
import me.jddev0.ep.fluid.FluidStack;
import me.jddev0.ep.item.EPItems;
import me.jddev0.ep.recipe.*;
import me.jddev0.ep.registry.tags.CommonItemTags;
import me.jddev0.ep.registry.tags.EnergizedPowerItemTags;
import me.jddev0.ep.soil.EPSoilTypeTags;
import me.jddev0.ep.soil.EPSoilTypes;
import me.jddev0.ep.soil.SoilType;
import me.jddev0.ep.util.FluidUtils;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalFluidTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

import java.util.*;
import java.util.function.Supplier;

public class ModRecipeGenerator extends RecipeProvider {
    private final HolderLookup.Provider registries;

    public ModRecipeGenerator(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        this.registries = registries;

        super(recipes, advancements);
    }

    @Override
    public void buildRecipes() {
        buildCraftingRecipes();
        buildCookingRecipes();
        buildSmithingRecipes();
        buildPressMoldMakerRecipes();
        buildAlloyFurnaceRecipes();
        buildCompressorRecipes();
        buildCrusherRecipes();
        buildPulverizerRecipes();
        buildSawmillRecipes();
        buildPlantGrowthChamberRecipes();
        buildPlantGrowthChamberFertilizerRecipes();
        buildPlantGrowthChamberSoilRecipes();
        buildMetalPressRecipes();
        buildHeatGeneratorRecipes();
        buildThermalGeneratorRecipes();
        buildFluidFreezerRecipe();
        buildStoneLiquefierRecipes();
        buildStoneSolidifierRecipes();
        buildAssemblingMachineRecipes();
        buildFiltrationPlantRecipes();
        buildFluidTransposerRecipes();
        buildChargerRecipes();
        buildEnergizerRecipes();
        buildCrystalGrowthChamberRecipes();
    }

    private void buildCraftingRecipes() {
        buildItemIngredientsCraftingRecipes();

        buildFertilizerCraftingRecipes();

        buildPressMoldCraftingRecipes();

        buildUpgradeModuleCraftingRecipes();

        buildToolsCraftingRecipes();

        buildEnergyItemsCraftingRecipes();

        buildItemTransportCraftingRecipes();
        buildFluidTransportCraftingRecipes();
        buildEnergyTransportCraftingRecipes();

        buildMachineCraftingRecipes();

        buildMiscCraftingRecipes();

        buildCustomCraftingRecipes();
    }
    private void buildItemIngredientsCraftingRecipes() {
        add3x3UnpackingCraftingRecipe(has(EPBlocks.SAWDUST_BLOCK),
                ingredientOf(EPBlocks.SAWDUST_BLOCK), EPItems.SAWDUST,
                CraftingBookCategory.MISC, "", "_from_sawdust_block");
        add3x3PackingCraftingRecipe(has(CommonItemTags.DUSTS_WOOD),
                ingredientOf(CommonItemTags.DUSTS_WOOD), EPBlocks.SAWDUST_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");

        add3x3UnpackingCraftingRecipe(has(CommonItemTags.STORAGE_BLOCKS_SILICON),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON), EPItems.SILICON,
                CraftingBookCategory.MISC, "", "_from_silicon_block");
        add3x3PackingCraftingRecipe(has(CommonItemTags.SILICON),
                ingredientOf(CommonItemTags.SILICON), EPBlocks.SILICON_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");

        addMetalNuggetCraftingRecipe(CommonItemTags.INGOTS_TIN, EPItems.TIN_NUGGET);
        addMetalIngotCraftingRecipes(CommonItemTags.NUGGETS_TIN, CommonItemTags.STORAGE_BLOCKS_TIN,
                EPItems.TIN_INGOT, "tin");

        addMetalNuggetCraftingRecipe(CommonItemTags.INGOTS_STEEL, EPItems.STEEL_NUGGET);
        addMetalIngotCraftingRecipes(CommonItemTags.NUGGETS_STEEL, CommonItemTags.STORAGE_BLOCKS_STEEL,
                EPItems.STEEL_INGOT, "steel");

        add3x3PackingCraftingRecipe(has(CommonItemTags.INGOTS_TIN),
                ingredientOf(CommonItemTags.INGOTS_TIN), EPBlocks.TIN_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");
        add3x3PackingCraftingRecipe(has(CommonItemTags.INGOTS_STEEL),
                ingredientOf(CommonItemTags.INGOTS_STEEL), EPBlocks.STEEL_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");

        add3x3UnpackingCraftingRecipe(has(CommonItemTags.STORAGE_BLOCKS_ADVANCED_ALLOY),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_ADVANCED_ALLOY), EPItems.ADVANCED_ALLOY_INGOT,
                CraftingBookCategory.MISC, "", "");
        add3x3PackingCraftingRecipe(has(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY), EPBlocks.ADVANCED_ALLOY_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");

        add3x3UnpackingCraftingRecipe(has(CommonItemTags.STORAGE_BLOCKS_RAW_TIN),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_RAW_TIN), EPItems.RAW_TIN,
                CraftingBookCategory.MISC, "", "");
        add3x3PackingCraftingRecipe(has(CommonItemTags.RAW_MATERIALS_TIN),
                ingredientOf(CommonItemTags.RAW_MATERIALS_TIN), EPBlocks.RAW_TIN_BLOCK_ITEM,
                CraftingBookCategory.MISC, "", "");

        addMetalPlateCraftingRecipe(CommonItemTags.INGOTS_TIN, EPItems.TIN_PLATE);
        addMetalPlateCraftingRecipe(ConventionalItemTags.COPPER_INGOTS, EPItems.COPPER_PLATE);
        addMetalPlateCraftingRecipe(ConventionalItemTags.IRON_INGOTS, EPItems.IRON_PLATE);
        addMetalPlateCraftingRecipe(ConventionalItemTags.GOLD_INGOTS, EPItems.GOLD_PLATE);
        addMetalPlateCraftingRecipe(CommonItemTags.INGOTS_STEEL, EPItems.STEEL_PLATE);

        addMetalWireCraftingRecipe(CommonItemTags.PLATES_TIN, EPItems.TIN_WIRE);
        addMetalWireCraftingRecipe(CommonItemTags.PLATES_COPPER, EPItems.COPPER_WIRE);
        addMetalWireCraftingRecipe(CommonItemTags.PLATES_GOLD, EPItems.GOLD_WIRE);

        addShapedCraftingRecipe(has(CommonItemTags.SILICON), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'Q', ingredientOf(ConventionalItemTags.QUARTZ_GEMS),
                'T', ingredientOf(CommonItemTags.INGOTS_TIN),
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS)
        ), new String[] {
                " C ",
                "SQS",
                " T "
        }, itemStackOf(EPItems.BASIC_SOLAR_CELL), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.WIRES_COPPER), Map.of(
                'C', ingredientOf(CommonItemTags.WIRES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'S', ingredientOf(CommonItemTags.SILICON)
        ), new String[] {
                "RCR",
                "CIC",
                "SCS"
        }, itemStackOf(EPItems.BASIC_CIRCUIT), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_CIRCUIT), Map.of(
                'G', ingredientOf(CommonItemTags.WIRES_GOLD),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPItems.BASIC_CIRCUIT)
        ), new String[] {
                "GGG",
                "CBC",
                "CBC"
        }, itemStackOf(EPItems.BASIC_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD),
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'A', ingredientOf(EPItems.ADVANCED_CIRCUIT),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "GGG",
                "CBC",
                "CAC"
        }, itemStackOf(EPItems.ADVANCED_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ADVANCED_UPGRADE_MODULE), Map.of(
                'g', ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'P', ingredientOf(EPItems.PROCESSING_UNIT),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE)
        ), new String[] {
                "ggg",
                "GAG",
                "GPG"
        }, itemStackOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.QUANTUM_PROCESSING_UNIT), Map.of(
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'Q', ingredientOf(EPItems.QUANTUM_PROCESSING_UNIT),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE)
        ), new String[] {
                "SSS",
                "ERE",
                "EQE"
        }, itemStackOf(EPItems.ELITE_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(ConventionalItemTags.IRON_INGOTS), Map.of(
                'i', ingredientOf(ConventionalItemTags.IRON_NUGGETS),
                'I', ingredientOf(ConventionalItemTags.IRON_INGOTS)
        ), new String[] {
                " i ",
                "iIi",
                " i "
        }, itemStackOf(EPItems.SAW_BLADE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.SILICON), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'I', ingredientOf(ConventionalItemTags.IRON_INGOTS),
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS)
        ), new String[] {
                "CIC",
                "ISI",
                "CIC"
        }, itemStackOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.GEARS_IRON), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'I', ingredientOf(CommonItemTags.GEARS_IRON),
                'R', ingredientOf(CommonItemTags.RODS_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "IsR",
                "SBS",
                "RsI"
        }, itemStackOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.INGOTS_ENERGIZED_COPPER), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'A', ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                'E', ingredientOf(CommonItemTags.INGOTS_ENERGIZED_COPPER),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "ESE",
                "AHA",
                "ESE"
        }, itemStackOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZED_CRYSTAL_MATRIX), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CSC",
                "SAS",
                "CSC"
        }, itemStackOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.INGOTS_ENERGIZED_ALLOY), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'E', ingredientOf(CommonItemTags.INGOTS_ENERGIZED_ALLOY),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'R', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "ESE",
                "CRC",
                "ESE"
        }, itemStackOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM), CraftingBookCategory.MISC);
    }
    private void buildFertilizerCraftingRecipes() {
        addShapedCraftingRecipe(has(Items.BONE_MEAL), Map.of(
                'B', ingredientOf(Items.BONE_MEAL),
                'D', ingredientOf(Items.DANDELION),
                'b', ingredientOf(Items.BLUE_ORCHID),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'A', ingredientOf(Items.ALLIUM),
                'P', ingredientOf(Items.POPPY)
        ), new String[] {
                "DBb",
                "BLB",
                "ABP"
        }, itemStackOf(EPItems.BASIC_FERTILIZER, 4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_FERTILIZER), Map.of(
                'B', ingredientOf(EPItems.BASIC_FERTILIZER),
                'S', ingredientOf(Items.SUGAR_CANE),
                'K', ingredientOf(Items.KELP),
                's', ingredientOf(Items.SUGAR),
                'b', ingredientOf(Items.BAMBOO),
                'W', ingredientOf(Items.WHEAT_SEEDS)
        ), new String[] {
                "SBK",
                "BsB",
                "bBW"
        }, itemStackOf(EPItems.GOOD_FERTILIZER, 4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.GOOD_FERTILIZER), Map.of(
                'G', ingredientOf(EPItems.GOOD_FERTILIZER),
                'M', ingredientOf(Items.RED_MUSHROOM),
                'S', ingredientOf(Items.SWEET_BERRIES),
                'r', ingredientOf(ConventionalItemTags.RED_DYES),
                'T', ingredientOf(Items.RED_TULIP),
                'R', ingredientOf(Items.ROSE_BUSH)
        ), new String[] {
                "MGS",
                "GrG",
                "TGR"
        }, itemStackOf(EPItems.ADVANCED_FERTILIZER, 4), CraftingBookCategory.MISC);
    }
    private void buildPressMoldCraftingRecipes() {
        addPressMoldUpgradeRecipe(EPItems.BASIC_GEAR_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_STEEL), ingredientOf(CommonItemTags.INGOTS_STEEL),
                itemStackOf(EPItems.HARDENED_GEAR_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.BASIC_ROD_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_STEEL), ingredientOf(CommonItemTags.INGOTS_STEEL),
                itemStackOf(EPItems.HARDENED_ROD_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.BASIC_WIRE_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_STEEL), ingredientOf(CommonItemTags.INGOTS_STEEL),
                itemStackOf(EPItems.HARDENED_WIRE_PRESS_MOLD));

        addPressMoldUpgradeRecipe(EPItems.HARDENED_GEAR_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY), ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                itemStackOf(EPItems.ADVANCED_GEAR_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.HARDENED_ROD_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY), ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                itemStackOf(EPItems.ADVANCED_ROD_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.HARDENED_WIRE_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY), ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                itemStackOf(EPItems.ADVANCED_WIRE_PRESS_MOLD));

        addPressMoldUpgradeRecipe(EPItems.ADVANCED_GEAR_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY), ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY),
                itemStackOf(EPItems.ELITE_GEAR_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.ADVANCED_ROD_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY), ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY),
                itemStackOf(EPItems.ELITE_ROD_PRESS_MOLD));
        addPressMoldUpgradeRecipe(EPItems.ADVANCED_WIRE_PRESS_MOLD,
                ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY), ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY),
                itemStackOf(EPItems.ELITE_WIRE_PRESS_MOLD));
    }
    private void buildUpgradeModuleCraftingRecipes() {
        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "CSC",
                "RBR",
                "CSC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.SPEED_UPGRADE_MODULE_1), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                's', ingredientOf(EPItems.SPEED_UPGRADE_MODULE_1)
        ), new String[] {
                "CSC",
                "RBR",
                "CsC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.SPEED_UPGRADE_MODULE_2), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                's', ingredientOf(EPItems.SPEED_UPGRADE_MODULE_2)
        ), new String[] {
                "CSC",
                "RAR",
                "CsC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.SPEED_UPGRADE_MODULE_3), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                's', ingredientOf(EPItems.SPEED_UPGRADE_MODULE_3)
        ), new String[] {
                "CSC",
                "RAR",
                "CsC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.SPEED_UPGRADE_MODULE_4), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                's', ingredientOf(EPItems.SPEED_UPGRADE_MODULE_4)
        ), new String[] {
                "CSC",
                "rRr",
                "CsC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.SPEED_UPGRADE_MODULE_5), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                's', ingredientOf(EPItems.SPEED_UPGRADE_MODULE_5)
        ), new String[] {
                "CsC",
                "SRS",
                "CsC"
        }, itemStackOf(EPItems.SPEED_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addEliteUpgradeModuleRecipe(EPItems.SPEED_UPGRADE_MODULE_6,
                itemStackOf(EPItems.SPEED_UPGRADE_MODULE_7));
        addEliteUpgradeModuleRecipe(EPItems.SPEED_UPGRADE_MODULE_7,
                itemStackOf(EPItems.SPEED_UPGRADE_MODULE_8));

        addShapedCraftingRecipe(has(EPItems.ADVANCED_UPGRADE_MODULE), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'C', ingredientOf(CommonItemTags.WIRES_ENERGIZED_COPPER),
                'U', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE)
        ), new String[] {
                "ACA",
                "CUC",
                "ACA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_1), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'C', ingredientOf(CommonItemTags.WIRES_ENERGIZED_COPPER),
                'U', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_1)
        ), new String[] {
                "ACA",
                "CUC",
                "AEA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_2), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD),
                'U', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_2)
        ), new String[] {
                "AGA",
                "GUG",
                "AEA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_3), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD),
                'U', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_3)
        ), new String[] {
                "AGA",
                "GUG",
                "AEA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_4), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_4)
        ), new String[] {
                "ASA",
                "SUS",
                "AEA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_5), Map.of(
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_5)
        ), new String[] {
                "AEA",
                "SUS",
                "AEA"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_6), Map.of(
                'e', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_6)
        ), new String[] {
                "eEe",
                "SUS",
                "eEe"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_7), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_7), Map.of(
                'e', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_7)
        ), new String[] {
                "eEe",
                "SUS",
                "eEe"
        }, itemStackOf(EPItems.ENERGIZING_SPEED_UPGRADE_MODULE_8), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "CGC",
                "RBR",
                "CGC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_1), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_1)
        ), new String[] {
                "CGC",
                "RBR",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_2), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_2)
        ), new String[] {
                "CGC",
                "RAR",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_3), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_3)
        ), new String[] {
                "CGC",
                "RAR",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_4), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'r', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_4)
        ), new String[] {
                "CGC",
                "rRr",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_5), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_5)
        ), new String[] {
                "CEC",
                "GRG",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addEliteUpgradeModuleRecipe(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_6,
                itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_7));
        addEliteUpgradeModuleRecipe(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_7,
                itemStackOf(EPItems.ENERGY_EFFICIENCY_UPGRADE_MODULE_8));

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "GAG",
                "RBR",
                "GAG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_1), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_1)
        ), new String[] {
                "GAG",
                "RBR",
                "GEG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_2), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'a', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_2)
        ), new String[] {
                "GaG",
                "RAR",
                "GEG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_3), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'a', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_3)
        ), new String[] {
                "GaG",
                "RAR",
                "GEG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_4), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'r', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_4)
        ), new String[] {
                "GAG",
                "rRr",
                "GEG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_5), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_5)
        ), new String[] {
                "GEG",
                "ARA",
                "GEG"
        }, itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addEliteUpgradeModuleRecipe(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_6,
                itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_7));
        addEliteUpgradeModuleRecipe(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_7,
                itemStackOf(EPItems.ENERGY_PRODUCTION_UPGRADE_MODULE_8));

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'c', ingredientOf(ItemTags.COALS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "CTC",
                "cBc",
                "CTC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_1), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'c', ingredientOf(ItemTags.COALS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_1)
        ), new String[] {
                "CTC",
                "cBc",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_2), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'c', ingredientOf(ItemTags.COALS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_2)
        ), new String[] {
                "CTC",
                "cAc",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_3), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'c', ingredientOf(ItemTags.COALS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_3)
        ), new String[] {
                "CTC",
                "cAc",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_4), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'c', ingredientOf(ItemTags.COALS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_4)
        ), new String[] {
                "CTC",
                "cRc",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_5), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_5)
        ), new String[] {
                "CEC",
                "TRT",
                "CEC"
        }, itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addEliteUpgradeModuleRecipe(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_6,
                itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_7));
        addEliteUpgradeModuleRecipe(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_7,
                itemStackOf(EPItems.ENERGY_CAPACITY_UPGRADE_MODULE_8));

        addShapedCraftingRecipe(has(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE)
        ), new String[] {
                "GCG",
                "rRr",
                "GCG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.DURATION_UPGRADE_MODULE_1), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'D', ingredientOf(EPItems.DURATION_UPGRADE_MODULE_1)
        ), new String[] {
                "GCG",
                "rRr",
                "GDG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.DURATION_UPGRADE_MODULE_2), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'D', ingredientOf(EPItems.DURATION_UPGRADE_MODULE_2)
        ), new String[] {
                "GCG",
                "rRr",
                "GDG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.DURATION_UPGRADE_MODULE_3), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'D', ingredientOf(EPItems.DURATION_UPGRADE_MODULE_3)
        ), new String[] {
                "GCG",
                "rRr",
                "GDG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.DURATION_UPGRADE_MODULE_4), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'D', ingredientOf(EPItems.DURATION_UPGRADE_MODULE_4)
        ), new String[] {
                "GCG",
                "rRr",
                "GDG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.DURATION_UPGRADE_MODULE_5), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'D', ingredientOf(EPItems.DURATION_UPGRADE_MODULE_5)
        ), new String[] {
                "GDG",
                "CRC",
                "GDG"
        }, itemStackOf(EPItems.DURATION_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ADVANCED_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE)
        ), new String[] {
                "GRG",
                "RAR",
                "GRG"
        }, itemStackOf(EPItems.RANGE_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.RANGE_UPGRADE_MODULE_1), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'R', ingredientOf(EPItems.RANGE_UPGRADE_MODULE_1)
        ), new String[] {
                "GrG",
                "rAr",
                "GRG"
        }, itemStackOf(EPItems.RANGE_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.RANGE_UPGRADE_MODULE_2), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'R', ingredientOf(EPItems.RANGE_UPGRADE_MODULE_2)
        ), new String[] {
                "GrG",
                "rAr",
                "GRG"
        }, itemStackOf(EPItems.RANGE_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM)
        ), new String[] {
                "IFI",
                "RBR",
                "IFI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_1), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_1)
        ), new String[] {
                "IFI",
                "RBR",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_2), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_2)
        ), new String[] {
                "IFI",
                "RAR",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_3), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_3)
        ), new String[] {
                "IFI",
                "RAR",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_4), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_4)
        ), new String[] {
                "IFI",
                "rRr",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_5), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_5)
        ), new String[] {
                "IEI",
                "FRF",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_DEPTH_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'b', ingredientOf(Items.BLAST_FURNACE)
        ), new String[] {
                "CSC",
                "RBR",
                "CbC"
        }, itemStackOf(EPItems.BLAST_FURNACE_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM)
        ), new String[] {
                "IRI",
                "FBF",
                "IRI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_1), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_1)
        ), new String[] {
                "IRI",
                "FBF",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_2), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_2)
        ), new String[] {
                "IRI",
                "FAF",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_3), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_3)
        ), new String[] {
                "IRI",
                "FAF",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_4), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'F', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'E', ingredientOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_4)
        ), new String[] {
                "IrI",
                "FRF",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_5), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'E', ingredientOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_5)
        ), new String[] {
                "IEI",
                "rRr",
                "IEI"
        }, itemStackOf(EPItems.EXTRACTION_RANGE_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                's', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'S', ingredientOf(Items.SMOKER)
        ), new String[] {
                "CsC",
                "RBR",
                "CSC"
        }, itemStackOf(EPItems.SMOKER_UPGRADE_MODULE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'S', ingredientOf(CommonItemTags.SILICON),
                'b', ingredientOf(EPItems.BASIC_SOLAR_CELL),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "GSG",
                "bBb",
                "GSG"
        }, itemStackOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.MOON_LIGHT_UPGRADE_MODULE_1), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.ADVANCED_SOLAR_CELL),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'M', ingredientOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_1)
        ), new String[] {
                "GSG",
                "BAB",
                "GMG"
        }, itemStackOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.MOON_LIGHT_UPGRADE_MODULE_2), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.REINFORCED_ADVANCED_SOLAR_CELL),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'M', ingredientOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_2)
        ), new String[] {
                "GSG",
                "BRB",
                "GMG"
        }, itemStackOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.MOON_LIGHT_UPGRADE_MODULE_3), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(EPItems.ELITE_SOLAR_CELL),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'M', ingredientOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_3)
        ), new String[] {
                "ECE",
                "eUe",
                "EME"
        }, itemStackOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.MOON_LIGHT_UPGRADE_MODULE_4), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(EPItems.ELITE_SOLAR_CELL),
                'U', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'M', ingredientOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_4)
        ), new String[] {
                "ECE",
                "eUe",
                "EME"
        }, itemStackOf(EPItems.MOON_LIGHT_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'b', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "TbT",
                "IBI",
                "TbT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_1), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'b', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_1)
        ), new String[] {
                "TbT",
                "IBI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_2), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_2)
        ), new String[] {
                "TFT",
                "IAI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_3), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_3)
        ), new String[] {
                "TFT",
                "IAI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_4), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_4)
        ), new String[] {
                "TET",
                "IRI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_5), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_5)
        ), new String[] {
                "TiT",
                "ERE",
                "TiT"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_6), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'I', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_6)
        ), new String[] {
                "CIC",
                "TET",
                "CIC"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_7), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_7), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'I', ingredientOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_7)
        ), new String[] {
                "CIC",
                "TET",
                "CIC"
        }, itemStackOf(EPItems.ITEM_EJECTOR_UPGRADE_MODULE_8), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'H', ingredientOf(Items.HOPPER),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "THT",
                "IBI",
                "THT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_1), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'H', ingredientOf(Items.HOPPER),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_1)
        ), new String[] {
                "THT",
                "IBI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_2), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'H', ingredientOf(Items.HOPPER),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_2)
        ), new String[] {
                "THT",
                "IAI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_3), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'H', ingredientOf(Items.HOPPER),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_3)
        ), new String[] {
                "THT",
                "IAI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_4), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'H', ingredientOf(Items.HOPPER),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_4)
        ), new String[] {
                "THT",
                "IRI",
                "TiT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_5), Map.of(
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'H', ingredientOf(Items.HOPPER),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'i', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_5)
        ), new String[] {
                "TiT",
                "HRH",
                "TiT"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_6), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'H', ingredientOf(Items.HOPPER),
                'E', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'I', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_6)
        ), new String[] {
                "CIC",
                "HEH",
                "CIC"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_7), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ITEM_PULLING_UPGRADE_MODULE_7), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'H', ingredientOf(Items.HOPPER),
                'E', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'I', ingredientOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_7)
        ), new String[] {
                "CIC",
                "HEH",
                "CIC"
        }, itemStackOf(EPItems.ITEM_PULLING_UPGRADE_MODULE_8), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_UPGRADE_MODULE), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'E', ingredientOf(Items.EXPERIENCE_BOTTLE),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE)
        ), new String[] {
                "GLG",
                "EBE",
                "GLG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.XP_EXTRACTION_UPGRADE_MODULE_1), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'E', ingredientOf(Items.EXPERIENCE_BOTTLE),
                'B', ingredientOf(EPItems.BASIC_UPGRADE_MODULE),
                'X', ingredientOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_1)
        ), new String[] {
                "GLG",
                "EBE",
                "GXG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.XP_EXTRACTION_UPGRADE_MODULE_2), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'E', ingredientOf(Items.EXPERIENCE_BOTTLE),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'X', ingredientOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_2)
        ), new String[] {
                "GLG",
                "EAE",
                "GXG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.XP_EXTRACTION_UPGRADE_MODULE_3), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'E', ingredientOf(Items.EXPERIENCE_BOTTLE),
                'A', ingredientOf(EPItems.ADVANCED_UPGRADE_MODULE),
                'X', ingredientOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_3)
        ), new String[] {
                "GLG",
                "EAE",
                "GXG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.XP_EXTRACTION_UPGRADE_MODULE_4), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'E', ingredientOf(Items.EXPERIENCE_BOTTLE),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'X', ingredientOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_4)
        ), new String[] {
                "GLG",
                "ERE",
                "GXG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.XP_EXTRACTION_UPGRADE_MODULE_5), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_UPGRADE_MODULE),
                'X', ingredientOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_5)
        ), new String[] {
                "GXG",
                "LRL",
                "GXG"
        }, itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_6), CraftingBookCategory.MISC);

        addEliteUpgradeModuleRecipe(EPItems.XP_EXTRACTION_UPGRADE_MODULE_6,
                itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_7));
        addEliteUpgradeModuleRecipe(EPItems.XP_EXTRACTION_UPGRADE_MODULE_7,
                itemStackOf(EPItems.XP_EXTRACTION_UPGRADE_MODULE_8));
    }
    private void buildToolsCraftingRecipes() {
        addHammerCraftingRecipe(ItemTags.WOODEN_TOOL_MATERIALS, EPItems.WOODEN_HAMMER);
        addHammerCraftingRecipe(ItemTags.STONE_TOOL_MATERIALS, EPItems.STONE_HAMMER);
        addHammerCraftingRecipe(ItemTags.COPPER_TOOL_MATERIALS, EPItems.COPPER_HAMMER);
        addHammerCraftingRecipe(ItemTags.IRON_TOOL_MATERIALS, EPItems.IRON_HAMMER);
        addHammerCraftingRecipe(ItemTags.GOLD_TOOL_MATERIALS, EPItems.GOLDEN_HAMMER);
        addHammerCraftingRecipe(ItemTags.DIAMOND_TOOL_MATERIALS, EPItems.DIAMOND_HAMMER);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'i', ingredientOf(ConventionalItemTags.IRON_NUGGETS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'S', ingredientOf(ConventionalItemTags.WOODEN_RODS)
        ), new String[] {
                "I I",
                " i ",
                "S S"
        }, itemStackOf(EPItems.CUTTER), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(ConventionalItemTags.IRON_INGOTS), Map.of(
                'i', ingredientOf(ConventionalItemTags.IRON_NUGGETS),
                'I', ingredientOf(ConventionalItemTags.IRON_INGOTS)
        ), new String[] {
                " I ",
                " iI",
                "i  "
        }, itemStackOf(EPItems.WRENCH), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.WRENCH), Map.of(
                'I', ingredientOf(ConventionalItemTags.IRON_NUGGETS),
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'W', ingredientOf(EPItems.WRENCH)
        ), new String[] {
                "CSI",
                "SWS",
                "ISC"
        }, itemStackOf(EPItems.MACHINE_CONFIGURATOR), CraftingBookCategory.MISC);
    }
    private void buildEnergyItemsCraftingRecipes() {
        addShapedCraftingRecipe(has(ConventionalItemTags.COPPER_INGOTS), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'c', ingredientOf(ItemTags.COALS)
        ), new String[] {
                "T T",
                "CRC",
                "CcC"
        }, itemStackOf(EPItems.BATTERY_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_1), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'c', ingredientOf(ItemTags.COALS),
                'B', ingredientOf(EPItems.BATTERY_1)
        ), new String[] {
                "T T",
                "CBC",
                "IcI"
        }, itemStackOf(EPItems.BATTERY_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_2), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.BATTERY_2)
        ), new String[] {
                "T T",
                "BCB",
                "CSC"
        }, itemStackOf(EPItems.BATTERY_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_3), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.BATTERY_3)
        ), new String[] {
                "T T",
                "CBC",
                "SIS"
        }, itemStackOf(EPItems.BATTERY_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_4), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.BATTERY_4)
        ), new String[] {
                "T T",
                "BSB",
                "IRI"
        }, itemStackOf(EPItems.BATTERY_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_5), Map.of(
                'T', ingredientOf(CommonItemTags.NUGGETS_TIN),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'B', ingredientOf(EPItems.BATTERY_5)
        ), new String[] {
                "T T",
                "EBE",
                "EBE"
        }, itemStackOf(EPItems.BATTERY_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_6), Map.of(
                'G', ingredientOf(ConventionalItemTags.GOLD_NUGGETS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'S', ingredientOf(CommonItemTags.SILICON),
                'B', ingredientOf(EPItems.BATTERY_6)
        ), new String[] {
                "G G",
                "EBE",
                "SBS"
        }, itemStackOf(EPItems.BATTERY_7), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_7), Map.of(
                'G', ingredientOf(ConventionalItemTags.GOLD_NUGGETS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'B', ingredientOf(EPItems.BATTERY_7)
        ), new String[] {
                "G G",
                "EBE",
                "ABA"
        }, itemStackOf(EPItems.BATTERY_8), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_8), Map.of(
                'G', ingredientOf(ConventionalItemTags.GOLD_NUGGETS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'B', ingredientOf(EPItems.BATTERY_8)
        ), new String[] {
                "G G",
                "BEB",
                "ESE"
        }, itemStackOf(EPItems.BATTERY_9), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_9), Map.of(
                'G', ingredientOf(ConventionalItemTags.GOLD_NUGGETS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'B', ingredientOf(EPItems.BATTERY_9)
        ), new String[] {
                "G G",
                "EBE",
                "EBE"
        }, itemStackOf(EPItems.BATTERY_10), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.COAL_ENGINE_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'c', ingredientOf(CommonItemTags.PLATES_COPPER),
                'C', ingredientOf(EPBlocks.COAL_ENGINE_ITEM)
        ), new String[] {
                "SIS",
                "RCR",
                "cIc"
        }, itemStackOf(EPItems.INVENTORY_COAL_ENGINE), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.CHARGER_ITEM), Map.of(
                'c', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(EPBlocks.CHARGER_ITEM)
        ), new String[] {
                "SIS",
                "RCR",
                "cIc"
        }, itemStackOf(EPItems.INVENTORY_CHARGER), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TELEPORTER_ITEM), Map.of(
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'c', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'T', ingredientOf(EPBlocks.TELEPORTER_ITEM)
        ), new String[] {
                "CcC",
                "RTR",
                "GcG"
        }, itemStackOf(EPItems.INVENTORY_TELEPORTER), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_3), Map.of(
                'b', ingredientOf(EPItems.BASIC_CIRCUIT),
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPItems.BATTERY_3)
        ), new String[] {
                "S S",
                "bRb",
                "CBC"
        }, itemStackOf(EPItems.ENERGY_ANALYZER), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BATTERY_3), Map.of(
                'b', ingredientOf(EPItems.BASIC_CIRCUIT),
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS),
                'B', ingredientOf(EPItems.BATTERY_3)
        ), new String[] {
                "S S",
                "bLb",
                "CBC"
        }, itemStackOf(EPItems.FLUID_ANALYZER), CraftingBookCategory.MISC);
    }
    private void buildItemTransportCraftingRecipes() {
        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'L', ingredientOf(ConventionalItemTags.LEATHERS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS)
        ), new String[] {
                "   ",
                "LLL",
                "IRI"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM, 6), CraftingBookCategory.MISC,
                "item_conveyor_belt", "_from_leather");

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'K', ingredientOf(Items.DRIED_KELP),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS)
        ), new String[] {
                "   ",
                "KKK",
                "IRI"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM, 6), CraftingBookCategory.MISC,
                "item_conveyor_belt", "_from_dried_kelp");

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'S', ingredientOf(CommonItemTags.PLATES_STEEL),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM)
        ), new String[] {
                "RIR",
                "SBS",
                "RIR"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.GEARS_STEEL), Map.of(
                'G', ingredientOf(CommonItemTags.GEARS_STEEL),
                'S', ingredientOf(CommonItemTags.RODS_STEEL),
                'r', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM)
        ), new String[] {
                "GSG",
                "rFr",
                "GSG"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY), Map.of(
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM)
        ), new String[] {
                "RCR",
                "AEA",
                "RCR"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.NORMAL_COBBLESTONES),
                'c', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_ITEM),
                'H', ingredientOf(Items.HOPPER)
        ), new String[] {
                "CCC",
                "CHC",
                "CcC"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'b', ingredientOf(Items.BRICKS),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER)
        ), new String[] {
                "bbb",
                "bBb",
                "SFS"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_LOADER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_STEEL),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "IiI",
                "sFs",
                "SES"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_LOADER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "CCC",
                "AEA",
                "STS"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_LOADER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.NORMAL_COBBLESTONES),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'R', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_REDSTONE),
                'L', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "CRC",
                "ILI",
                "CRC"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SORTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'b', ingredientOf(Items.BRICKS),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SORTER_ITEM)
        ), new String[] {
                "bbb",
                "bBb",
                "SFS"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SORTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_STEEL),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SORTER_ITEM)
        ), new String[] {
                "IiI",
                "sFs",
                "SES"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SORTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SORTER_ITEM)
        ), new String[] {
                "CCC",
                "AEA",
                "STS"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SORTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.NORMAL_COBBLESTONES),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'l', ingredientOf(Items.LEVER),
                'L', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "ClC",
                "ILI",
                "CRC"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SWITCH_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'b', ingredientOf(Items.BRICKS),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SWITCH_ITEM)
        ), new String[] {
                "bbb",
                "bBb",
                "SFS"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SWITCH_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_STEEL),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SWITCH_ITEM)
        ), new String[] {
                "IiI",
                "sFs",
                "SES"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SWITCH_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SWITCH_ITEM)
        ), new String[] {
                "CCC",
                "AEA",
                "STS"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SWITCH_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.NORMAL_COBBLESTONES),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'L', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "CIC",
                "ILI",
                "CRC"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SPLITTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'b', ingredientOf(Items.BRICKS),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_SPLITTER_ITEM)
        ), new String[] {
                "bbb",
                "bBb",
                "SFS"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SPLITTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_STEEL),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_SPLITTER_ITEM)
        ), new String[] {
                "IiI",
                "sFs",
                "SES"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SPLITTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_SPLITTER_ITEM)
        ), new String[] {
                "CCC",
                "AEA",
                "STS"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_SPLITTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.NORMAL_COBBLESTONES),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'L', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_LOADER_ITEM)
        ), new String[] {
                "CRC",
                "ILI",
                "CIC"
        }, itemStackOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_MERGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'b', ingredientOf(Items.BRICKS),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_ITEM_CONVEYOR_BELT_MERGER_ITEM)
        ), new String[] {
                "bbb",
                "bBb",
                "SFS"
        }, itemStackOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_MERGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_STEEL),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'S', ingredientOf(Items.SMOOTH_STONE),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_ITEM),
                'F', ingredientOf(EPBlocks.FAST_ITEM_CONVEYOR_BELT_MERGER_ITEM)
        ), new String[] {
                "IiI",
                "sFs",
                "SES"
        }, itemStackOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_MERGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'T', ingredientOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_ITEM),
                'E', ingredientOf(EPBlocks.EXPRESS_ITEM_CONVEYOR_BELT_MERGER_ITEM)
        ), new String[] {
                "CCC",
                "AEA",
                "STS"
        }, itemStackOf(EPBlocks.TURBO_ITEM_CONVEYOR_BELT_MERGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'B', ingredientOf(ConventionalItemTags.WOODEN_BARRELS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON)
        ), new String[] {
                "III",
                "IBI",
                "III"
        }, itemStackOf(EPBlocks.ITEM_SILO_TINY_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ITEM_SILO_TINY_ITEM), Map.of(
                'S', ingredientOf(EPBlocks.ITEM_SILO_TINY_ITEM),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.PLATES_IRON)
        ), new String[] {
                "IiI",
                "iSi",
                "IiI"
        }, itemStackOf(EPBlocks.ITEM_SILO_SMALL_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ITEM_SILO_SMALL_ITEM), Map.of(
                'S', ingredientOf(EPBlocks.ITEM_SILO_SMALL_ITEM),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                's', ingredientOf(CommonItemTags.PLATES_STEEL)
        ), new String[] {
                "IsI",
                "sSs",
                "IsI"
        }, itemStackOf(EPBlocks.ITEM_SILO_MEDIUM_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ITEM_SILO_MEDIUM_ITEM), Map.of(
                'S', ingredientOf(EPBlocks.ITEM_SILO_MEDIUM_ITEM),
                'B', ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL),
                's', ingredientOf(CommonItemTags.PLATES_STEEL)
        ), new String[] {
                "BsB",
                "sSs",
                "BsB"
        }, itemStackOf(EPBlocks.ITEM_SILO_LARGE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ITEM_SILO_LARGE_ITEM), Map.of(
                'S', ingredientOf(EPBlocks.ITEM_SILO_LARGE_ITEM),
                's', ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL)
        ), new String[] {
                "sss",
                "sSs",
                "sss"
        }, itemStackOf(EPBlocks.ITEM_SILO_GIANT_ITEM), CraftingBookCategory.MISC);
    }
    private void buildFluidTransportCraftingRecipes() {
        addShapedCraftingRecipe(has(CommonItemTags.PLATES_COPPER), Map.of(
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                'c', ingredientOf(CommonItemTags.PLATES_COPPER)
        ), new String[] {
                "CcC",
                "CcC",
                "CcC"
        }, itemStackOf(EPBlocks.COPPER_FLUID_PIPE_ITEM, 12), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                        'I', ingredientOf(ConventionalItemTags.IRON_INGOTS),
                        'i', ingredientOf(CommonItemTags.PLATES_IRON)
                ), new String[] {
                        "IiI",
                        "IiI",
                        "IiI"
                }, itemStackOf(EPBlocks.IRON_FLUID_PIPE_ITEM, 12), CraftingBookCategory.MISC,
                "", "", "iron_");

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_GOLD), Map.of(
                'G', ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                'g', ingredientOf(CommonItemTags.PLATES_GOLD)
        ), new String[] {
                "GgG",
                "GgG",
                "GgG"
        }, itemStackOf(EPBlocks.GOLDEN_FLUID_PIPE_ITEM, 12), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_STEEL), Map.of(
                'S', ingredientOf(CommonItemTags.INGOTS_STEEL),
                's', ingredientOf(CommonItemTags.PLATES_STEEL)
        ), new String[] {
                "SsS",
                "SsS",
                "SsS"
        }, itemStackOf(EPBlocks.STEEL_FLUID_PIPE_ITEM, 12), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON)
        ), new String[] {
                "IGI",
                "IGI",
                "IGI"
        }, itemStackOf(EPBlocks.FLUID_TANK_SMALL_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FLUID_TANK_SMALL_ITEM), Map.of(
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'S', ingredientOf(CommonItemTags.PLATES_STEEL)
        ), new String[] {
                "SFS",
                "SFS",
                "SFS"
        }, itemStackOf(EPBlocks.FLUID_TANK_MEDIUM_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.FLUID_TANK_MEDIUM_ITEM), Map.of(
                'F', ingredientOf(EPBlocks.FLUID_TANK_MEDIUM_ITEM),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL)
        ), new String[] {
                "SFS",
                "SFS",
                "SFS"
        }, itemStackOf(EPBlocks.FLUID_TANK_LARGE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.PLATES_IRON), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS)
        ), new String[] {
                "IGI",
                "GLG",
                "IGI"
        }, itemStackOf(EPBlocks.XP_STORAGE_TINY_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.XP_STORAGE_TINY_ITEM), Map.of(
                'X', ingredientOf(EPBlocks.XP_STORAGE_TINY_ITEM),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS)
        ), new String[] {
                "ILI",
                "XIX",
                "ILI"
        }, itemStackOf(EPBlocks.XP_STORAGE_SMALL_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.XP_STORAGE_SMALL_ITEM), Map.of(
                'X', ingredientOf(EPBlocks.XP_STORAGE_SMALL_ITEM),
                'S', ingredientOf(CommonItemTags.PLATES_STEEL),
                'L', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_LAPIS)
        ), new String[] {
                "SLS",
                "XSX",
                "SLS"
        }, itemStackOf(EPBlocks.XP_STORAGE_MEDIUM_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.XP_STORAGE_MEDIUM_ITEM), Map.of(
                'X', ingredientOf(EPBlocks.XP_STORAGE_MEDIUM_ITEM),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL),
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY)
        ), new String[] {
                "CXC",
                "XSX",
                "CXC"
        }, itemStackOf(EPBlocks.XP_STORAGE_LARGE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.XP_STORAGE_LARGE_ITEM), Map.of(
                'X', ingredientOf(EPBlocks.XP_STORAGE_LARGE_ITEM),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL),
                'C', ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY)
        ), new String[] {
                "CXC",
                "XSX",
                "CXC"
        }, itemStackOf(EPBlocks.XP_STORAGE_GIANT_ITEM), CraftingBookCategory.MISC);
    }
    private void buildEnergyTransportCraftingRecipes() {
        addBasicCableCraftingRecipes(CommonItemTags.INGOTS_TIN, CommonItemTags.WIRES_TIN,
                itemStackOf(EPBlocks.TIN_CABLE_ITEM, 9));

        addBasicCableCraftingRecipes(ConventionalItemTags.COPPER_INGOTS, CommonItemTags.WIRES_COPPER,
                itemStackOf(EPBlocks.COPPER_CABLE_ITEM, 6));
        addBasicCableCraftingRecipes(ConventionalItemTags.GOLD_INGOTS, CommonItemTags.WIRES_GOLD,
                itemStackOf(EPBlocks.GOLD_CABLE_ITEM, 6));

        addBasicCableCraftingRecipes(CommonItemTags.INGOTS_ENERGIZED_COPPER, CommonItemTags.WIRES_ENERGIZED_COPPER,
                itemStackOf(EPBlocks.ENERGIZED_COPPER_CABLE_ITEM, 3));
        addBasicCableCraftingRecipes(CommonItemTags.INGOTS_ENERGIZED_GOLD, CommonItemTags.WIRES_ENERGIZED_GOLD,
                itemStackOf(EPBlocks.ENERGIZED_GOLD_CABLE_ITEM, 3));

        addShapedCraftingRecipe(has(EPItems.ENERGIZED_CRYSTAL_MATRIX), Map.of(
                'I', ingredientOf(EPItems.CABLE_INSULATOR),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX)
        ), new String[] {
                "ICI",
                "ICI",
                "ICI"
        }, itemStackOf(EPBlocks.ENERGIZED_CRYSTAL_MATRIX_CABLE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(CommonItemTags.WIRES_SUPERCONDUCTOR), Map.of(
                'I', ingredientOf(EPItems.CABLE_INSULATOR),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR)
        ), new String[] {
                "ISI",
                "ISI",
                "ISI"
        }, itemStackOf(EPBlocks.SUPERCONDUCTIVE_CABLE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'M', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CSI",
                "RMR",
                "CSI"
        }, itemStackOf(EPBlocks.LV_TRANSFORMER_1_TO_N_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'M', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CSI",
                "SMR",
                "CRI"
        }, itemStackOf(EPBlocks.LV_TRANSFORMER_3_TO_3_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'M', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CRI",
                "SMS",
                "CRI"
        }, itemStackOf(EPBlocks.LV_TRANSFORMER_N_TO_1_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                        'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                        'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                        'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                        'M', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                        'T', ingredientOf(EPBlocks.LV_TRANSFORMER_1_TO_N_ITEM)
                ), new String[] {
                        "CTI",
                        "SMS",
                        "CTI"
                }, itemStackOf(EPBlocks.MV_TRANSFORMER_1_TO_N_ITEM), CraftingBookCategory.MISC,
                "", "", "mv_");

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                        'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                        'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                        'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                        'M', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                        'T', ingredientOf(EPBlocks.LV_TRANSFORMER_3_TO_3_ITEM)
                ), new String[] {
                        "CTI",
                        "SMS",
                        "CTI"
                }, itemStackOf(EPBlocks.MV_TRANSFORMER_3_TO_3_ITEM), CraftingBookCategory.MISC,
                "", "", "mv_");

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                        'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                        'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                        'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                        'M', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                        'T', ingredientOf(EPBlocks.LV_TRANSFORMER_N_TO_1_ITEM)
                ), new String[] {
                        "CTI",
                        "SMS",
                        "CTI"
                }, itemStackOf(EPBlocks.MV_TRANSFORMER_N_TO_1_ITEM), CraftingBookCategory.MISC,
                "", "", "mv_");

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'M', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.MV_TRANSFORMER_1_TO_N_ITEM)
        ), new String[] {
                "GTG",
                "SMS",
                "GTG"
        }, itemStackOf(EPBlocks.HV_TRANSFORMER_1_TO_N_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'M', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.MV_TRANSFORMER_3_TO_3_ITEM)
        ), new String[] {
                "GTG",
                "SMS",
                "GTG"
        }, itemStackOf(EPBlocks.HV_TRANSFORMER_3_TO_3_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'M', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.MV_TRANSFORMER_N_TO_1_ITEM)
        ), new String[] {
                "GTG",
                "SMS",
                "GTG"
        }, itemStackOf(EPBlocks.HV_TRANSFORMER_N_TO_1_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'M', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.HV_TRANSFORMER_1_TO_N_ITEM)
        ), new String[] {
                "CTC",
                "SMS",
                "CTC"
        }, itemStackOf(EPBlocks.EHV_TRANSFORMER_1_TO_N_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'M', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.HV_TRANSFORMER_3_TO_3_ITEM)
        ), new String[] {
                "CTC",
                "SMS",
                "CTC"
        }, itemStackOf(EPBlocks.EHV_TRANSFORMER_3_TO_3_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'M', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.HV_TRANSFORMER_N_TO_1_ITEM)
        ), new String[] {
                "CTC",
                "SMS",
                "CTC"
        }, itemStackOf(EPBlocks.EHV_TRANSFORMER_N_TO_1_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'M', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.EHV_TRANSFORMER_1_TO_N_ITEM)
        ), new String[] {
                "ETE",
                "SMS",
                "ETE"
        }, itemStackOf(EPBlocks.UHV_TRANSFORMER_1_TO_N_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'M', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.EHV_TRANSFORMER_3_TO_3_ITEM)
        ), new String[] {
                "ETE",
                "SMS",
                "ETE"
        }, itemStackOf(EPBlocks.UHV_TRANSFORMER_3_TO_3_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'M', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.EHV_TRANSFORMER_N_TO_1_ITEM)
        ), new String[] {
                "ETE",
                "SMS",
                "ETE"
        }, itemStackOf(EPBlocks.UHV_TRANSFORMER_N_TO_1_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'B', ingredientOf(EPItems.BASIC_CIRCUIT),
                'M', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CSI",
                "BMB",
                "CSI"
        }, itemStackOf(EPBlocks.CONFIGURABLE_LV_TRANSFORMER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'B', ingredientOf(EPItems.BASIC_CIRCUIT),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'M', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.CONFIGURABLE_LV_TRANSFORMER_ITEM)
        ), new String[] {
                "CTI",
                "BMB",
                "CTI"
        }, itemStackOf(EPBlocks.CONFIGURABLE_MV_TRANSFORMER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'A', ingredientOf(EPItems.ADVANCED_CIRCUIT),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'M', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.CONFIGURABLE_MV_TRANSFORMER_ITEM)
        ), new String[] {
                "GTG",
                "AMA",
                "GTG"
        }, itemStackOf(EPBlocks.CONFIGURABLE_HV_TRANSFORMER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'R', ingredientOf(EPItems.PROCESSING_UNIT),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'M', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.CONFIGURABLE_HV_TRANSFORMER_ITEM)
        ), new String[] {
                "CTC",
                "RMR",
                "CTC"
        }, itemStackOf(EPBlocks.CONFIGURABLE_EHV_TRANSFORMER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'Q', ingredientOf(EPItems.QUANTUM_PROCESSING_UNIT),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'M', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'T', ingredientOf(EPBlocks.CONFIGURABLE_EHV_TRANSFORMER_ITEM)
        ), new String[] {
                "ETE",
                "QMQ",
                "ETE"
        }, itemStackOf(EPBlocks.CONFIGURABLE_UHV_TRANSFORMER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPItems.BATTERY_5),
                'M', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CBC",
                "BMB",
                "SBS"
        }, itemStackOf(EPBlocks.BATTERY_BOX_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'B', ingredientOf(EPItems.BATTERY_8),
                'M', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "EBE",
                "BMB",
                "BSB"
        }, itemStackOf(EPBlocks.ADVANCED_BATTERY_BOX_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'B', ingredientOf(EPItems.BATTERY_10),
                'M', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM)
        ), new String[] {
                "EBE",
                "BMB",
                "BSB"
        }, itemStackOf(EPBlocks.ELITE_BATTERY_BOX_ITEM), CraftingBookCategory.MISC);

        addShapelessCraftingRecipe(has(EPBlocks.BATTERY_BOX_ITEM), List.of(
                ingredientOf(EPBlocks.BATTERY_BOX_ITEM),
                ingredientOf(Items.MINECART)
        ), itemStackOf(EPItems.BATTERY_BOX_MINECART), CraftingBookCategory.MISC);

        addShapelessCraftingRecipe(has(EPBlocks.ADVANCED_BATTERY_BOX_ITEM), List.of(
                ingredientOf(EPBlocks.ADVANCED_BATTERY_BOX_ITEM),
                ingredientOf(Items.MINECART)
        ), itemStackOf(EPItems.ADVANCED_BATTERY_BOX_MINECART), CraftingBookCategory.MISC);

        addShapelessCraftingRecipe(has(EPBlocks.ELITE_BATTERY_BOX_ITEM), List.of(
                ingredientOf(EPBlocks.ELITE_BATTERY_BOX_ITEM),
                ingredientOf(Items.MINECART)
        ), itemStackOf(EPItems.ELITE_BATTERY_BOX_MINECART), CraftingBookCategory.MISC);
    }
    private void buildMachineCraftingRecipes() {
        addShapedCraftingRecipe(has(Items.SMOOTH_STONE), Map.of(
                'S', ingredientOf(Items.SMOOTH_STONE),
                'B', ingredientOf(Items.BRICKS),
                's', ingredientOf(ItemTags.SHOVELS)
        ), new String[] {
                "BBB",
                "BsB",
                "SSS"
        }, itemStackOf(EPBlocks.PRESS_MOLD_MAKER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(Items.FURNACE), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'B', ingredientOf(Items.BRICKS),
                'F', ingredientOf(Items.FURNACE)
        ), new String[] {
                "III",
                "FIF",
                "BBB"
        }, itemStackOf(EPBlocks.ALLOY_FURNACE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'b', ingredientOf(EPItems.BASIC_CIRCUIT),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'T', ingredientOf(Items.CRAFTING_TABLE)
        ), new String[] {
                "CTC",
                "bBb",
                "ITI"
        }, itemStackOf(EPBlocks.AUTO_CRAFTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME), Map.of(
                'c', ingredientOf(EPItems.ADVANCED_CIRCUIT),
                'P', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'a', ingredientOf(EPBlocks.AUTO_CRAFTER_ITEM)
        ), new String[] {
                "GaG",
                "cAc",
                "PaP"
        }, itemStackOf(EPBlocks.ADVANCED_AUTO_CRAFTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME), Map.of(
                'Q', ingredientOf(EPItems.QUANTUM_PROCESSING_UNIT),
                'e', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'E', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'a', ingredientOf(EPBlocks.ADVANCED_AUTO_CRAFTER_ITEM)
        ), new String[] {
                "eae",
                "QEQ",
                "eae"
        }, itemStackOf(EPBlocks.ELITE_AUTO_CRAFTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                's', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'S', ingredientOf(Items.STONECUTTER)
        ), new String[] {
                "CsC",
                "SBS",
                "CIC"
        }, itemStackOf(EPBlocks.CRUSHER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'c', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'C', ingredientOf(EPBlocks.CRUSHER_ITEM)
        ), new String[] {
                "aCa",
                "FAF",
                "cCc"
        }, itemStackOf(EPBlocks.ADVANCED_CRUSHER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'S', ingredientOf(Items.STONECUTTER)
        ), new String[] {
                "ISI",
                "SBS",
                "ISI"
        }, itemStackOf(EPBlocks.PULVERIZER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'P', ingredientOf(EPBlocks.PULVERIZER_ITEM)
        ), new String[] {
                "aPa",
                "FAF",
                "CPC"
        }, itemStackOf(EPBlocks.ADVANCED_PULVERIZER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(EPItems.SAW_BLADE),
                's', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "sSs",
                "CBC",
                "sIs"
        }, itemStackOf(EPBlocks.SAWMILL_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'P', ingredientOf(Items.PISTON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "IPI",
                "PBP",
                "IPI"
        }, itemStackOf(EPBlocks.COMPRESSOR_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'P', ingredientOf(Items.PISTON),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'S', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "SPS",
                "IBI",
                "SIS"
        }, itemStackOf(EPBlocks.METAL_PRESS_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'I', ingredientOf(CommonItemTags.GEARS_IRON),
                'i', ingredientOf(CommonItemTags.RODS_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'P', ingredientOf(EPBlocks.PRESS_MOLD_MAKER_ITEM)
        ), new String[] {
                "IPI",
                "iBi",
                "IPI"
        }, itemStackOf(EPBlocks.AUTO_PRESS_MOLD_MAKER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                's', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'S', ingredientOf(Items.STONECUTTER)
        ), new String[] {
                "CSC",
                "sBs",
                "ISI"
        }, itemStackOf(EPBlocks.AUTO_STONECUTTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "SiS",
                "GBG",
                "IFI"
        }, itemStackOf(EPBlocks.PLANT_GROWTH_CHAMBER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'D', ingredientOf(Items.DISPENSER)
        ), new String[] {
                "IDS",
                "DBD",
                "SDC"
        }, itemStackOf(EPBlocks.BLOCK_PLACER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                's', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'i', ingredientOf(CommonItemTags.GEARS_IRON),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'B', ingredientOf(EPItems.BASIC_CIRCUIT),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "iRi",
                "BHB",
                "SsS"
        }, itemStackOf(EPBlocks.ASSEMBLING_MACHINE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'B', ingredientOf(EPItems.BASIC_CIRCUIT),
                'S', ingredientOf(CommonItemTags.INGOTS_STEEL),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                'A', ingredientOf(EPBlocks.ALLOY_FURNACE_ITEM)
        ), new String[] {
                "SAS",
                "BHB",
                "SAS"
        }, itemStackOf(EPBlocks.INDUCTION_SMELTER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "SIS",
                "IBI",
                "CFC"
        }, itemStackOf(EPBlocks.FLUID_FILLER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'I', ingredientOf(CommonItemTags.GEARS_IRON),
                'T', ingredientOf(CommonItemTags.PLATES_TIN),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "STS",
                "IHI",
                "CFC"
        }, itemStackOf(EPBlocks.FLUID_FREEZER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_IRON),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "SiS",
                "IHI",
                "CFC"
        }, itemStackOf(EPBlocks.STONE_LIQUEFIER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'i', ingredientOf(CommonItemTags.GEARS_IRON),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "iSi",
                "FHF",
                "CIC"
        }, itemStackOf(EPBlocks.STONE_SOLIDIFIER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'D', ingredientOf(EPBlocks.FLUID_DRAINER_ITEM),
                'F', ingredientOf(EPBlocks.FLUID_FILLER_ITEM),
                'f', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CiC",
                "DHF",
                "IfI"
        }, itemStackOf(EPBlocks.FLUID_TRANSPOSER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'i', ingredientOf(CommonItemTags.GEARS_IRON),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'B', ingredientOf(Items.IRON_BARS),
                'f', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "iBi",
                "FHF",
                "IfI"
        }, itemStackOf(EPBlocks.FILTRATION_PLANT_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CFC",
                "IBI",
                "SIS"
        }, itemStackOf(EPBlocks.FLUID_DRAINER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'P', ingredientOf(Items.PISTON),
                'p', ingredientOf(EPBlocks.IRON_FLUID_PIPE_ITEM)
        ), new String[] {
                "RPR",
                "FBF",
                "IpI"
        }, itemStackOf(EPBlocks.FLUID_PUMP_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'F', ingredientOf(EPBlocks.FLUID_PUMP_ITEM),
                'f', ingredientOf(EPBlocks.FLUID_TANK_LARGE_ITEM)
        ), new String[] {
                "GFG",
                "fAf",
                "aFa"
        }, itemStackOf(EPBlocks.ADVANCED_FLUID_PUMP_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(ConventionalItemTags.STORAGE_BLOCKS_IRON), Map.of(
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'B', ingredientOf(Items.IRON_BARS),
                'G', ingredientOf(ConventionalItemTags.GLASS_BLOCKS_COLORLESS)
        ), new String[] {
                "IBI",
                "iGi",
                "IiI"
        }, itemStackOf(EPBlocks.DRAIN_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(ConventionalItemTags.LAPIS_GEMS), Map.of(
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'I', ingredientOf(Items.IRON_BARS),
                'L', ingredientOf(ConventionalItemTags.LAPIS_GEMS)
        ), new String[] {
                "iIi",
                "iLi"
        }, itemStackOf(EPBlocks.XP_DRAIN_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                's', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON)
        ), new String[] {
                "sCs",
                "IBI",
                "CSC"
        }, itemStackOf(EPBlocks.CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'C', ingredientOf(EPBlocks.CHARGER_ITEM)
        ), new String[] {
                "SGS",
                "aAa",
                "GCG"
        }, itemStackOf(EPBlocks.ADVANCED_CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'E', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'A', ingredientOf(EPBlocks.ADVANCED_CHARGER_ITEM)
        ), new String[] {
                "SeS",
                "CEC",
                "eAe"
        }, itemStackOf(EPBlocks.ELITE_CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                's', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON)
        ), new String[] {
                "CSC",
                "IBI",
                "sCs"
        }, itemStackOf(EPBlocks.UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'U', ingredientOf(EPBlocks.UNCHARGER_ITEM)
        ), new String[] {
                "GUG",
                "aAa",
                "SGS"
        }, itemStackOf(EPBlocks.ADVANCED_UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'E', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'A', ingredientOf(EPBlocks.ADVANCED_UNCHARGER_ITEM)
        ), new String[] {
                "eAe",
                "CEC",
                "SeS"
        }, itemStackOf(EPBlocks.ELITE_UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.CHARGER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'c', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'S', ingredientOf(CommonItemTags.SILICON),
                'H', ingredientOf(EPBlocks.CHARGER_ITEM)
        ), new String[] {
                "cCc",
                "SHS",
                "iIi"
        }, itemStackOf(EPBlocks.MINECART_CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_CHARGER_ITEM), Map.of(
                'G', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_GOLD),
                'g', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'c', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'H', ingredientOf(EPBlocks.ADVANCED_CHARGER_ITEM)
        ), new String[] {
                "gGg",
                "SHS",
                "cCc"
        }, itemStackOf(EPBlocks.ADVANCED_MINECART_CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_CHARGER_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.SILICON),
                'H', ingredientOf(EPBlocks.ELITE_CHARGER_ITEM)
        ), new String[] {
                "ECE",
                "SHS",
                "ECE"
        }, itemStackOf(EPBlocks.ELITE_MINECART_CHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.UNCHARGER_ITEM), Map.of(
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'c', ingredientOf(CommonItemTags.PLATES_COPPER),
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'i', ingredientOf(CommonItemTags.PLATES_IRON),
                'S', ingredientOf(CommonItemTags.SILICON),
                'U', ingredientOf(EPBlocks.UNCHARGER_ITEM)
        ), new String[] {
                "iIi",
                "SUS",
                "cCc"
        }, itemStackOf(EPBlocks.MINECART_UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_UNCHARGER_ITEM), Map.of(
                'G', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_GOLD),
                'g', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'c', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'S', ingredientOf(CommonItemTags.SILICON),
                'U', ingredientOf(EPBlocks.ADVANCED_UNCHARGER_ITEM)
        ), new String[] {
                "cCc",
                "SUS",
                "gGg"
        }, itemStackOf(EPBlocks.ADVANCED_MINECART_UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_UNCHARGER_ITEM), Map.of(
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'S', ingredientOf(CommonItemTags.SILICON),
                'H', ingredientOf(EPBlocks.ELITE_UNCHARGER_ITEM)
        ), new String[] {
                "ECE",
                "SHS",
                "ECE"
        }, itemStackOf(EPBlocks.ELITE_MINECART_UNCHARGER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.BASIC_SOLAR_CELL), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'I', ingredientOf(ConventionalItemTags.IRON_INGOTS),
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                'B', ingredientOf(EPItems.BASIC_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "BRB",
                "ICI"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_1), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_1), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_1),
                'B', ingredientOf(EPItems.BASIC_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SBS",
                "CRC"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_2), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_2), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                's', ingredientOf(CommonItemTags.SILICON),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_2),
                'B', ingredientOf(EPItems.BASIC_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SBS",
                "sRs"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_3), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_3), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                's', ingredientOf(CommonItemTags.SILICON),
                'R', ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_3),
                'A', ingredientOf(EPItems.ADVANCED_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SsS",
                "ARA"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_4), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_4), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'a', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'E', ingredientOf(CommonItemTags.INGOTS_ENERGIZED_GOLD),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_4),
                'A', ingredientOf(EPItems.ADVANCED_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SaS",
                "AEA"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_5), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_5), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'E', ingredientOf(CommonItemTags.INGOTS_ENERGIZED_GOLD),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_5),
                'R', ingredientOf(EPItems.REINFORCED_ADVANCED_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SAS",
                "RER"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_6), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.SOLAR_PANEL_ITEM_6), Map.of(
                'G', ingredientOf(ConventionalItemTags.GLASS_PANES_COLORLESS),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(CommonItemTags.INGOTS_ENERGIZED_ALLOY),
                'S', ingredientOf(EPBlocks.SOLAR_PANEL_ITEM_6),
                'E', ingredientOf(EPItems.ELITE_SOLAR_CELL)
        ), new String[] {
                "GGG",
                "SCS",
                "EeE"
        }, itemStackOf(EPBlocks.SOLAR_PANEL_ITEM_7), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'F', ingredientOf(Items.FURNACE)
        ), new String[] {
                "ISI",
                "CBC",
                "IFI"
        }, itemStackOf(EPBlocks.COAL_ENGINE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(Items.REDSTONE_LAMP), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                'R', ingredientOf(Items.REDSTONE_LAMP)
        ), new String[] {
                "CSC",
                "SRS",
                "CSC"
        }, itemStackOf(EPBlocks.POWERED_LAMP_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.BASIC_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'I', ingredientOf(CommonItemTags.PLATES_IRON),
                'C', ingredientOf(CommonItemTags.PLATES_COPPER),
                'B', ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM),
                'F', ingredientOf(Items.FURNACE)
        ), new String[] {
                "CFC",
                "SBS",
                "IFI"
        }, itemStackOf(EPBlocks.POWERED_FURNACE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'G', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM),
                'P', ingredientOf(EPBlocks.POWERED_FURNACE_ITEM)
        ), new String[] {
                "GPG",
                "SAS",
                "aPa"
        }, itemStackOf(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ELITE_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'C', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'E', ingredientOf(EPBlocks.ELITE_MACHINE_FRAME_ITEM),
                'P', ingredientOf(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM)
        ), new String[] {
                "CPC",
                "SES",
                "CPC"
        }, itemStackOf(EPBlocks.ELITE_POWERED_FURNACE_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "RaR",
                "GAG",
                "ECE"
        }, itemStackOf(EPBlocks.LIGHTNING_GENERATOR_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'G', ingredientOf(CommonItemTags.PLATES_GOLD),
                'R', ingredientOf(ConventionalItemTags.REDSTONE_DUSTS),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "RaR",
                "GAG",
                "ESE"
        }, itemStackOf(EPBlocks.ENERGIZER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'I', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON),
                'R', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_REDSTONE),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "aRa",
                "IAI",
                "ECE"
        }, itemStackOf(EPBlocks.CHARGING_STATION_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.COAL_ENGINE_ITEM), Map.of(
                's', ingredientOf(CommonItemTags.SILICON),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'c', ingredientOf(CommonItemTags.WIRES_COPPER),
                'C', ingredientOf(EPBlocks.COAL_ENGINE_ITEM)
        ), new String[] {
                "cSc",
                "sCs",
                "cSc"
        }, itemStackOf(EPBlocks.HEAT_GENERATOR_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.HARDENED_MACHINE_FRAME_ITEM), Map.of(
                'S', ingredientOf(CommonItemTags.SILICON),
                'F', ingredientOf(EPBlocks.FLUID_TANK_SMALL_ITEM),
                'c', ingredientOf(CommonItemTags.PLATES_COPPER),
                'C', ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER),
                'H', ingredientOf(EPBlocks.HARDENED_MACHINE_FRAME_ITEM),
                'E', ingredientOf(EPBlocks.COAL_ENGINE_ITEM)
        ), new String[] {
                "cHc",
                "SES",
                "CFC"
        }, itemStackOf(EPBlocks.THERMAL_GENERATOR_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'a', ingredientOf(Items.AMETHYST_BLOCK),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER),
                'P', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'A', ingredientOf(EPBlocks.ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "aPa",
                "EAE",
                "aPa"
        }, itemStackOf(EPBlocks.CRYSTAL_GROWTH_CHAMBER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'P', ingredientOf(EPItems.PROCESSING_UNIT),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'a', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'R', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CAC",
                "PRP",
                "aEa"
        }, itemStackOf(EPBlocks.WEATHER_CONTROLLER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'P', ingredientOf(EPItems.PROCESSING_UNIT),
                'c', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'C', ingredientOf(Items.CLOCK),
                'A', ingredientOf(CommonItemTags.PLATES_ADVANCED_ALLOY),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'R', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "cCc",
                "PRP",
                "AEA"
        }, itemStackOf(EPBlocks.TIME_CONTROLLER_ITEM), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM), Map.of(
                'T', ingredientOf(EPItems.TELEPORTER_PROCESSING_UNIT),
                'C', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'A', ingredientOf(CommonItemTags.STORAGE_BLOCKS_ADVANCED_ALLOY),
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD),
                'S', ingredientOf(CommonItemTags.STORAGE_BLOCKS_SILICON),
                'R', ingredientOf(EPBlocks.REINFORCED_ADVANCED_MACHINE_FRAME_ITEM)
        ), new String[] {
                "CEC",
                "TRT",
                "SAS"
        }, itemStackOf(EPBlocks.TELEPORTER_ITEM), CraftingBookCategory.MISC);
    }
    private void buildMiscCraftingRecipes() {
        addShapelessCraftingRecipe(InventoryChangeTrigger.TriggerInstance.hasItems(
                Items.BOOK,
                EPBlocks.BASIC_MACHINE_FRAME_ITEM
        ), List.of(
                ingredientOf(Items.BOOK),
                ingredientOf(EPBlocks.BASIC_MACHINE_FRAME_ITEM)
        ), itemStackOf(EPItems.ENERGIZED_POWER_BOOK), CraftingBookCategory.MISC);

        addShapelessCraftingRecipe(has(CommonItemTags.DUSTS_WOOD), List.of(
                ingredientOf(CommonItemTags.DUSTS_WOOD),
                ingredientOf(CommonItemTags.DUSTS_WOOD),
                ingredientOf(CommonItemTags.DUSTS_WOOD),
                ingredientOf(Items.WATER_BUCKET)
        ), itemStackOf(Items.PAPER, 2), CraftingBookCategory.MISC, "", "_from_sawdust");

        addShapedCraftingRecipe(has(CommonItemTags.DUSTS_CHARCOAL), Map.of(
                'P', ingredientOf(Items.PAPER),
                'C', ingredientOf(CommonItemTags.DUSTS_CHARCOAL),
                'I', ingredientOf(CommonItemTags.PLATES_IRON)
        ), new String[] {
                "PCP",
                "CIC",
                "PCP"
        }, itemStackOf(EPItems.CHARCOAL_FILTER), CraftingBookCategory.MISC);

        addShapedCraftingRecipe(has(EPItems.ENERGIZED_CRYSTAL_MATRIX), Map.of(
                'A', ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                'E', ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX),
                'e', ingredientOf(ConventionalItemTags.ENDER_PEARLS)
        ), new String[] {
                "AEA",
                "EeE",
                "AEA"
        }, itemStackOf(EPItems.TELEPORTER_MATRIX), CraftingBookCategory.MISC);
    }
    private void buildCustomCraftingRecipes() {
        addCustomCraftingRecipe(TeleporterMatrixSettingsCopyRecipe::new, "teleporter_matrix_settings_copy");
        addCustomCraftingRecipe(() -> new FarmlandCraftingRecipe(ingredientOf(Items.DIRT), itemStackOf(Items.FARMLAND)), "farmland");
    }

    private void buildCookingRecipes() {
        addBlastingAndSmeltingRecipes(CommonItemTags.RAW_MATERIALS_TIN, itemStackOf(EPItems.TIN_INGOT), CookingBookCategory.MISC,
                200, .7f, "tin_ingot", "raw_tin");
        addBlastingAndSmeltingRecipes(CommonItemTags.ORES_TIN, itemStackOf(EPItems.TIN_INGOT), CookingBookCategory.MISC,
                200, .7f, "tin_ingot", "tin_ores");

        addBlastingAndSmeltingRecipes(CommonItemTags.DUSTS_TIN, itemStackOf(EPItems.TIN_INGOT), CookingBookCategory.MISC,
                200, .7f, "tin_ingot", "tin_dust");
        addBlastingAndSmeltingRecipes(CommonItemTags.DUSTS_COPPER, itemStackOf(Items.COPPER_INGOT), CookingBookCategory.MISC,
                200, .7f, "copper_ingot", "copper_dust");
        addBlastingAndSmeltingRecipes(CommonItemTags.DUSTS_IRON, itemStackOf(Items.IRON_INGOT), CookingBookCategory.MISC,
                200, .7f, "iron_ingot", "iron_dust");
        addBlastingAndSmeltingRecipes(CommonItemTags.DUSTS_GOLD, itemStackOf(Items.GOLD_INGOT), CookingBookCategory.MISC,
                200, .7f, "gold_ingot", "gold_dust");

        addBlastingAndSmeltingRecipes(EPItems.COPPER_HAMMER, itemStackOf(Items.COPPER_NUGGET), CookingBookCategory.MISC,
                200, .1f, "copper_nugget", "copper_hammer");
        addBlastingAndSmeltingRecipes(EPItems.IRON_HAMMER, itemStackOf(Items.IRON_NUGGET), CookingBookCategory.MISC,
                200, .1f, "iron_nugget", "iron_hammer");
        addBlastingAndSmeltingRecipes(EPItems.GOLDEN_HAMMER, itemStackOf(Items.GOLD_NUGGET), CookingBookCategory.MISC,
                200, .1f, "gold_nugget", "golden_hammer");

        addBlastingAndSmeltingRecipes(ConventionalItemTags.QUARTZ_GEMS, itemStackOf(EPItems.SILICON), CookingBookCategory.MISC,
                500, 4.1f, "silicon", "nether_quartz");

        addSmeltingRecipe(EPBlocks.SAWDUST_BLOCK_ITEM, itemStackOf(Items.CHARCOAL), CookingBookCategory.MISC,
                200, .15f, null, "sawdust_block");

        addSmeltingRecipe(EPItems.RAW_GEAR_PRESS_MOLD, itemStackOf(EPItems.BASIC_GEAR_PRESS_MOLD), CookingBookCategory.MISC,
                200, .3f, null);
        addSmeltingRecipe(EPItems.RAW_ROD_PRESS_MOLD, itemStackOf(EPItems.BASIC_ROD_PRESS_MOLD), CookingBookCategory.MISC,
                200, .3f, null);
        addSmeltingRecipe(EPItems.RAW_WIRE_PRESS_MOLD, itemStackOf(EPItems.BASIC_WIRE_PRESS_MOLD), CookingBookCategory.MISC,
                200, .3f, null);
    }

    private void buildSmithingRecipes() {
        addNetheriteSmithingUpgradeRecipe(ingredientOf(EPItems.DIAMOND_HAMMER),
                itemStackOf(EPItems.NETHERITE_HAMMER));
    }

    private void buildPressMoldMakerRecipes() {
        addPressMoldMakerRecipe(4, itemStackOf(EPItems.RAW_GEAR_PRESS_MOLD));
        addPressMoldMakerRecipe(9, itemStackOf(EPItems.RAW_ROD_PRESS_MOLD));
        addPressMoldMakerRecipe(6, itemStackOf(EPItems.RAW_WIRE_PRESS_MOLD));
    }

    private void buildAlloyFurnaceRecipes() {
        addAlloyFurnaceRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(ConventionalItemTags.IRON_INGOTS)),
                new IngredientWithCount(ingredientOf(ItemTags.COALS), 3)
        }, itemStackOf(EPItems.STEEL_INGOT), 350);

        addAlloyFurnaceRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_TIN)),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON)),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.REDSTONE_DUSTS), 2)
        }, itemStackOf(EPItems.REDSTONE_ALLOY_INGOT), 1000);

        addAlloyFurnaceRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_STEEL), 3),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.COPPER_INGOTS), 3),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_TIN), 3)
        }, itemStackOf(EPItems.ADVANCED_ALLOY_INGOT), 2500);

        addAlloyFurnaceRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI), 2),
                new IngredientWithCount(ingredientOf(EPItems.CRYSTAL_MATRIX), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY), 2)
        }, itemStackOf(EPItems.CRYSTALLIZED_ALLOY_INGOT), 5000);
    }

    private void buildCompressorRecipes() {
        addCompressorRecipe(new IngredientWithCount(ingredientOf(EPItems.STONE_PEBBLE), 16), itemStackOf(Items.COBBLESTONE),
                "stone_pebbles");

        addPlateCompressorRecipes(ingredientOf(CommonItemTags.INGOTS_TIN),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_TIN), itemStackOf(EPItems.TIN_PLATE),
                "tin");
        addPlateCompressorRecipes(ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_COPPER), itemStackOf(EPItems.COPPER_PLATE),
                "copper");
        addPlateCompressorRecipes(ingredientOf(ConventionalItemTags.IRON_INGOTS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_IRON), itemStackOf(EPItems.IRON_PLATE),
                "iron");
        addPlateCompressorRecipes(ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_GOLD), itemStackOf(EPItems.GOLD_PLATE),
                "gold");
        addPlateCompressorRecipes(ingredientOf(CommonItemTags.INGOTS_STEEL),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_STEEL), itemStackOf(EPItems.STEEL_PLATE),
                "steel");
        addPlateCompressorRecipes(ingredientOf(CommonItemTags.INGOTS_ADVANCED_ALLOY),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_ADVANCED_ALLOY), itemStackOf(EPItems.ADVANCED_ALLOY_PLATE),
                "advanced_alloy");

        addPlateCompressorIngotRecipe(ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY),
                itemStackOf(EPItems.CRYSTALLIZED_ALLOY_PLATE), "crystallized_alloy");
        addPlateCompressorIngotRecipe(ingredientOf(CommonItemTags.INGOTS_ENERGIZED_COPPER),
                itemStackOf(EPItems.ENERGIZED_COPPER_PLATE), "energized_copper");
        addPlateCompressorIngotRecipe(ingredientOf(CommonItemTags.INGOTS_ENERGIZED_GOLD),
                itemStackOf(EPItems.ENERGIZED_GOLD_PLATE), "energized_gold");
        addPlateCompressorIngotRecipe(ingredientOf(CommonItemTags.INGOTS_ENERGIZED_ALLOY),
                itemStackOf(EPItems.ENERGIZED_ALLOY_PLATE), "energized_alloy");
    }

    private void buildCrusherRecipes() {
        addCrusherRecipe(ingredientOf(Items.STONE), itemStackOf(Items.COBBLESTONE),
                "stone");
        addCrusherRecipe(ingredientOf(Items.STONE_BRICKS, Items.CHISELED_STONE_BRICKS, Items.CRACKED_STONE_BRICKS,
                        Items.SMOOTH_STONE), itemStackOf(Items.COBBLESTONE),
                "stone_variants");

        addCrusherRecipe(ingredientOf(Items.MOSSY_STONE_BRICKS), itemStackOf(Items.MOSSY_COBBLESTONE),
                "mossy_stone_bricks");

        addCrusherRecipe(ingredientOf(Items.TUFF_BRICKS, Items.CHISELED_TUFF_BRICKS, Items.CHISELED_TUFF,
                        Items.POLISHED_TUFF), itemStackOf(Items.TUFF),
                "tuff_variants");

        addCrusherRecipe(ingredientOf(Items.DEEPSLATE), itemStackOf(Items.COBBLED_DEEPSLATE),
                "deepslate");
        addCrusherRecipe(ingredientOf(Items.DEEPSLATE_BRICKS, Items.CHISELED_DEEPSLATE, Items.CRACKED_DEEPSLATE_BRICKS,
                        Items.DEEPSLATE_TILES, Items.CRACKED_DEEPSLATE_TILES, Items.POLISHED_DEEPSLATE), itemStackOf(Items.COBBLED_DEEPSLATE),
                "deepslate_variants");

        addCrusherRecipe(ingredientOf(Items.POLISHED_GRANITE), itemStackOf(Items.GRANITE),
                "polished_granite");
        addCrusherRecipe(ingredientOf(Items.POLISHED_DIORITE), itemStackOf(Items.DIORITE),
                "polished_diorite");
        addCrusherRecipe(ingredientOf(Items.POLISHED_ANDESITE), itemStackOf(Items.ANDESITE),
                "polished_andesite");

        addCrusherRecipe(ingredientOf(CommonItemTags.COBBLESTONES_NORMAL), itemStackOf(Items.GRAVEL),
                "cobblestone");

        addCrusherRecipe(ingredientOf(CommonItemTags.GRAVELS), itemStackOf(Items.SAND),
                "gravel");

        addCrusherRecipe(ingredientOf(Items.SANDSTONE), itemStackOf(Items.SAND),
                "sandstone");
        addCrusherRecipe(ingredientOf(Items.SMOOTH_SANDSTONE, Items.CUT_SANDSTONE,
                        Items.CHISELED_SANDSTONE), itemStackOf(Items.SAND),
                "sandstone_variants");

        addCrusherRecipe(ingredientOf(Items.RED_SANDSTONE), itemStackOf(Items.RED_SAND),
                "red_sandstone");
        addCrusherRecipe(ingredientOf(Items.SMOOTH_RED_SANDSTONE, Items.CUT_RED_SANDSTONE,
                        Items.CHISELED_RED_SANDSTONE), itemStackOf(Items.RED_SAND),
                "red_sandstone_variants");

        addCrusherRecipe(ingredientOf(Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS,
                        Items.CHISELED_POLISHED_BLACKSTONE, Items.CRACKED_POLISHED_BLACKSTONE_BRICKS,
                        Items.GILDED_BLACKSTONE), itemStackOf(Items.BLACKSTONE),
                "blackstone_variants");

        addCrusherRecipe(ingredientOf(Items.SMOOTH_BASALT, Items.POLISHED_BASALT), itemStackOf(Items.BASALT),
                "basalt_variants");

        addCrusherRecipe(ingredientOf(Items.POLISHED_CINNABAR, Items.CINNABAR_BRICKS,
                        Items.CHISELED_CINNABAR), itemStackOf(Items.CINNABAR),
                "cinnabar_variants");

        addCrusherRecipe(ingredientOf(Items.POLISHED_SULFUR, Items.SULFUR_BRICKS,
                        Items.CHISELED_SULFUR), itemStackOf(Items.SULFUR),
                "sulfur_variants");

        addCrusherRecipe(ingredientOf(Items.POLISHED_CALCITE, Items.POLISHED_CALCITE_BRICKS,
                        Items.CALCITE_PILLAR), itemStackOf(Items.CALCITE),
                "calcite_variants");

        addCrusherRecipe(ingredientOf(Items.PACKED_ICE_BRICKS, Items.CHISELED_PACKED_ICE), itemStackOf(Items.PACKED_ICE),
                "packed_ice_variants");

        addCrusherRecipe(ingredientOf(Items.SNOW_BRICKS), itemStackOf(Items.SNOW_BLOCK),
                "snow_variants");
    }

    private void buildPulverizerRecipes() {
        addBasicMetalPulverizerRecipes(
                ingredientOf(CommonItemTags.ORES_TIN), ingredientOf(CommonItemTags.RAW_MATERIALS_TIN),
                ingredientOf(CommonItemTags.STORAGE_BLOCKS_RAW_TIN), ingredientOf(CommonItemTags.INGOTS_TIN),
                itemStackOf(EPItems.TIN_DUST), "tin");
        addBasicMetalPulverizerRecipes(
                ingredientOf(CommonItemTags.ORES_IRON), ingredientOf(ConventionalItemTags.IRON_RAW_MATERIALS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_RAW_IRON), ingredientOf(ConventionalItemTags.IRON_INGOTS),
                itemStackOf(EPItems.IRON_DUST), "iron");
        addBasicMetalPulverizerRecipes(
                ingredientOf(CommonItemTags.ORES_GOLD), ingredientOf(ConventionalItemTags.GOLD_RAW_MATERIALS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_RAW_GOLD), ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                itemStackOf(EPItems.GOLD_DUST), "gold");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_COPPER),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(EPItems.COPPER_DUST), new double[] {
                        1., 1., 1., 1., .5, .5
                }, new double[] {
                        1., 1., 1., 1., .75, .5, .25
                }),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(EPItems.GOLD_DUST),
                        .1, .2), "copper_ores");
        addRawMetalAndIngotPulverizerRecipes(
                ingredientOf(ConventionalItemTags.COPPER_RAW_MATERIALS),
                ingredientOf(ConventionalItemTags.STORAGE_BLOCKS_RAW_COPPER), ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                itemStackOf(EPItems.COPPER_DUST), "copper");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_COAL),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.COAL), new double[] {
                        1., 1., .25
                }, new double[] {
                        1., 1., .5, .25
                }), "coal_ores");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_REDSTONE),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.REDSTONE), new double[] {
                        1., 1., 1., 1., 1., .67, .33, .33, .17
                }, new double[] {
                        1., 1., 1., 1., 1., .67, .67, .33, .33, .17
                }), "redstone_ores");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_LAPIS),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.LAPIS_LAZULI), new double[] {
                        1., 1., 1., 1., 1., 1., 1., 1., .5, .5, .25, .125
                }, new double[] {
                        1., 1., 1., 1., 1., 1., 1., 1., .75, .5, .5, .25, .125
                }), "lapis_ores");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_EMERALD),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.EMERALD), new double[] {
                        1., .67, .17
                }, new double[] {
                        1., .67, .33, .17
                }), "emerald_ores");

        addPulverizerRecipe(ingredientOf(CommonItemTags.ORES_DIAMOND),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.DIAMOND), new double[] {
                        1., .67, .17
                }, new double[] {
                        1., .67, .33, .17
                }), "diamond_ores");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.QUARTZ_ORES),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.QUARTZ), new double[] {
                        1., .67, .17
                }, new double[] {
                        1., .67, .33, .17
                }), "nether_quartz_ores");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.NETHERITE_SCRAP_ORES),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.NETHERITE_SCRAP), new double[] {
                        1., .125, .125
                }, new double[] {
                        1., .25, .25, .125
                }), "ancient_debris");

        addPulverizerRecipe(ingredientOf(Items.CHARCOAL),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(EPItems.CHARCOAL_DUST),
                        1., 1.), "charcoal");

        addPulverizerRecipe(ingredientOf(Items.CLAY),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.CLAY_BALL), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }), "clay");

        addPulverizerRecipe(ingredientOf(Items.GLOWSTONE),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.GLOWSTONE_DUST), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }), "glowstone");

        addPulverizerRecipe(ingredientOf(Items.MAGMA_BLOCK),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.MAGMA_CREAM), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }), "magma_block");

        addPulverizerRecipe(ingredientOf(Items.QUARTZ_BLOCK),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.QUARTZ), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }), "quartz_block");

        addPulverizerRecipe(ingredientOf(ItemTags.WOOL),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.STRING), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }), "wool");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.GRAVELS),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.FLINT),
                        1., 1.), "gravels");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.BONES),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.BONE_MEAL), new double[] {
                        1., 1., 1., .25, .25
                }, new double[] {
                        1., 1., 1., .5, .25, .125
                }), "bones");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.BLAZE_RODS),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.BLAZE_POWDER), new double[] {
                        1., 1., .5
                }, new double[] {
                        1., 1., .75, .25
                }), "blaze_rods");

        addPulverizerRecipe(ingredientOf(ConventionalItemTags.BREEZE_RODS),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.WIND_CHARGE), new double[] {
                        1., 1., 1., 1., .5, .5
                }, new double[] {
                        1., 1., 1., 1., .75, .5, .25
                }), "breeze_rods");

        addPulverizerRecipe(ingredientOf(Items.SULFUR),
                new PulverizerRecipe.OutputItemStackWithPercentages(itemStackOf(Items.SULFUR_SPIKE), new double[] {
                        1., 1., 1., 1.
                }, new double[] {
                        1., 1., 1., 1.
                }),
                "sulfur");
    }

    private void buildSawmillRecipes() {
        addBasicWoodSawmillRecipe(itemStackOf(Items.OAK_PLANKS),
                ingredientOf(ItemTags.OAK_LOGS), ingredientOf(Items.OAK_FENCE),
                ingredientOf(Items.OAK_FENCE_GATE), ingredientOf(Items.OAK_DOOR),
                ingredientOf(Items.OAK_TRAPDOOR), ingredientOf(Items.OAK_PRESSURE_PLATE),
                ingredientOf(Items.OAK_SIGN), ingredientOf(Items.OAK_SHELF),
                ingredientOf(Items.OAK_BOAT), ingredientOf(Items.OAK_CHEST_BOAT),
                false, "oak");

        addBasicWoodSawmillRecipe(itemStackOf(Items.SPRUCE_PLANKS),
                ingredientOf(ItemTags.SPRUCE_LOGS), ingredientOf(Items.SPRUCE_FENCE),
                ingredientOf(Items.SPRUCE_FENCE_GATE), ingredientOf(Items.SPRUCE_DOOR),
                ingredientOf(Items.SPRUCE_TRAPDOOR), ingredientOf(Items.SPRUCE_PRESSURE_PLATE),
                ingredientOf(Items.SPRUCE_SIGN), ingredientOf(Items.SPRUCE_SHELF),
                ingredientOf(Items.SPRUCE_BOAT), ingredientOf(Items.SPRUCE_CHEST_BOAT),
                false, "spruce");

        addBasicWoodSawmillRecipe(itemStackOf(Items.BIRCH_PLANKS),
                ingredientOf(ItemTags.BIRCH_LOGS), ingredientOf(Items.BIRCH_FENCE),
                ingredientOf(Items.BIRCH_FENCE_GATE), ingredientOf(Items.BIRCH_DOOR),
                ingredientOf(Items.BIRCH_TRAPDOOR), ingredientOf(Items.BIRCH_PRESSURE_PLATE),
                ingredientOf(Items.BIRCH_SIGN), ingredientOf(Items.BIRCH_SHELF),
                ingredientOf(Items.BIRCH_BOAT), ingredientOf(Items.BIRCH_CHEST_BOAT),
                false, "birch");

        addBasicWoodSawmillRecipe(itemStackOf(Items.JUNGLE_PLANKS),
                ingredientOf(ItemTags.JUNGLE_LOGS), ingredientOf(Items.JUNGLE_FENCE),
                ingredientOf(Items.JUNGLE_FENCE_GATE), ingredientOf(Items.JUNGLE_DOOR),
                ingredientOf(Items.JUNGLE_TRAPDOOR), ingredientOf(Items.JUNGLE_PRESSURE_PLATE),
                ingredientOf(Items.JUNGLE_SIGN), ingredientOf(Items.JUNGLE_SHELF),
                ingredientOf(Items.JUNGLE_BOAT), ingredientOf(Items.JUNGLE_CHEST_BOAT),
                false, "jungle");

        addBasicWoodSawmillRecipe(itemStackOf(Items.ACACIA_PLANKS),
                ingredientOf(ItemTags.ACACIA_LOGS), ingredientOf(Items.ACACIA_FENCE),
                ingredientOf(Items.ACACIA_FENCE_GATE), ingredientOf(Items.ACACIA_DOOR),
                ingredientOf(Items.ACACIA_TRAPDOOR), ingredientOf(Items.ACACIA_PRESSURE_PLATE),
                ingredientOf(Items.ACACIA_SIGN), ingredientOf(Items.ACACIA_SHELF),
                ingredientOf(Items.ACACIA_BOAT), ingredientOf(Items.ACACIA_CHEST_BOAT),
                false, "acacia");

        addBasicWoodSawmillRecipe(itemStackOf(Items.DARK_OAK_PLANKS),
                ingredientOf(ItemTags.DARK_OAK_LOGS), ingredientOf(Items.DARK_OAK_FENCE),
                ingredientOf(Items.DARK_OAK_FENCE_GATE), ingredientOf(Items.DARK_OAK_DOOR),
                ingredientOf(Items.DARK_OAK_TRAPDOOR), ingredientOf(Items.DARK_OAK_PRESSURE_PLATE),
                ingredientOf(Items.DARK_OAK_SIGN), ingredientOf(Items.DARK_OAK_SHELF),
                ingredientOf(Items.DARK_OAK_BOAT), ingredientOf(Items.DARK_OAK_CHEST_BOAT),
                false, "dark_oak");

        addBasicWoodSawmillRecipe(itemStackOf(Items.MANGROVE_PLANKS),
                ingredientOf(ItemTags.MANGROVE_LOGS), ingredientOf(Items.MANGROVE_FENCE),
                ingredientOf(Items.MANGROVE_FENCE_GATE), ingredientOf(Items.MANGROVE_DOOR),
                ingredientOf(Items.MANGROVE_TRAPDOOR), ingredientOf(Items.MANGROVE_PRESSURE_PLATE),
                ingredientOf(Items.MANGROVE_SIGN), ingredientOf(Items.MANGROVE_SHELF),
                ingredientOf(Items.MANGROVE_BOAT), ingredientOf(Items.MANGROVE_CHEST_BOAT),
                false, "mangrove");

        addBasicWoodSawmillRecipe(itemStackOf(Items.CHERRY_PLANKS),
                ingredientOf(ItemTags.CHERRY_LOGS), ingredientOf(Items.CHERRY_FENCE),
                ingredientOf(Items.CHERRY_FENCE_GATE), ingredientOf(Items.CHERRY_DOOR),
                ingredientOf(Items.CHERRY_TRAPDOOR), ingredientOf(Items.CHERRY_PRESSURE_PLATE),
                ingredientOf(Items.CHERRY_SIGN), ingredientOf(Items.CHERRY_SHELF),
                ingredientOf(Items.CHERRY_BOAT), ingredientOf(Items.CHERRY_CHEST_BOAT),
                false, "cherry");

        addBasicWoodSawmillRecipe(itemStackOf(Items.PALE_OAK_PLANKS),
                ingredientOf(ItemTags.PALE_OAK_LOGS), ingredientOf(Items.PALE_OAK_FENCE),
                ingredientOf(Items.PALE_OAK_FENCE_GATE), ingredientOf(Items.PALE_OAK_DOOR),
                ingredientOf(Items.PALE_OAK_TRAPDOOR), ingredientOf(Items.PALE_OAK_PRESSURE_PLATE),
                ingredientOf(Items.PALE_OAK_SIGN), ingredientOf(Items.PALE_OAK_SHELF),
                ingredientOf(Items.PALE_OAK_BOAT), ingredientOf(Items.PALE_OAK_CHEST_BOAT),
                false, "pale_oak");

        addBasicWoodSawmillRecipe(itemStackOf(Items.POPLAR_PLANKS),
                ingredientOf(ItemTags.POPLAR_LOGS), ingredientOf(Items.POPLAR_FENCE),
                ingredientOf(Items.POPLAR_FENCE_GATE), ingredientOf(Items.POPLAR_DOOR),
                ingredientOf(Items.POPLAR_TRAPDOOR), ingredientOf(Items.POPLAR_PRESSURE_PLATE),
                ingredientOf(Items.POPLAR_SIGN), ingredientOf(Items.POPLAR_SHELF),
                ingredientOf(Items.POPLAR_BOAT), ingredientOf(Items.POPLAR_CHEST_BOAT),
                false, "poplar");

        addSawmillRecipe(ingredientOf(ItemTags.BAMBOO_BLOCKS), itemStackOf(Items.BAMBOO_PLANKS, 3),
                1, "bamboo_planks", "bamboo_blocks");
        addBasicWoodWithoutLogsSawmillRecipe(itemStackOf(Items.BAMBOO_PLANKS),
                ingredientOf(Items.BAMBOO_FENCE), ingredientOf(Items.BAMBOO_FENCE_GATE), ingredientOf(Items.BAMBOO_DOOR),
                ingredientOf(Items.BAMBOO_TRAPDOOR), ingredientOf(Items.BAMBOO_PRESSURE_PLATE),
                ingredientOf(Items.BAMBOO_SIGN), ingredientOf(Items.BAMBOO_SHELF),
                ingredientOf(Items.BAMBOO_RAFT), ingredientOf(Items.BAMBOO_CHEST_RAFT),
                true, "bamboo");

        addSawmillRecipe(ingredientOf(ItemTags.CRIMSON_STEMS), itemStackOf(Items.CRIMSON_PLANKS, 6),
                1, "crimson_planks", "crimson_stems");
        addBasicWoodWithoutLogsAndBoatsSawmillRecipe(itemStackOf(Items.CRIMSON_PLANKS),
                ingredientOf(Items.CRIMSON_FENCE), ingredientOf(Items.CRIMSON_FENCE_GATE), ingredientOf(Items.CRIMSON_DOOR),
                ingredientOf(Items.CRIMSON_TRAPDOOR), ingredientOf(Items.CRIMSON_PRESSURE_PLATE),
                ingredientOf(Items.CRIMSON_SIGN), ingredientOf(Items.CRIMSON_SHELF), "crimson");

        addSawmillRecipe(ingredientOf(ItemTags.WARPED_STEMS), itemStackOf(Items.WARPED_PLANKS, 6),
                1, "warped_planks", "warped_stems");
        addBasicWoodWithoutLogsAndBoatsSawmillRecipe(itemStackOf(Items.WARPED_PLANKS),
                ingredientOf(Items.WARPED_FENCE), ingredientOf(Items.WARPED_FENCE_GATE), ingredientOf(Items.WARPED_DOOR),
                ingredientOf(Items.WARPED_TRAPDOOR), ingredientOf(Items.WARPED_PRESSURE_PLATE),
                ingredientOf(Items.WARPED_SIGN), ingredientOf(Items.WARPED_SHELF), "warped");

        addSawmillRecipe(ingredientOf(Items.CRAFTING_TABLE), itemStackOf(Items.OAK_PLANKS, 3),
                2, "oak_planks", "crafting_table");
        addSawmillRecipe(ingredientOf(Items.CARTOGRAPHY_TABLE), itemStackOf(Items.OAK_PLANKS, 4),
                itemStackOf(Items.PAPER, 2), "oak_planks", "cartography_table");
        addSawmillRecipe(ingredientOf(Items.FLETCHING_TABLE), itemStackOf(Items.OAK_PLANKS, 4),
                itemStackOf(Items.FLINT, 2), "oak_planks", "fletching_table");
        addSawmillRecipe(ingredientOf(Items.SMITHING_TABLE), itemStackOf(Items.OAK_PLANKS, 4),
                itemStackOf(Items.IRON_INGOT, 2), "oak_planks", "smithing_table");
        addSawmillRecipe(ingredientOf(Items.LOOM), itemStackOf(Items.OAK_PLANKS, 2),
                itemStackOf(Items.STRING, 2), "oak_planks", "loom");
        addSawmillRecipe(ingredientOf(Items.COMPOSTER), itemStackOf(Items.OAK_PLANKS, 3),
                2, "oak_planks", "composter");
        addSawmillRecipe(ingredientOf(Items.NOTE_BLOCK), itemStackOf(Items.OAK_PLANKS, 8),
                itemStackOf(Items.REDSTONE), "oak_planks", "note_block");
        addSawmillRecipe(ingredientOf(Items.JUKEBOX), itemStackOf(Items.OAK_PLANKS, 8),
                itemStackOf(Items.DIAMOND), "oak_planks", "jukebox");

        addSawmillRecipe(ingredientOf(Items.BOOKSHELF), itemStackOf(Items.OAK_PLANKS, 6),
                itemStackOf(Items.BOOK, 3), "oak_planks", "bookshelf");
        addSawmillRecipe(ingredientOf(Items.CHISELED_BOOKSHELF), itemStackOf(Items.OAK_PLANKS, 6),
                5, "oak_planks", "chiseled_bookshelf");
        addSawmillRecipe(ingredientOf(Items.LECTERN), itemStackOf(Items.OAK_PLANKS, 8),
                itemStackOf(Items.BOOK, 3), "oak_planks", "lectern");

        addSawmillRecipe(ingredientOf(Items.CHEST), itemStackOf(Items.OAK_PLANKS, 7),
                3, "oak_planks", "chest");
        addSawmillRecipe(ingredientOf(Items.BARREL), itemStackOf(Items.OAK_PLANKS, 6),
                5, "oak_planks", "barrel");

        addSawmillRecipe(ingredientOf(Items.WOODEN_SWORD), itemStackOf(Items.OAK_PLANKS, 2),
                1, "oak_planks", "wooden_sword");
        addSawmillRecipe(ingredientOf(Items.WOODEN_SPEAR), itemStackOf(Items.OAK_PLANKS),
                2, "oak_planks", "wooden_spear");
        addSawmillRecipe(ingredientOf(Items.WOODEN_SHOVEL), itemStackOf(Items.OAK_PLANKS),
                2, "oak_planks", "wooden_shovel");
        addSawmillRecipe(ingredientOf(Items.WOODEN_PICKAXE), itemStackOf(Items.OAK_PLANKS, 3),
                2, "oak_planks", "wooden_pickaxe");
        addSawmillRecipe(ingredientOf(Items.WOODEN_AXE), itemStackOf(Items.OAK_PLANKS, 3),
                2, "oak_planks", "wooden_axe");
        addSawmillRecipe(ingredientOf(Items.WOODEN_HOE), itemStackOf(Items.OAK_PLANKS, 2),
                2, "oak_planks", "wooden_hoe");
        addSawmillRecipe(ingredientOf(EPItems.WOODEN_HAMMER), itemStackOf(Items.OAK_PLANKS, 2),
                2, "oak_planks", "wooden_hammer");

        addSawmillRecipe(ingredientOf(Items.SHIELD), itemStackOf(Items.OAK_PLANKS, 6),
                itemStackOf(Items.IRON_INGOT), "oak_planks", "shield");

        addSawmillRecipe(ingredientOf(ItemTags.PLANKS), itemStackOf(Items.STICK, 3),
                1, "sticks", "planks");
        addSawmillRecipe(ingredientOf(Items.BAMBOO_MOSAIC), itemStackOf(Items.STICK, 3),
                3, "sticks", "bamboo_mosaic");

        addSawmillRecipe(ingredientOf(ItemTags.WOODEN_STAIRS),
                itemStackOf(Items.STICK, 3), 1, "sticks", "stairs");
        addSawmillRecipe(ingredientOf(Items.BAMBOO_MOSAIC_STAIRS),
                itemStackOf(Items.STICK, 3), 1, "sticks", "bamboo_mosaic_stairs");
        addSawmillRecipe(ingredientOf(ItemTags.WOODEN_SLABS),
                itemStackOf(Items.STICK, 1), 1, "sticks", "slabs");
        addSawmillRecipe(ingredientOf(Items.BAMBOO_MOSAIC_SLAB),
                itemStackOf(Items.STICK, 1), 1, "sticks", "bamboo_mosaic_slabs");
        addSawmillRecipe(ingredientOf(ItemTags.WOODEN_BUTTONS), itemStackOf(Items.STICK, 3),
                1, "sticks", "buttons");

        addSawmillRecipe(ingredientOf(Items.LADDER), itemStackOf(Items.STICK, 2),
                1, "sticks", "ladder");

        addSawmillRecipe(ingredientOf(Items.BOWL), itemStackOf(Items.STICK),
                2, "sticks", "bowl");
        addSawmillRecipe(ingredientOf(Items.BOW), itemStackOf(Items.STICK, 3),
                itemStackOf(Items.STRING, 3), "sticks", "bow");
        addSawmillRecipe(ingredientOf(Items.FISHING_ROD), itemStackOf(Items.STICK, 3),
                itemStackOf(Items.STRING, 2), "sticks", "fishing_rod");

        addSawmillRecipe(ingredientOf(Items.PAINTING), itemStackOf(Items.STICK, 8),
                itemStackOf(Items.WOOL.white()), "sticks", "painting");
        addSawmillRecipe(ingredientOf(Items.ITEM_FRAME), itemStackOf(Items.STICK, 8),
                itemStackOf(Items.LEATHER), "sticks", "item_frame");

        addSawmillRecipe(ingredientOf(ConventionalItemTags.WOODEN_RODS), itemStackOf(EPItems.SAWDUST),
                0, "sawdust", "sticks");
    }

    private void buildPlantGrowthChamberRecipes() {
        addBasicFlowerGrowingRecipe(Items.DANDELION, "dandelions");
        addBasicFlowerGrowingRecipe(Items.POPPY, "poppies");
        addBasicFlowerGrowingRecipe(Items.BLUE_ORCHID, "blue_orchids");
        addBasicFlowerGrowingRecipe(Items.ALLIUM, "alliums");
        addBasicFlowerGrowingRecipe(Items.AZURE_BLUET, "azure_bluets");
        addBasicFlowerGrowingRecipe(Items.RED_TULIP, "red_tulips");
        addBasicFlowerGrowingRecipe(Items.ORANGE_TULIP, "orange_tulips");
        addBasicFlowerGrowingRecipe(Items.WHITE_TULIP, "white_tulips");
        addBasicFlowerGrowingRecipe(Items.PINK_TULIP, "pink_tulips");
        addBasicFlowerGrowingRecipe(Items.OXEYE_DAISY, "oxeye_daisies");
        addBasicFlowerGrowingRecipe(Items.CORNFLOWER, "cornflowers");
        addBasicFlowerGrowingRecipe(Items.LILY_OF_THE_VALLEY, "lily_of_the_valley");
        addBasicFlowerGrowingRecipe(Items.OPEN_EYEBLOSSOM, "open_eyeblossoms");
        addBasicFlowerGrowingRecipe(Items.CLOSED_EYEBLOSSOM, "closed_eyeblossoms");

        addBasicFlowerGrowingRecipe(Items.SUNFLOWER, "sunflowers");
        addBasicFlowerGrowingRecipe(Items.LILAC, "lilacs");
        addBasicFlowerGrowingRecipe(Items.ROSE_BUSH, "rose_bushes");
        addBasicFlowerGrowingRecipe(Items.PEONY, "peonies");

        addBasicMushroomsGrowingRecipe(Items.BROWN_MUSHROOM, "brown_mushrooms");
        addBasicMushroomsGrowingRecipe(Items.RED_MUSHROOM, "red_mushrooms");
        addBasicMushroomsGrowingRecipe(Items.SHELF_MUSHROOM, "shelf_mushrooms");

        addBasicAncientFlowerGrowingRecipe(Items.TORCHFLOWER_SEEDS, Items.TORCHFLOWER, "torchflowers");
        addBasicAncientFlowerGrowingRecipe(Items.PITCHER_POD, Items.PITCHER_PLANT, "pitcher_plants");

        addPlantGrowthChamberRecipe(ingredientOf(Items.PINK_PETALS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.PINK_PETALS), new double[] {
                        1., 1., 1., .67, .33, .33, .15
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, "pink_petals", "pink_petals");

        addPlantGrowthChamberRecipe(ingredientOf(Items.WILDFLOWERS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.WILDFLOWERS), new double[] {
                        1., 1., 1., .67, .33, .33, .15
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, "wildflowers", "wildflowers");

        addPlantGrowthChamberRecipe(ingredientOf(Items.SWEET_BERRIES), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.SWEET_BERRIES), new double[] {
                        1., 1., .33, .17
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, "sweet_berries", "sweet_berries");

        addPlantGrowthChamberRecipe(ingredientOf(Items.GLOW_BERRIES), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.GLOW_BERRIES), new double[] {
                        1., 1., .67, .33, .17, .17
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, "glow_berries", "glow_berries");

        addPlantGrowthChamberRecipe(ingredientOf(Items.WHEAT_SEEDS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.WHEAT_SEEDS), new double[] {
                        1., .33, .33
                }),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.WHEAT), new double[] {
                        1., .75, .25
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "wheat", "wheat_seeds");

        addPlantGrowthChamberRecipe(ingredientOf(Items.BEETROOT_SEEDS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.BEETROOT_SEEDS), new double[] {
                        1., .33, .33
                }),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.BEETROOT), new double[] {
                        1., .75, .25, .25
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "beetroots", "beetroot_seeds");

        addPlantGrowthChamberRecipe(ingredientOf(Items.POTATO), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.POTATO), new double[] {
                        1., .75, .25, .25
                }),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.POISONOUS_POTATO), new double[] {
                        .125
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "potatoes", "potato");

        addPlantGrowthChamberRecipe(ingredientOf(Items.CARROT), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.CARROT), new double[] {
                        1., .75, .25, .25
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "carrots", "carrot");

        addPlantGrowthChamberRecipe(ingredientOf(Items.MELON_SEEDS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.MELON_SLICE), new double[] {
                        1., 1., .75, .25, .25
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "melon_slices", "melon_seeds");

        addPlantGrowthChamberRecipe(ingredientOf(Items.PUMPKIN_SEEDS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.PUMPKIN), new double[] {
                        1.
                })
        }, EPSoilTypeTags.CROPS, Fluids.WATER, 0.0625, 4000, "pumpkin", "pumpkin_seeds");

        addPlantGrowthChamberRecipe(ingredientOf(Items.SUGAR_CANE), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.SUGAR_CANE), new double[] {
                        1., 1., .67, .67, .33, .17, .17
                })
        }, EPSoilTypeTags.SUGAR_CANE_CROPS, Fluids.WATER, 0.0625, 4000, "sugar_canes", "sugar_cane");

        addPlantGrowthChamberRecipe(ingredientOf(Items.BAMBOO), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.BAMBOO), new double[] {
                        1., 1., .67, .17
                })
        }, EPSoilTypeTags.SUGAR_CANE_CROPS, Fluids.WATER, 0.0625, 4000, "bamboo", "bamboo");

        addPlantGrowthChamberRecipe(ingredientOf(Items.KELP), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.KELP), new double[] {
                        1., 1., .67, .67, .33, .17, .17
                })
        }, EPSoilTypeTags.WATER_CROPS, Fluids.WATER, 0.25, 4000, "kelp", "kelp");

        addPlantGrowthChamberRecipe(ingredientOf(Items.LILY_PAD), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.LILY_PAD), new double[] {
                        1., .75, .25, .25
                })
        }, EPSoilTypeTags.WATER_CROPS, Fluids.WATER, 0.125, 4000, "lily_pads", "lily_pad");

        addPlantGrowthChamberRecipe(ingredientOf(Items.SEA_PICKLE), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.SEA_PICKLE), new double[] {
                        1., .75, .25, .25
                })
        }, EPSoilTypeTags.WATER_CROPS, Fluids.WATER, 0.25, 4000, "sea_pickles", "sea_pickle");

        addPlantGrowthChamberRecipe(ingredientOf(Items.CACTUS), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.CACTUS), new double[] {
                        1., 1., .75, .25, .125
                }),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.CACTUS_FLOWER), new double[] {
                        .25
                })
        }, EPSoilTypeTags.DESERT_CROPS, Fluids.WATER, 0.001, 4000, "cactus", "cactus");

        addPlantGrowthChamberRecipe(ingredientOf(Items.WITHER_ROSE), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.WITHER_ROSE), new double[] {
                        1., .17
                })
        }, EPSoilTypeTags.NETHER_FLOWERS, Fluids.LAVA, 0.01, 4000, "wither_rose", "wither_roses");

        addPlantGrowthChamberRecipe(ingredientOf(Items.NETHER_WART), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.NETHER_WART), new double[] {
                        1., .75, .25, .25
                })
        }, EPSoilTypeTags.NETHER_CROPS, Fluids.LAVA, 0.001, 4000, "nether_warts", "nether_wart");

        addPlantGrowthChamberRecipe(ingredientOf(Items.CHORUS_FRUIT), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.CHORUS_FRUIT), new double[] {
                        1., 1., .67, .67, .33, .17, .17
                })
        }, EPSoilTypeTags.END_CROPS, Fluids.WATER, 0.00000001, 4000, "chorus_fruits", "chorus_fruit");
    }

    private void buildPlantGrowthChamberFertilizerRecipes() {
        addPlantGrowthChamberFertilizerRecipe(ingredientOf(Items.BONE_MEAL),
                1.5, 1.0, 3.0, "bone_meal");

        addPlantGrowthChamberFertilizerRecipe(ingredientOf(EPItems.BASIC_FERTILIZER),
                2.5, 1.0, 3.5, "basic_fertilizer");

        addPlantGrowthChamberFertilizerRecipe(ingredientOf(EPItems.GOOD_FERTILIZER),
                3.5, 1.0, 5.0, "good_fertilizer");

        addPlantGrowthChamberFertilizerRecipe(ingredientOf(EPItems.ADVANCED_FERTILIZER),
                5.0, 1.0, 6.5, "advanced_fertilizer");
    }

    private void buildPlantGrowthChamberSoilRecipes() {
        //No usage of item tags, because different dirt types might have different multipliers

        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.FARMLAND),
                EPSoilTypes.FARMLAND, 1.5, 1.0, 0.8, "farmland");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.DIRT),
                EPSoilTypes.DIRT, 1.0, 1.0, 1.0, "dirt");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.COARSE_DIRT),
                EPSoilTypes.COARSE_DIRT, 1., 1.1, 0.9, "coarse_dirt");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.GRASS_BLOCK),
                EPSoilTypes.GRASS, 1.1, 1.0, 1.0, "grass");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.PODZOL),
                EPSoilTypes.PODZOL, 1.2, 1.0, 1.0, "podzol");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.MYCELIUM),
                EPSoilTypes.MYCELIUM, 2.0, 1.0, 1.2, "mycelium");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.MUD),
                EPSoilTypes.MUD, 1.2, 0.5, 1.0, "mud");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.MOSS_BLOCK, Items.PALE_MOSS_BLOCK),
                EPSoilTypes.MOSS, 1.1, 0.8, 1.0, "moss");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.CLAY),
                EPSoilTypes.CLAY, 1.0, 0.9, 1.0, "clay");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.SAND, Items.RED_SAND, Items.SUSPICIOUS_SAND),
                EPSoilTypes.SAND, 1.0, 1.0, 1.0, "sand");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.GRAVEL, Items.SUSPICIOUS_GRAVEL),
                EPSoilTypes.GRAVEL, 0.5, 2.0, 2.0, "gravel");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.STONE),
                EPSoilTypes.STONE, 0.5, 2.0, 2.0, "stone");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.NETHERRACK),
                EPSoilTypes.NETHERRACK, 1.0, 1.0, 1.0, "netherrack");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.CRIMSON_NYLIUM, Items.WARPED_NYLIUM),
                EPSoilTypes.NYLIUM, 1.25, 0.75, 1.0, "nylium");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.SOUL_SAND),
                EPSoilTypes.SOUL_SAND, 1.0, 1.0, 1.0, "soul_sand");
        addPlantGrowthChamberSoilRecipe(ingredientOf(Items.END_STONE),
                EPSoilTypes.END_STONE, 1.0, 1.0, 1.0, "end_stone");
    }

    private void buildMetalPressRecipes() {
        addGearMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_IRON), itemStackOf(EPItems.IRON_GEAR));
        addGearMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_STEEL), itemStackOf(EPItems.STEEL_GEAR));

        addRodMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_IRON), itemStackOf(EPItems.IRON_ROD));
        addRodMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_STEEL), itemStackOf(EPItems.STEEL_ROD));

        addWireMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_TIN), itemStackOf(EPItems.TIN_WIRE));
        addWireMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_COPPER), itemStackOf(EPItems.COPPER_WIRE));
        addWireMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_GOLD), itemStackOf(EPItems.GOLD_WIRE));

        addWireMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_ENERGIZED_COPPER), itemStackOf(EPItems.ENERGIZED_COPPER_WIRE));
        addWireMetalPressRecipe(ingredientOf(CommonItemTags.PLATES_ENERGIZED_GOLD), itemStackOf(EPItems.ENERGIZED_GOLD_WIRE));
    }

    private void buildHeatGeneratorRecipes() {
        addHeatGeneratorRecipe(Fluids.LAVA, false, 15, "flowing_lava");
        addHeatGeneratorRecipe(Fluids.LAVA, true, 25, "still_lava");
    }

    private void buildThermalGeneratorRecipes() {
        addThermalGeneratorRecipe(Fluids.LAVA, 50000, "lava");
    }

    private void buildAssemblingMachineRecipes() {
        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.BASIC_SOLAR_CELL), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_ENERGIZED_COPPER), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_TIN), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY), 1)
        }, itemStackOf(EPItems.ADVANCED_SOLAR_CELL));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.ADVANCED_SOLAR_CELL), 2),
                new IngredientWithCount(ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON), 2),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.REDSTONE_DUSTS), 2)
        }, itemStackOf(EPItems.REINFORCED_ADVANCED_SOLAR_CELL));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.REINFORCED_ADVANCED_SOLAR_CELL), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_ENERGIZED_ALLOY), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI), 4),
                new IngredientWithCount(ingredientOf(EPItems.COOLANT_CELL), 2)
        }, itemStackOf(EPItems.ELITE_SOLAR_CELL));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.BASIC_CIRCUIT), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.WIRES_ENERGIZED_COPPER), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON), 4),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.REDSTONE_DUSTS), 2)
        }, itemStackOf(EPItems.ADVANCED_CIRCUIT));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.ADVANCED_CIRCUIT), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD), 6),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON), 6)
        }, itemStackOf(EPItems.PROCESSING_UNIT));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.PROCESSING_UNIT), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.WIRES_SUPERCONDUCTOR), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI), 4),
                new IngredientWithCount(ingredientOf(EPItems.COOLANT_CELL), 2)
        }, itemStackOf(EPItems.QUANTUM_PROCESSING_UNIT));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.PROCESSING_UNIT), 4),
                new IngredientWithCount(ingredientOf(EPItems.TELEPORTER_MATRIX), 4),
                new IngredientWithCount(ingredientOf(EPItems.ENERGIZED_CRYSTAL_MATRIX), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON), 2)
        }, itemStackOf(EPItems.TELEPORTER_PROCESSING_UNIT));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(ConventionalItemTags.AMETHYST_GEMS), 6),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.DIAMOND_GEMS), 2),
                new IngredientWithCount(ingredientOf(ConventionalItemTags.EMERALD_GEMS), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_REDSTONE_ALLOY), 1)
        }, itemStackOf(EPItems.CRYSTAL_MATRIX));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(Items.BLUE_ICE)),
                new IngredientWithCount(ingredientOf(CommonItemTags.DUSTS_CHARCOAL), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.PLATES_TIN), 4)
        }, itemStackOf(EPItems.COOLANT_CELL, 4));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(EPItems.COOLANT_CELL), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI), 4),
                new IngredientWithCount(ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY), 2),
                new IngredientWithCount(ingredientOf(CommonItemTags.WIRES_ENERGIZED_GOLD), 6)
        }, itemStackOf(EPItems.SUPERCONDUCTOR, 3));

        addAssemblingMachineRecipe(new IngredientWithCount[] {
                new IngredientWithCount(ingredientOf(CommonItemTags.PLATES_CRYSTALLIZED_ALLOY), 3),
                new IngredientWithCount(ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY), 6),
                new IngredientWithCount(ingredientOf(CommonItemTags.SILICON), 2)
        }, itemStackOf(EPBlocks.PRESSURIZED_FLUID_PIPE_ITEM, 12));
    }

    private void buildFluidFreezerRecipe() {
        addWaterInputFluidFreezerRecipe(FluidUtils.convertMilliBucketsToDroplets(125), itemStackOf(Items.SNOWBALL));

        addWaterInputFluidFreezerRecipe(FluidUtils.convertMilliBucketsToDroplets(500), itemStackOf(Items.SNOW_BLOCK));

        addWaterInputFluidFreezerRecipe(FluidUtils.convertMilliBucketsToDroplets(1000), itemStackOf(Items.ICE));
    }

    private void buildStoneLiquefierRecipes() {
        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.STONE), FluidUtils.convertMilliBucketsToDroplets(50), "stone");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.COBBLESTONE), FluidUtils.convertMilliBucketsToDroplets(50), "cobblestone");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.DEEPSLATE), FluidUtils.convertMilliBucketsToDroplets(150), "deepslate");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.COBBLED_DEEPSLATE), FluidUtils.convertMilliBucketsToDroplets(150), "cobbled_deepslate");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.GRANITE), FluidUtils.convertMilliBucketsToDroplets(50), "granite");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.DIORITE), FluidUtils.convertMilliBucketsToDroplets(50), "diorite");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.ANDESITE), FluidUtils.convertMilliBucketsToDroplets(50), "andesite");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.BLACKSTONE), FluidUtils.convertMilliBucketsToDroplets(250), "blackstone");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.OBSIDIAN), FluidUtils.convertMilliBucketsToDroplets(1000), "obsidian");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.NETHERRACK), FluidUtils.convertMilliBucketsToDroplets(250), "netherrack");

        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.MAGMA_CREAM), FluidUtils.convertMilliBucketsToDroplets(250), "magma_cream");
        addLavaOutputStoneLiquefierRecipe(ingredientOf(Items.MAGMA_BLOCK), FluidUtils.convertMilliBucketsToDroplets(1000), "magma_block");

        addWaterOutputStoneLiquefierRecipe(ingredientOf(Items.SNOWBALL), FluidUtils.convertMilliBucketsToDroplets(125), "snowball");

        addWaterOutputStoneLiquefierRecipe(ingredientOf(Items.SNOW_BLOCK), FluidUtils.convertMilliBucketsToDroplets(500), "snow_block");

        addWaterOutputStoneLiquefierRecipe(ingredientOf(Items.ICE), FluidUtils.convertMilliBucketsToDroplets(1000), "ice");
    }

    private void buildStoneSolidifierRecipes() {
        addStoneSolidifierRecipe(1000, 50, itemStackOf(Items.STONE));

        addStoneSolidifierRecipe(50, 50, itemStackOf(Items.COBBLESTONE));

        addStoneSolidifierRecipe(1000, 150, itemStackOf(Items.DEEPSLATE));

        addStoneSolidifierRecipe(150, 150, itemStackOf(Items.COBBLED_DEEPSLATE));

        addStoneSolidifierRecipe(1000, 50, itemStackOf(Items.GRANITE));

        addStoneSolidifierRecipe(1000, 50, itemStackOf(Items.DIORITE));

        addStoneSolidifierRecipe(1000, 50, itemStackOf(Items.ANDESITE));

        addStoneSolidifierRecipe(1000, 250, itemStackOf(Items.BLACKSTONE));

        addStoneSolidifierRecipe(1000, 1000, itemStackOf(Items.OBSIDIAN));
    }

    private void buildFiltrationPlantRecipes() {
        addOreFiltrationRecipe(itemStackOf(EPItems.RAW_TIN), 0.05, "tin");
        addOreFiltrationRecipe(itemStackOf(Items.RAW_COPPER), 0.05, "copper");
        addOreFiltrationRecipe(itemStackOf(Items.RAW_IRON), 0.05, "iron");
        addOreFiltrationRecipe(itemStackOf(Items.RAW_GOLD), 0.005, "gold");
    }

    private void buildFluidTransposerRecipes() {
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.white()), itemStackOf(Items.CONCRETE.white()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.orange()), itemStackOf(Items.CONCRETE.orange()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.magenta()), itemStackOf(Items.CONCRETE.magenta()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.lightBlue()), itemStackOf(Items.CONCRETE.lightBlue()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.yellow()), itemStackOf(Items.CONCRETE.yellow()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.lime()), itemStackOf(Items.CONCRETE.lime()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.pink()), itemStackOf(Items.CONCRETE.pink()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.gray()), itemStackOf(Items.CONCRETE.gray()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.lightGray()), itemStackOf(Items.CONCRETE.lightGray()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.cyan()), itemStackOf(Items.CONCRETE.cyan()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.purple()), itemStackOf(Items.CONCRETE.purple()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.blue()), itemStackOf(Items.CONCRETE.blue()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.brown()), itemStackOf(Items.CONCRETE.brown()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.green()), itemStackOf(Items.CONCRETE.green()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.red()), itemStackOf(Items.CONCRETE.red()));
        addConcreteFluidTransposerRecipe(ingredientOf(Items.CONCRETE_POWDER.black()), itemStackOf(Items.CONCRETE.black()));

        addFluidTransposerRecipe(ingredientOf(Items.SPONGE), itemStackOf(Items.WET_SPONGE), FluidTransposerBlockEntity.Mode.FILLING,
                new FluidStack(Fluids.WATER, FluidUtils.convertMilliBucketsToDroplets(1000)));
        addFluidTransposerRecipe(ingredientOf(Items.WET_SPONGE), itemStackOf(Items.SPONGE), FluidTransposerBlockEntity.Mode.EMPTYING,
                new FluidStack(Fluids.WATER, FluidUtils.convertMilliBucketsToDroplets(1000)));

        addFluidTransposerRecipe(ingredientOf(Items.DIRT), itemStackOf(Items.MUD), FluidTransposerBlockEntity.Mode.FILLING,
                new FluidStack(Fluids.WATER, FluidUtils.convertMilliBucketsToDroplets(250)));

        addFluidTransposerRecipe(ingredientOf(Items.GLASS_BOTTLE), itemStackOf(Items.EXPERIENCE_BOTTLE), FluidTransposerBlockEntity.Mode.FILLING,
                new FluidIngredientWithAmount(FluidIngredient.of(ConventionalFluidTags.EXPERIENCE), 27000 /* droplets (= 333 mB + 27 droplets) */));
    }

    private void buildChargerRecipes() {
        addChargerRecipe(ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                itemStackOf(EPItems.ENERGIZED_COPPER_INGOT), 4194304);
    }

    private void buildEnergizerRecipes() {
        addEnergizerRecipe(ingredientOf(ConventionalItemTags.COPPER_INGOTS),
                itemStackOf(EPItems.ENERGIZED_COPPER_INGOT), 32768);
        addEnergizerRecipe(ingredientOf(ConventionalItemTags.GOLD_INGOTS),
                itemStackOf(EPItems.ENERGIZED_GOLD_INGOT), 131072);
        addEnergizerRecipe(ingredientOf(EPItems.CRYSTAL_MATRIX),
                itemStackOf(EPItems.ENERGIZED_CRYSTAL_MATRIX), 524288);
        addEnergizerRecipe(ingredientOf(CommonItemTags.INGOTS_CRYSTALLIZED_ALLOY),
                itemStackOf(EPItems.ENERGIZED_ALLOY_INGOT), 8388608);
    }

    private void buildCrystalGrowthChamberRecipes() {
        addCrystalGrowthChamberRecipe(ingredientOf(ConventionalItemTags.AMETHYST_GEMS),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.AMETHYST_SHARD), new double[] {
                        1., 1., .67, .5, .25, .125
                }), 16000);
        addCrystalGrowthChamberRecipe(new IngredientWithCount(ingredientOf(Items.AMETHYST_BLOCK), 4),
                new OutputItemStackTemplateWithPercentages(itemStackOf(Items.BUDDING_AMETHYST), .25),
                32000);

        addCrystalGrowthChamberRecipe(new IngredientWithCount(ingredientOf(Items.LAPIS_LAZULI), 8),
                new OutputItemStackTemplateWithPercentages(itemStackOf(EPItems.CRYSTALLIZED_LAPIS_LAZULI), 1.),
                128000, "_from_lapis_lazli");
        addCrystalGrowthChamberRecipe(ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                new OutputItemStackTemplateWithPercentages(itemStackOf(EPItems.CRYSTALLIZED_LAPIS_LAZULI), new double[] {
                        1., 1., .67, .5, .25, .125
                }), 32000);
    }

    private void add3x3PackingCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                                    Ingredient unpackedInput, ItemLike packedItem, CraftingBookCategory category,
                                                    String group, String recipeIdSuffix) {
        addShapedCraftingRecipe(hasIngredientTrigger, Map.of(
                '#', unpackedInput
        ), new String[] {
                "###",
                "###",
                "###"
        }, itemStackOf(packedItem.asItem()), category, group, recipeIdSuffix);
    }
    private void add3x3UnpackingCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                                      Ingredient packedInput, ItemLike unpackedItem, CraftingBookCategory category,
                                                      String group, String recipeIdSuffix) {
        addShapelessCraftingRecipe(hasIngredientTrigger, List.of(
                packedInput
        ), itemStackOf(unpackedItem.asItem(), 9), category, group, recipeIdSuffix);
    }
    private void addMetalIngotCraftingRecipes(TagKey<Item> nuggetInput,
                                                     TagKey<Item> blockInput, ItemLike ingotItem, String metalName) {
        add3x3PackingCraftingRecipe(has(nuggetInput), ingredientOf(nuggetInput), ingotItem,
                CraftingBookCategory.MISC, metalName + "_ingot", "_from_nuggets");
        add3x3UnpackingCraftingRecipe(has(blockInput), ingredientOf(blockInput), ingotItem,
                CraftingBookCategory.MISC, metalName + "_ingot", "_from_" + metalName + "_block");
    }
    private void addMetalNuggetCraftingRecipe(TagKey<Item> ingotInput, ItemLike nuggetItem) {
        addShapelessCraftingRecipe(has(ingotInput), List.of(
                ingredientOf(ingotInput)
        ), itemStackOf(nuggetItem.asItem(), 9), CraftingBookCategory.MISC);
    }
    private void addMetalPlateCraftingRecipe(TagKey<Item> ingotInput, ItemLike plateItem) {
        addShapelessCraftingRecipe(has(ingotInput), List.of(
                ingredientOf(CommonItemTags.TOOLS_HAMMERS),
                ingredientOf(ingotInput)
        ), itemStackOf(plateItem.asItem()), CraftingBookCategory.MISC);
    }
    private void addMetalWireCraftingRecipe(TagKey<Item> plateInput, ItemLike wireItem) {
        addShapelessCraftingRecipe(has(plateInput), List.of(
                ingredientOf(CommonItemTags.TOOLS_CUTTERS),
                ingredientOf(plateInput)
        ), itemStackOf(wireItem.asItem(), 2), CraftingBookCategory.MISC);
    }
    private void addHammerCraftingRecipe(TagKey<Item> materialInput, ItemLike hammerItem) {
        addShapedCraftingRecipe(has(materialInput), Map.of(
                'S', ingredientOf(ConventionalItemTags.WOODEN_RODS),
                'M', ingredientOf(materialInput)
        ), new String[] {
                " M ",
                " SM",
                "S  "
        }, itemStackOf(hammerItem.asItem()), CraftingBookCategory.MISC);
    }
    private void addBasicCableCraftingRecipes(TagKey<Item> ingotInput, TagKey<Item> wireInput,
                                              ItemStackTemplate cableItem) {
        addCableCraftingRecipe(ingotInput, cableItem);
        addCableUsingWireCraftingRecipe(wireInput, cableItem);
    }
    private void addCableUsingWireCraftingRecipe(TagKey<Item> wireInput,
                                                 ItemStackTemplate cableItem) {
        addShapedCraftingRecipe(has(wireInput), Map.of(
                'W', ingredientOf(wireInput),
                'I', ingredientOf(EPItems.CABLE_INSULATOR)
        ), new String[] {
                "IWI",
                "IWI",
                "IWI"
        }, cableItem, CraftingBookCategory.MISC, getItemName(cableItem.item().value()), "_using_wire");
    }
    private void addCableCraftingRecipe(TagKey<Item> ingotInput,
                                        ItemStackTemplate cableItem) {
        addShapedCraftingRecipe(has(ingotInput), Map.of(
                'I', ingredientOf(ingotInput),
                'i', ingredientOf(EPItems.CABLE_INSULATOR)
        ), new String[] {
                "iIi",
                "iIi",
                "iIi"
        }, cableItem, CraftingBookCategory.MISC, getItemName(cableItem.item().value()));
    }
    private void addPressMoldUpgradeRecipe(ItemLike pressMoldPreviousTier, Ingredient plate, Ingredient ingot, ItemStackTemplate pressMoldItem) {
        addShapedCraftingRecipe(has(pressMoldPreviousTier), Map.of(
                'P', plate,
                'I', ingot,
                'p', ingredientOf(pressMoldPreviousTier)
        ), new String[] {
                "PIP",
                "IpI",
                "PIP"
        }, pressMoldItem, CraftingBookCategory.MISC);
    }
    private void addEliteUpgradeModuleRecipe(ItemLike upgradeModulePreviousTier, ItemStackTemplate upgradeModuleItem) {
        addShapedCraftingRecipe(has(upgradeModulePreviousTier), Map.of(
                'E', ingredientOf(CommonItemTags.PLATES_ENERGIZED_ALLOY),
                'C', ingredientOf(CommonItemTags.GEMS_CRYSTALLIZED_LAPIS_LAZULI),
                'e', ingredientOf(EPItems.ELITE_UPGRADE_MODULE),
                'U', ingredientOf(upgradeModulePreviousTier)
        ), new String[] {
                "EUE",
                "CeC",
                "EUE"
        }, upgradeModuleItem, CraftingBookCategory.MISC);
    }
    private void addShapedCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                         Map<Character, Ingredient> key, String[] pattern,
                                         ItemStackTemplate result, CraftingBookCategory category) {
        addShapedCraftingRecipe(hasIngredientTrigger, key, pattern, result, category, "");
    }
    private void addShapedCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                         Map<Character, Ingredient> key, String[] pattern,
                                         ItemStackTemplate result, CraftingBookCategory category,
                                         String group) {
        addShapedCraftingRecipe(hasIngredientTrigger, key, pattern, result, category, group, "");
    }
    private void addShapedCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                         Map<Character, Ingredient> key, String[] pattern,
                                         ItemStackTemplate result, CraftingBookCategory category,
                                         String group, String recipeIdSuffix) {
        addShapedCraftingRecipe(hasIngredientTrigger, key, pattern, result, category, group, recipeIdSuffix, "");
    }
    private void addShapedCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                         Map<Character, Ingredient> key, String[] pattern,
                                         ItemStackTemplate result, CraftingBookCategory category,
                                         String group, String recipeIdSuffix, String recipeIdPrefix) {
        Identifier recipeId = EPAPI.id("crafting/" +
                recipeIdPrefix + getItemName(result.item().value()) + recipeIdSuffix);

        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", hasIngredientTrigger)
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        ShapedRecipe recipe = new ShapedRecipe(new Recipe.CommonInfo(true),
                new CraftingRecipe.CraftingBookInfo(category, Objects.requireNonNullElse(group, "")),
                ShapedRecipePattern.of(key, pattern), result);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }
    private void addShapelessCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                            List<Ingredient> inputs, ItemStackTemplate result, CraftingBookCategory category) {
        addShapelessCraftingRecipe(hasIngredientTrigger, inputs, result, category, "");
    }
    private void addShapelessCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                            List<Ingredient> inputs, ItemStackTemplate result, CraftingBookCategory category,
                                            String group) {
        addShapelessCraftingRecipe(hasIngredientTrigger, inputs, result, category, group, "");
    }
    private void addShapelessCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                            List<Ingredient> inputs, ItemStackTemplate result, CraftingBookCategory category,
                                            String group, String recipeIdSuffix) {
        addShapelessCraftingRecipe(hasIngredientTrigger, inputs, result, category, group, recipeIdSuffix, "");
    }
    private void addShapelessCraftingRecipe(Criterion<InventoryChangeTrigger.TriggerInstance> hasIngredientTrigger,
                                            List<Ingredient> inputs, ItemStackTemplate result, CraftingBookCategory category,
                                            String group, String recipeIdSuffix, String recipeIdPrefix) {
        Identifier recipeId = EPAPI.id("crafting/" +
                recipeIdPrefix + getItemName(result.item().value()) + recipeIdSuffix);

        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", hasIngredientTrigger)
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        ShapelessRecipe recipe = new ShapelessRecipe(new Recipe.CommonInfo(true),
                new CraftingRecipe.CraftingBookInfo(category, Objects.requireNonNullElse(group, "")), result,
                NonNullList.of(null, inputs.toArray(Ingredient[]::new)));
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }
    private void addCustomCraftingRecipe(Supplier<? extends CustomRecipe> customRecipeFactory,
                                         String recipeIdString) {
        Identifier recipeId = EPAPI.id("crafting/" +
                recipeIdString);

        CustomRecipe recipe = customRecipeFactory.get();
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addBlastingAndSmeltingRecipes(ItemLike ingredient, ItemStackTemplate result,
                                               CookingBookCategory category, int time, float xp, String group,
                                               String recipeIngredientName) {
        addBlastingRecipe(ingredient, result, category, time, xp, group, recipeIngredientName);
        addSmeltingRecipe(ingredient, result, category, time, xp, group, recipeIngredientName);
    }
    private void addBlastingAndSmeltingRecipes(TagKey<Item> ingredient, ItemStackTemplate result,
                                               CookingBookCategory category, int time, float xp, String group,
                                               String recipeIngredientName) {
        addBlastingRecipe(ingredient, result, category, time, xp, group, recipeIngredientName);
        addSmeltingRecipe(ingredient, result, category, time, xp, group, recipeIngredientName);
    }

    private void addSmeltingRecipe(ItemLike ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group) {
        Identifier recipeId = EPAPI.id("smelting/" +
                getItemName(result.item().value()));

        addSmeltingRecipe(ingredient, result, category, time, xp, group, recipeId);
    }
    private void addSmeltingRecipe(ItemLike ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("smelting/" +
                getItemName(result.item().value()) + "_from_smelting_" + recipeIngredientName);

        addSmeltingRecipe(ingredient, result, category, time, xp, group, recipeId);
    }
    private void addSmeltingRecipe(ItemLike ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group, Identifier recipeId) {
        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", has(ingredient))
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        AbstractCookingRecipe recipe = new SmeltingRecipe(new Recipe.CommonInfo(true),
                new AbstractCookingRecipe.CookingBookInfo(category, Objects.requireNonNullElse(group, "")),
                ingredientOf(ingredient), result, xp, time);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }
    private void addSmeltingRecipe(TagKey<Item> ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("smelting/" +
                getItemName(result.item().value()) + "_from_smelting_" + recipeIngredientName);

        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", has(ingredient))
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        AbstractCookingRecipe recipe = new SmeltingRecipe(new Recipe.CommonInfo(true),
                new AbstractCookingRecipe.CookingBookInfo(category, Objects.requireNonNullElse(group, "")),
                ingredientOf(ingredient), result, xp, time);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }

    private void addBlastingRecipe(ItemLike ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("blasting/" +
                getItemName(result.item().value()) + "_from_blasting_" + recipeIngredientName);

        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", has(ingredient))
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        AbstractCookingRecipe recipe = new BlastingRecipe(new Recipe.CommonInfo(true),
                new AbstractCookingRecipe.CookingBookInfo(category, Objects.requireNonNullElse(group, "")),
                ingredientOf(ingredient), result, xp, time);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }
    private void addBlastingRecipe(TagKey<Item> ingredient, ItemStackTemplate result, CookingBookCategory category,
                                   int time, float xp, String group, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("blasting/" +
                getItemName(result.item().value()) + "_from_blasting_" + recipeIngredientName);

        Advancement.Builder advancementBuilder = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", has(ingredient))
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        AbstractCookingRecipe recipe = new BlastingRecipe(new Recipe.CommonInfo(true),
                new AbstractCookingRecipe.CookingBookInfo(category, Objects.requireNonNullElse(group, "")),
                ingredientOf(ingredient), result, xp, time);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }

    private void addNetheriteSmithingUpgradeRecipe(Ingredient base, ItemStackTemplate output) {
        Identifier recipeId = EPAPI.id("smithing/" +
                getItemName(output.item().value()));

        Advancement.Builder advancementBuilder = this.output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(this.output.lookup(Registries.RECIPE).getOrThrow(getKey(recipeId))))
                .addCriterion("has_the_ingredient", has(ConventionalItemTags.NETHERITE_INGOTS))
                .rewards(AdvancementRewards.Builder.recipe(getKey(recipeId)))
                .requirements(AdvancementRequirements.Strategy.OR);
        SmithingTransformRecipe recipe = new SmithingTransformRecipe(new Recipe.CommonInfo(true),
                Optional.of(ingredientOf(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)), base,
                Optional.of(ingredientOf(ConventionalItemTags.NETHERITE_INGOTS)), output);
        this.output.accept(getKey(recipeId), recipe, advancementBuilder.build(recipeId.withPrefix("recipes/")));
    }

    private void addAlloyFurnaceRecipe(IngredientWithCount[] inputs, ItemStackTemplate output,
                                       int ticks) {
        addAlloyFurnaceRecipe(inputs, output, OutputItemStackTemplateWithPercentages.EMPTY, ticks);
    }
    private void addAlloyFurnaceRecipe(IngredientWithCount[] inputs, ItemStackTemplate output,
                                       OutputItemStackTemplateWithPercentages secondaryOutput, int ticks) {
        Identifier recipeId = EPAPI.id("alloy_furnace/" +
                getItemName(output.item().value()));

        AlloyFurnaceRecipe recipe = new AlloyFurnaceRecipe(output, secondaryOutput, inputs, ticks);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addPressMoldMakerRecipe(int clayCount, ItemStackTemplate output) {
        Identifier recipeId = EPAPI.id("press_mold_maker/" +
                getItemName(output.item().value()));

        PressMoldMakerRecipe recipe = new PressMoldMakerRecipe(output, clayCount);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addPlateCompressorRecipes(Ingredient ingotInput,
                                           Ingredient blockInput, ItemStackTemplate output, String metalName) {
        addPlateCompressorIngotRecipe(ingotInput, output, metalName);
        addCompressorRecipe(blockInput, output.withCount(9), metalName + "_block");
    }
    private void addPlateCompressorIngotRecipe(Ingredient ingotInput,
                                               ItemStackTemplate output, String metalName) {
        addCompressorRecipe(ingotInput, output, metalName + "_ingot");
    }
    private void addCompressorRecipe(Ingredient input, ItemStackTemplate output, String recipeIngredientName) {
        addCompressorRecipe(new IngredientWithCount(input), output, recipeIngredientName);
    }
    private void addCompressorRecipe(IngredientWithCount input, ItemStackTemplate output, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("compressing/" +
                getItemName(output.item().value()) + "_from_compressing_" + recipeIngredientName);

        CompressorRecipe recipe = new CompressorRecipe(output, input);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addCrusherRecipe(Ingredient input, ItemStackTemplate output,
                                  String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("crusher/" +
                getItemName(output.item().value()) + "_from_crushing_" + recipeIngredientName);

        CrusherRecipe recipe = new CrusherRecipe(output, input);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addBasicMetalPulverizerRecipes(Ingredient oreInput,
                                                Ingredient rawMetalInput, Ingredient rawMetalBlockInput,
                                                Ingredient ingotInput, ItemStackTemplate output, String metalName) {
        addPulverizerRecipe(oreInput, new PulverizerRecipe.OutputItemStackWithPercentages(output, new double[] {
                1., 1., .25
        }, new double[] {
                1., 1, .5, .25
        }), metalName + "_ores");

        addRawMetalAndIngotPulverizerRecipes(rawMetalInput, rawMetalBlockInput, ingotInput, output, metalName);
    }
    private void addRawMetalAndIngotPulverizerRecipes(Ingredient rawMetalInput, Ingredient rawMetalBlockInput,
                                                      Ingredient ingotInput, ItemStackTemplate output, String metalName) {
        addPulverizerRecipe(rawMetalInput, new PulverizerRecipe.OutputItemStackWithPercentages(output, new double[] {
                1., .25
        }, new double[] {
                1., .5
        }), "raw_" + metalName);

        addPulverizerRecipe(rawMetalBlockInput, new PulverizerRecipe.OutputItemStackWithPercentages(output, new double[] {
                1., 1., 1., 1., 1., 1., 1., 1., 1., .5, .5, .25
        }, new double[] {
                1., 1., 1., 1., 1., 1., 1., 1., 1., .75, .5, .25, .25
        }), "raw_" + metalName + "_blocks");

        addPulverizerRecipe(ingotInput, new PulverizerRecipe.OutputItemStackWithPercentages(output,
                1., 1.), metalName + "_ingots");
    }
    private void addPulverizerRecipe(Ingredient input,
                                            PulverizerRecipe.OutputItemStackWithPercentages output,
                                            String recipeIngredientName) {
        addPulverizerRecipe(input, output,
                new PulverizerRecipe.OutputItemStackWithPercentages(null, new double[0], new double[0]), recipeIngredientName);
    }
    private void addPulverizerRecipe(Ingredient input,
                                     PulverizerRecipe.OutputItemStackWithPercentages output,
                                     PulverizerRecipe.OutputItemStackWithPercentages secondaryOutput,
                                     String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("pulverizer/" +
                getItemName(output.output().item().value()) + "_from_pulverizer_" + recipeIngredientName);

        PulverizerRecipe recipe = new PulverizerRecipe(output, secondaryOutput, input);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addBasicWoodSawmillRecipe(ItemStackTemplate planksItem,
                                           Ingredient logsInput, Ingredient fenceInput, Ingredient fenceGateInput,
                                           Ingredient doorInput, Ingredient trapdoorInput, Ingredient pressurePlateInput,
                                           Ingredient signInput, Ingredient shelfInput, Ingredient boatInput,
                                           Ingredient chestBoatInput, boolean isRaft, String woodName) {
        addSawmillRecipe(logsInput, planksItem.withCount(6), 1, getItemName(planksItem.item().value()),
                woodName + "_logs");

        addBasicWoodWithoutLogsSawmillRecipe(planksItem, fenceInput, fenceGateInput, doorInput, trapdoorInput,
                pressurePlateInput, signInput, shelfInput, boatInput, chestBoatInput, isRaft, woodName);
    }
    private void addBasicWoodWithoutLogsSawmillRecipe(ItemStackTemplate planksItem,
                                                      Ingredient fenceInput, Ingredient fenceGateInput,
                                                      Ingredient doorInput, Ingredient trapdoorInput, Ingredient pressurePlateInput,
                                                      Ingredient signInput, Ingredient shelfInput, Ingredient boatInput,
                                                      Ingredient chestBoatInput, boolean isRaft, String woodName) {
        addBasicWoodWithoutLogsAndBoatsSawmillRecipe(planksItem, fenceInput, fenceGateInput, doorInput,
                trapdoorInput, pressurePlateInput, signInput, shelfInput, woodName);

        addSawmillRecipe(boatInput, planksItem.withCount(4), 3, getItemName(planksItem.item().value()),
                woodName + (isRaft?"_raft":"_boat"));
        addSawmillRecipe(chestBoatInput, planksItem.withCount(5), 7, getItemName(planksItem.item().value()),
                woodName + (isRaft?"_chest_raft":"_chest_boat"));
    }
    private void addBasicWoodWithoutLogsAndBoatsSawmillRecipe(ItemStackTemplate planksItem,
                                                              Ingredient fenceInput, Ingredient fenceGateInput,
                                                              Ingredient doorInput, Ingredient trapdoorInput, Ingredient pressurePlateInput,
                                                              Ingredient signInput, Ingredient shelfInput, String woodName) {
        addSawmillRecipe(fenceInput, planksItem, 2, getItemName(planksItem.item().value()),
                woodName + "_fence");
        addSawmillRecipe(fenceGateInput, planksItem.withCount(2), 3, getItemName(planksItem.item().value()),
                woodName + "_fence_gate");
        addSawmillRecipe(doorInput, planksItem, 3, getItemName(planksItem.item().value()),
                woodName + "_door");
        addSawmillRecipe(trapdoorInput, planksItem.withCount(2), 3, getItemName(planksItem.item().value()),
                woodName + "_trapdoor");
        addSawmillRecipe(pressurePlateInput, planksItem, 2, getItemName(planksItem.item().value()),
                woodName + "_pressure_plate");
        addSawmillRecipe(signInput, planksItem.withCount(2), 1, getItemName(planksItem.item().value()),
                woodName + "_sign");
        addSawmillRecipe(shelfInput, planksItem.withCount(3), 1, getItemName(planksItem.item().value()),
                woodName + "_shelf");
    }
    private void addSawmillRecipe(Ingredient input, ItemStackTemplate output,
                                  int sawdustAmount, String outputName, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("sawmill/" +
                outputName + "_from_sawing_" + recipeIngredientName);

        SawmillRecipe recipe = new SawmillRecipe(output, input, sawdustAmount);
        this.output.accept(getKey(recipeId), recipe, null);
    }
    private void addSawmillRecipe(Ingredient input, ItemStackTemplate output,
                                  ItemStackTemplate secondaryOutput, String outputName, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("sawmill/" +
                outputName + "_from_sawing_" + recipeIngredientName);

        SawmillRecipe recipe = new SawmillRecipe(output, secondaryOutput, input);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addBasicFlowerGrowingRecipe(ItemLike flowerItem,
                                                    String outputName) {
        addPlantGrowthChamberRecipe(ingredientOf(flowerItem), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(flowerItem.asItem()), new double[] {
                        1., 1., .33
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, outputName, getItemName(flowerItem));
    }
    private void addBasicMushroomsGrowingRecipe(ItemLike mushroomItem,
                                                       String outputName) {
        addPlantGrowthChamberRecipe(ingredientOf(mushroomItem), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(mushroomItem.asItem()), new double[] {
                        1., 1., .5, .25
                })
        }, EPSoilTypeTags.MUSHROOMS, Fluids.WATER, 0.0625, 4000, outputName, getItemName(mushroomItem));
    }
    private void addBasicAncientFlowerGrowingRecipe(ItemLike seedItem,
                                                           ItemLike flowerItem, String outputName) {
        addPlantGrowthChamberRecipe(ingredientOf(seedItem), new OutputItemStackTemplateWithPercentages[] {
                new OutputItemStackTemplateWithPercentages(itemStackOf(seedItem.asItem()), new double[] {
                        1., .33, .15
                }),
                new OutputItemStackTemplateWithPercentages(itemStackOf(flowerItem.asItem()), new double[] {
                        1., .15
                })
        }, EPSoilTypeTags.FLOWERS, Fluids.WATER, 0.0625, 4000, outputName, getItemName(seedItem));
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             TagKey<SoilType> soilType,
                                             Fluid fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        addPlantGrowthChamberRecipe(input, outputs, soilType, new Fluid[] {fluid}, fluidConsumption, ticks, outputName, recipeIngredientName);
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             TagKey<SoilType> soilType,
                                             Fluid[] fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        addPlantGrowthChamberRecipe(input, outputs, soilType, Arrays.asList(fluid), fluidConsumption, ticks, outputName, recipeIngredientName);
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             TagKey<SoilType> soilType,
                                             List<Fluid> fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        addPlantGrowthChamberRecipe(input, outputs, soilType, FluidIngredient.of(fluid), fluidConsumption, ticks, outputName, recipeIngredientName);
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             TagKey<SoilType> soilType,
                                             TagKey<Fluid> fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        addPlantGrowthChamberRecipe(input, outputs, soilType, FluidIngredient.of(fluid), fluidConsumption, ticks, outputName, recipeIngredientName);
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             TagKey<SoilType> soilType,
                                             FluidIngredient fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        addPlantGrowthChamberRecipe(input, outputs, SoilTypeIngredient.of(soilType), fluid, fluidConsumption, ticks, outputName, recipeIngredientName);
    }
    private void addPlantGrowthChamberRecipe(Ingredient input,
                                             OutputItemStackTemplateWithPercentages[] outputs,
                                             SoilTypeIngredient soilType,
                                             FluidIngredient fluid, double fluidConsumption, int ticks,
                                             String outputName, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("growing/" +
                outputName + "_from_growing_" + recipeIngredientName);

        PlantGrowthChamberRecipe recipe = new PlantGrowthChamberRecipe(outputs, input, soilType, fluid, fluidConsumption, ticks);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addPlantGrowthChamberFertilizerRecipe(Ingredient input, double speedMultiplier,
                                                       double fluidConsumptionMultiplier, double energyConsumptionMultiplier,
                                                       String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("growing/fertilizer/" +
                recipeIngredientName);

        PlantGrowthChamberFertilizerRecipe recipe = new PlantGrowthChamberFertilizerRecipe(input, speedMultiplier,
                fluidConsumptionMultiplier, energyConsumptionMultiplier);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addPlantGrowthChamberSoilRecipe(Ingredient input,
                                                 ResourceKey<SoilType> soilType,
                                                 double speedMultiplier,
                                                 double fluidConsumptionMultiplier, double energyConsumptionMultiplier,
                                                 String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("growing/soil/" +
                recipeIngredientName);

        PlantGrowthChamberSoilRecipe recipe = new PlantGrowthChamberSoilRecipe(input, soilType,
                speedMultiplier, fluidConsumptionMultiplier, energyConsumptionMultiplier);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addGearMetalPressRecipe(Ingredient input, ItemStackTemplate output) {
        addMetalPressRecipe(new IngredientWithCount(input, 2), output, ingredientOf(EnergizedPowerItemTags.METAL_PRESS_MOLDS_GEAR));
    }
    private void addRodMetalPressRecipe(Ingredient input, ItemStackTemplate output) {
        addMetalPressRecipe(input, output.withCount(2), ingredientOf(EnergizedPowerItemTags.METAL_PRESS_MOLDS_ROD));
    }
    private void addWireMetalPressRecipe(Ingredient input, ItemStackTemplate output) {
        addMetalPressRecipe(input, output.withCount(3), ingredientOf(EnergizedPowerItemTags.METAL_PRESS_MOLDS_WIRE));
    }
    private void addMetalPressRecipe(Ingredient input, ItemStackTemplate output,
                                     Ingredient pressMold) {
        addMetalPressRecipe(new IngredientWithCount(input), output, pressMold);
    }
    private void addMetalPressRecipe(IngredientWithCount input, ItemStackTemplate output,
                                     Ingredient pressMold) {
        Identifier recipeId = EPAPI.id("metal_press/" +
                getItemName(output.item().value()));

        MetalPressRecipe recipe = new MetalPressRecipe(output, pressMold, input);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addHeatGeneratorRecipe(Fluid input, boolean sourceFluid, int energyProduction,
                                               String recipeIngredientName) {
        addHeatGeneratorRecipe(new Fluid[] {
                input
        }, sourceFluid, energyProduction, recipeIngredientName);
    }
    private void addHeatGeneratorRecipe(Fluid[] input, boolean sourceFluid, int energyProduction,
                                        String recipeIngredientName) {
        addHeatGeneratorRecipe(Arrays.asList(input), sourceFluid, energyProduction, recipeIngredientName);
    }
    private void addHeatGeneratorRecipe(List<Fluid> input, boolean sourceFluid, int energyProduction,
                                        String recipeIngredientName) {
        addHeatGeneratorRecipe(FluidIngredient.of(input), sourceFluid, energyProduction, recipeIngredientName);
    }
    private void addHeatGeneratorRecipe(TagKey<Fluid> input, boolean sourceFluid, int energyProduction,
                                        String recipeIngredientName) {
        addHeatGeneratorRecipe(FluidIngredient.of(input), sourceFluid, energyProduction, recipeIngredientName);
    }
    private void addHeatGeneratorRecipe(FluidIngredient input, boolean sourceFluid, int energyProduction,
                                        String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("heat_generator/" +
                "energy_production_from_" + recipeIngredientName);

        HeatGeneratorRecipe recipe = new HeatGeneratorRecipe(input, sourceFluid, energyProduction);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addThermalGeneratorRecipe(Fluid input, int energyProduction,
                                                  String recipeIngredientName) {
        addThermalGeneratorRecipe(new Fluid[] {
                input
        }, energyProduction, recipeIngredientName);
    }
    private void addThermalGeneratorRecipe(Fluid[] input, int energyProduction,
                                           String recipeIngredientName) {
        addThermalGeneratorRecipe(Arrays.asList(input), energyProduction, recipeIngredientName);
    }
    private void addThermalGeneratorRecipe(List<Fluid> input, int energyProduction,
                                           String recipeIngredientName) {
        addThermalGeneratorRecipe(FluidIngredient.of(input), energyProduction, recipeIngredientName);
    }
    private void addThermalGeneratorRecipe(TagKey<Fluid> input, int energyProduction,
                                           String recipeIngredientName) {
        addThermalGeneratorRecipe(FluidIngredient.of(input), energyProduction, recipeIngredientName);
    }
    private void addThermalGeneratorRecipe(FluidIngredient input, int energyProduction,
                                           String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("thermal_generator/" +
                "energy_production_from_" + recipeIngredientName);

        ThermalGeneratorRecipe recipe = new ThermalGeneratorRecipe(input, energyProduction);
        this.output.accept(getKey(recipeId), recipe, null);
    }
    private void addWaterInputFluidFreezerRecipe(long waterAmount, ItemStackTemplate output) {
        addFluidFreezerRecipe(new FluidStack(Fluids.WATER, waterAmount), output);
    }
    private void addFluidFreezerRecipe(FluidStack input, ItemStackTemplate output) {
        addFluidFreezerRecipe(Either.left(input), output);
    }
    private void addFluidFreezerRecipe(FluidIngredientWithAmount input, ItemStackTemplate output) {
        addFluidFreezerRecipe(Either.right(input), output);
    }
    private void addFluidFreezerRecipe(Either<FluidStack, FluidIngredientWithAmount> input, ItemStackTemplate output) {
        Identifier recipeId = EPAPI.id("fluid_freezer/" + getItemName(output.item().value()));

        FluidFreezerRecipe recipe = new FluidFreezerRecipe(input, output);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addLavaOutputStoneLiquefierRecipe(Ingredient input, long lavaAmount, String recipeIngredientName) {
        addStoneLiquefierRecipe(input, new FluidStack(Fluids.LAVA, lavaAmount), recipeIngredientName);
    }
    private void addWaterOutputStoneLiquefierRecipe(Ingredient input, long waterAmount, String recipeIngredientName) {
        addStoneLiquefierRecipe(input, new FluidStack(Fluids.WATER, waterAmount), recipeIngredientName);
    }
    private void addStoneLiquefierRecipe(Ingredient input, FluidStack output, String recipeIngredientName) {
        Identifier recipeId = EPAPI.id("stone_liquefier/" + recipeIngredientName);

        StoneLiquefierRecipe recipe = new StoneLiquefierRecipe(input, output);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addStoneSolidifierRecipe(int waterAmount, int lavaAmount, ItemStackTemplate output) {
        Identifier recipeId = EPAPI.id("stone_solidifier/" +
                getItemName(output.item().value()));

        StoneSolidifierRecipe recipe = new StoneSolidifierRecipe(output, waterAmount, lavaAmount);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addAssemblingMachineRecipe(IngredientWithCount[] inputs, ItemStackTemplate output) {
        Identifier recipeId = EPAPI.id("assembling/" +
                getItemName(output.item().value()));

        AssemblingMachineRecipe recipe = new AssemblingMachineRecipe(output, inputs);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addOreFiltrationRecipe(ItemStackTemplate oreOutput, double oreOutputPercentage,
                                               String oreName) {
        addFiltrationPlantRecipe(new OutputItemStackTemplateWithPercentages(itemStackOf(EPItems.STONE_PEBBLE), .33),
                new OutputItemStackTemplateWithPercentages(oreOutput, oreOutputPercentage), BuiltInRegistries.ITEM.getKey(oreOutput.item().value()),
                oreName + "_ore_filtration");
    }
    private void addFiltrationPlantRecipe(OutputItemStackTemplateWithPercentages output,
                                          Identifier icon, String recipeName) {
        addFiltrationPlantRecipe(output, OutputItemStackTemplateWithPercentages.EMPTY, icon, recipeName);
    }
    private void addFiltrationPlantRecipe(OutputItemStackTemplateWithPercentages output,
                                          OutputItemStackTemplateWithPercentages secondaryOutput, Identifier icon,
                                          String recipeName) {
        Identifier recipeId = EPAPI.id("filtration_plant/" +
                recipeName);

        FiltrationPlantRecipe recipe = new FiltrationPlantRecipe(output, secondaryOutput, icon);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addConcreteFluidTransposerRecipe(Ingredient input, ItemStackTemplate output) {
        addFluidTransposerRecipe(input, output, FluidTransposerBlockEntity.Mode.FILLING,
                new FluidStack(Fluids.WATER, FluidUtils.convertMilliBucketsToDroplets(1000)));
    }
    private void addFluidTransposerRecipe(Ingredient input, ItemStackTemplate output,
                                          FluidTransposerBlockEntity.Mode mode, FluidStack fluid) {
        addFluidTransposerRecipe(input, output, mode, Either.left(fluid));
    }
    private void addFluidTransposerRecipe(Ingredient input, ItemStackTemplate output,
                                          FluidTransposerBlockEntity.Mode mode, FluidIngredientWithAmount fluid) {
        addFluidTransposerRecipe(input, output, mode, Either.right(fluid));
    }
    private void addFluidTransposerRecipe(Ingredient input, ItemStackTemplate output,
                                          FluidTransposerBlockEntity.Mode mode, Either<FluidStack, FluidIngredientWithAmount> fluid) {
        Identifier recipeId = EPAPI.id("fluid_transposer/" +
                getItemName(output.item().value()));

        FluidTransposerRecipe recipe = new FluidTransposerRecipe(mode, output, input, fluid);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addChargerRecipe(Ingredient input, ItemStackTemplate output, int energyConsumption) {
        Identifier recipeId = EPAPI.id("charger/" +
                getItemName(output.item().value()));

        ChargerRecipe recipe = new ChargerRecipe(output, input, energyConsumption);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addEnergizerRecipe(Ingredient input, ItemStackTemplate output, int energyConsumption) {
        Identifier recipeId = EPAPI.id("energizer/" +
                getItemName(output.item().value()));

        EnergizerRecipe recipe = new EnergizerRecipe(output, input, energyConsumption);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private void addCrystalGrowthChamberRecipe(Ingredient input, OutputItemStackTemplateWithPercentages output,
                                                      int ticks) {
        addCrystalGrowthChamberRecipe(new IngredientWithCount(input, 1), output, ticks);
    }
    private void addCrystalGrowthChamberRecipe(IngredientWithCount input, OutputItemStackTemplateWithPercentages output,
                                               int ticks) {
        addCrystalGrowthChamberRecipe(input, output, ticks, "");
    }
    private void addCrystalGrowthChamberRecipe(IngredientWithCount input, OutputItemStackTemplateWithPercentages output,
                                               int ticks, String recipeIdSuffix) {
        Identifier recipeId = EPAPI.id("crystal_growing/" +
                getItemName(output.output().item().value()) + recipeIdSuffix);

        CrystalGrowthChamberRecipe recipe = new CrystalGrowthChamberRecipe(output, input, ticks);
        this.output.accept(getKey(recipeId), recipe, null);
    }

    private Ingredient ingredientOf(ItemLike item) {
        return Ingredient.of(item);
    }

    private Ingredient ingredientOf(ItemLike... items) {
        return Ingredient.of(items);
    }

    private Ingredient ingredientOf(TagKey<Item> tagKey) {
        return Ingredient.of(registries.lookupOrThrow(Registries.ITEM).getOrThrow(tagKey));
    }

    private ItemStackTemplate itemStackOf(Item item) {
        return new ItemStackTemplate(item);
    }

    private ItemStackTemplate itemStackOf(Item item, int count) {
        return new ItemStackTemplate(item, count);
    }

    private static ResourceKey<Recipe<?>> getKey(Identifier recipeId) {
        return ResourceKey.create(Registries.RECIPE, recipeId);
    }
}
