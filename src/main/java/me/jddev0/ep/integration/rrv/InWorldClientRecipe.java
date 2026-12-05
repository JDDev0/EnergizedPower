package me.jddev0.ep.integration.rrv;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

public class InWorldClientRecipe implements ReliableClientRecipe {
    private final Identifier id;
    private final SlotContent tool, block, output;

    public InWorldClientRecipe(InWorldRecipe recipe) {
        this.id = recipe.id;
        this.tool = SlotContent.of(recipe.tool);
        this.block = SlotContent.of(recipe.block);
        this.output = SlotContent.of(recipe.output);
    }

    @Override
    public ReliableClientRecipeType getType() {
        return InWorldClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public void addSlots(SlotPlacementDefinition slotDefinition) {
        slotDefinition.addItemSlot(4, 8).addContents(this.tool);
        slotDefinition.addItemSlot(22, 8).addContents(this.block);
        slotDefinition.addItemSlot(85, 8).addContents(this.output);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.tool, this.block);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.output);
    }

    record InWorldRecipe(Identifier id, Ingredient tool, Ingredient block, ItemStack output) {}
}
