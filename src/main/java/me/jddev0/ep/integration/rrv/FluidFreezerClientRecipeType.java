package me.jddev0.ep.integration.rrv;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class FluidFreezerClientRecipeType implements ReliableClientRecipeType {
    protected static final FluidFreezerClientRecipeType INSTANCE = new FluidFreezerClientRecipeType();

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.energizedpower.fluid_freezer");
    }

    @Override
    public int getDisplayWidth() {
        return 91;
    }

    @Override
    public int getDisplayHeight() {
        return 32;
    }

    @Override
    public @Nullable Identifier getGuiTexture() {
        return EPAPI.id("textures/gui/recipe/rrv/fluid_freezer.png");
    }

    @Override
    public Identifier getId() {
        return EPAPI.id("fluid_freezer");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(EPBlocks.FLUID_FREEZER_ITEM.get());
    }

    @Override
    public List<ItemStack> getCraftReferences() {
        return List.of(
                new ItemStack(EPBlocks.FLUID_FREEZER_ITEM.get())
        );
    }
}
