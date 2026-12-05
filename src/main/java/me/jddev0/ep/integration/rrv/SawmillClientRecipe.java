package me.jddev0.ep.integration.rrv;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import me.jddev0.ep.recipe.SawmillRecipe;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;

public class SawmillClientRecipe implements ReliableClientRecipe {
    private final Identifier id;
    private final SlotContent input, output, secondaryOutput;

    public SawmillClientRecipe(RecipeHolder<SawmillRecipe> recipe) {
        this.id = recipe.id().identifier();
        this.input = SlotContent.of(recipe.value().getInput());
        this.output = SlotContent.of(recipe.value().getOutput());
        this.secondaryOutput = SlotContent.of(recipe.value().getSecondaryOutput());
    }

    @Override
    public ReliableClientRecipeType getType() {
        return SawmillClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public void addSlots(SlotPlacementDefinition slotDefinition) {
        slotDefinition.addItemSlot(4, 8).addContents(this.input);
        slotDefinition.addItemSlot(68, 8).addContents(this.output);
        slotDefinition.addItemSlot(95, 8).addContents(this.secondaryOutput);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.input);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.output, this.secondaryOutput);
    }
}
