package me.jddev0.ep.integration.rrv;

import cc.cassian.rrv.api.ReliableRecipeViewerClientPlugin;
import cc.cassian.rrv.api.recipe.ItemView;
import cc.cassian.rrv.client.recipe.ClientRecipeManager;
import cc.cassian.rrv.common.builtin.blasting.BlastingClientRecipeType;
import cc.cassian.rrv.common.builtin.burning.BurningClientRecipeType;
import cc.cassian.rrv.common.builtin.crafting.CraftingClientRecipe;
import cc.cassian.rrv.common.builtin.crafting.CraftingClientRecipeType;
import cc.cassian.rrv.common.builtin.smelting.SmeltingClientRecipeType;
import cc.cassian.rrv.common.builtin.smoking.SmokingClientRecipeType;
import cc.cassian.rrv.common.builtin.stonecutting.StonecutterClientRecipeType;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import me.jddev0.ep.item.EPItems;
import me.jddev0.ep.mixin.integration.rrv.recipe.StonecutterClientRecipeTypeMixin;
import me.jddev0.ep.recipe.EPRecipes;
import me.jddev0.ep.recipe.FarmlandCraftingRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.neoforged.neoforge.common.Tags;

public class EnergizedPowerRRVClientPlugin implements ReliableRecipeViewerClientPlugin {
    @Override
    public void onIntegrationInitialize() {
        ItemView.addClientRecipeProvider(recipeList -> {
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.CHARGER_TYPE.get()).stream().
                    map(ChargerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.CRUSHER_TYPE.get()).stream().
                    map(CrusherClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PULVERIZER_TYPE.get()).stream().
                    map(PulverizerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PULVERIZER_TYPE.get()).stream().
                    map(AdvancedPulverizerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.SAWMILL_TYPE.get()).stream().
                    map(SawmillClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.COMPRESSOR_TYPE.get()).stream().
                    map(CompressorClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.METAL_PRESS_TYPE.get()).stream().
                    map(MetalPressClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.ASSEMBLING_MACHINE_TYPE.get()).stream().
                    map(AssemblingMachineClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PLANT_GROWTH_CHAMBER_TYPE.get()).stream().
                    map(recipe -> new PlantGrowthChamberClientRecipe(
                            recipe, ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PLANT_GROWTH_CHAMBER_SOIL_TYPE.get()))
                    ).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PLANT_GROWTH_CHAMBER_FERTILIZER_TYPE.get()).stream().
                    map(PlantGrowthChamberFertilizerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PLANT_GROWTH_CHAMBER_SOIL_TYPE.get()).stream().
                    map(PlantGrowthChamberSoilClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.ENERGIZER_TYPE.get()).stream().
                    map(EnergizerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.CRYSTAL_GROWTH_CHAMBER_TYPE.get()).stream().
                    map(CrystalGrowthChamberClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.PRESS_MOLD_MAKER_TYPE.get()).stream().
                    map(PressMoldMakerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.ALLOY_FURNACE_TYPE.get()).stream().
                    map(AlloyFurnaceClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.FLUID_FREEZER_TYPE.get()).stream().
                    map(FluidFreezerClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.STONE_LIQUEFIER_TYPE.get()).stream().
                    map(StoneLiquefierClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.STONE_SOLIDIFIER_TYPE.get()).stream().
                    map(StoneSolidifierClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.FILTRATION_PLANT_TYPE.get()).stream().
                    map(FiltrationPlantClientRecipe::new).forEach(recipeList::add);
            ClientRecipeManager.INSTANCE.getRecipesForType(EPRecipes.FLUID_TRANSPOSER_TYPE.get()).stream().
                    map(FluidTransposerClientRecipe::new).forEach(recipeList::add);

            recipeList.add(new InWorldClientRecipe(new InWorldClientRecipe.InWorldRecipe(
                    EPAPI.id("/in_world_crafting/cable_insulator"),
                    Ingredient.of(ClientRecipeManager.INSTANCE.registryAccess().lookupOrThrow(Registries.ITEM).getOrThrow(Tags.Items.TOOLS_SHEAR)),
                    Ingredient.of(ClientRecipeManager.INSTANCE.registryAccess().lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.WOOL)),
                    new ItemStack(EPItems.CABLE_INSULATOR.get(), 18))
            ));

            recipeList.add(new DispenserClientRecipe(new DispenserClientRecipe.DispenserRecipe(
                    EPAPI.id("/dispenser/cable_insulator"),
                    Ingredient.of(ClientRecipeManager.INSTANCE.registryAccess().lookupOrThrow(Registries.ITEM).getOrThrow(Tags.Items.TOOLS_SHEAR)),
                    Ingredient.of(ClientRecipeManager.INSTANCE.registryAccess().lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.WOOL)),
                    new ItemStack(EPItems.CABLE_INSULATOR.get(), 18))
            ));

            //Add farmland special crafting recipes
            for(RecipeHolder<CraftingRecipe> craftingRecipe:ClientRecipeManager.INSTANCE.getRecipesForType(RecipeType.CRAFTING)) {
                if(!(craftingRecipe.value() instanceof FarmlandCraftingRecipe farmlandCraftingRecipe))
                    continue;

                ShapelessRecipe recipe = new ShapelessRecipe(new Recipe.CommonInfo(true),
                        new CraftingRecipe.CraftingBookInfo(CraftingBookCategory.MISC, ""), farmlandCraftingRecipe.getFarmland(),
                        NonNullList.of(null, new Ingredient[] {
                                Ingredient.of(ClientRecipeManager.INSTANCE.registryAccess().lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.HOES)),
                                farmlandCraftingRecipe.getDirt()
                        }));

                recipeList.add(new CraftingClientRecipe.Builder(craftingRecipe.id().identifier(), recipe).build());
            }

            ItemView.addWorkstation(BlastingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(BlastingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(BlastingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ELITE_POWERED_FURNACE_ITEM.get()));

            ItemView.addWorkstation(BurningClientRecipeType.INSTANCE, new ItemStack(EPBlocks.COAL_ENGINE_ITEM.get()));
            ItemView.addWorkstation(BurningClientRecipeType.INSTANCE, new ItemStack(EPItems.INVENTORY_COAL_ENGINE.get()));

            ItemView.addWorkstation(CraftingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.AUTO_CRAFTER_ITEM.get()));
            ItemView.addWorkstation(CraftingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ADVANCED_AUTO_CRAFTER_ITEM.get()));
            ItemView.addWorkstation(CraftingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ELITE_AUTO_CRAFTER_ITEM.get()));

            ItemView.addWorkstation(SmeltingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(SmeltingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(SmeltingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ELITE_POWERED_FURNACE_ITEM.get()));

            ItemView.addWorkstation(SmokingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(SmokingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ADVANCED_POWERED_FURNACE_ITEM.get()));
            ItemView.addWorkstation(SmokingClientRecipeType.INSTANCE, new ItemStack(EPBlocks.ELITE_POWERED_FURNACE_ITEM.get()));

            ItemView.addWorkstation(StonecutterClientRecipeTypeMixin.getInstance(), new ItemStack(EPBlocks.AUTO_STONECUTTER_ITEM.get()));
        });
    }
}
