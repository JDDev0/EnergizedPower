package me.jddev0.ep.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.jddev0.ep.api.EPAPI;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public class HeatGeneratorRecipe implements EnergizedPowerBaseRecipe<RecipeInput> {
    private final FluidIngredient input;
    private final boolean sourceFluid;
    private final long energyProduction;

    public HeatGeneratorRecipe(FluidIngredient input, boolean sourceFluid, long energyProduction) {
        this.input = input;
        this.sourceFluid = sourceFluid;
        this.energyProduction = energyProduction;
    }

    public FluidIngredient getInput() {
        return input;
    }

    public boolean isSourceFluid() {
        return sourceFluid;
    }

    public long getEnergyProduction() {
        return energyProduction;
    }

    @Override
    public boolean matches(RecipeInput container, Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(RecipeInput container) {
        return ItemStack.EMPTY;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return EPRecipes.HEAT_GENERATOR_CATEGORY;
    }

    @Override
    public RecipeSerializer<? extends Recipe<RecipeInput>> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<? extends Recipe<RecipeInput>> getType() {
        return Type.INSTANCE;
    }

    @Override
    public List<Ingredient> getIngredients() {
        return List.of();
    }

    @Override
    public boolean isIngredient(ItemStack itemStack) {
        return false;
    }

    @Override
    public boolean isResult(ItemStack itemStack) {
        return false;
    }

    public static final class Type implements RecipeType<HeatGeneratorRecipe> {
        private Type() {}

        public static final Type INSTANCE = new Type();
        public static final String ID = "heat_generator";
    }

    public static final class Serializer {
        private Serializer() {}

        private static final MapCodec<HeatGeneratorRecipe> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
            return instance.group(FluidIngredient.CODEC.fieldOf("ingredient").forGetter((recipe) -> {
                return recipe.input;
            }), Codec.BOOL.fieldOf("sourceFluid").forGetter((recipe) -> {
                return recipe.sourceFluid;
            }), Codec.LONG.fieldOf("energy").forGetter((recipe) -> {
                return recipe.energyProduction;
            })).apply(instance, (input, sourceFluid, energy) -> {
                return new HeatGeneratorRecipe(input, sourceFluid, energy);
            });
        });

        private static final StreamCodec<RegistryFriendlyByteBuf, HeatGeneratorRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::write, Serializer::read);

        public static final RecipeSerializer<HeatGeneratorRecipe> INSTANCE = new RecipeSerializer<>(CODEC, STREAM_CODEC);
        public static final Identifier ID = EPAPI.id("heat_generator");

        private static HeatGeneratorRecipe read(RegistryFriendlyByteBuf buffer) {
            FluidIngredient input = FluidIngredient.STREAM_CODEC.decode(buffer);
            boolean sourceFluid = buffer.readBoolean();
            long energyProduction = buffer.readLong();

            return new HeatGeneratorRecipe(input, sourceFluid, energyProduction);
        }

        private static void write(RegistryFriendlyByteBuf buffer, HeatGeneratorRecipe recipe) {
            FluidIngredient.STREAM_CODEC.encode(buffer, recipe.input);
            buffer.writeBoolean(recipe.sourceFluid);
            buffer.writeLong(recipe.energyProduction);
        }
    }
}
