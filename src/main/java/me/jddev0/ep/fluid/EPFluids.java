package me.jddev0.ep.fluid;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import me.jddev0.ep.item.EPItems;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import java.util.function.Function;

public final class EPFluids {
    private EPFluids() {}

    private static final ResourceKey<Item> DIRTY_WATER_BUCKET_ITEM_ID = ResourceKey.create(Registries.ITEM, EPAPI.id("dirty_water_bucket"));

    public static final FlowingFluid DIRTY_WATER = registerFluid("dirty_water", new DirtyWaterFluid(Fluid.Properties.of().
            bucketItem(DIRTY_WATER_BUCKET_ITEM_ID).
            soundEvent(SoundEvents.BUCKET_FILL).
            dripParticle(ParticleTypes.DRIPPING_WATER).
            explosionResistance(100.f).
            drag(.75f).
            fallDistanceMultiplier(0.f)));
    public static final LiquidBlock DIRTY_WATER_BLOCK = createBlock("dirty_water",
            props -> new DirtyWaterFluidBlock(DIRTY_WATER, props), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER));
    public static final BucketItem DIRTY_WATER_BUCKET_ITEM = createItem("dirty_water_bucket",
            DIRTY_WATER, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1));

    private static final ResourceKey<Item> LIQUID_XP_BUCKET_ITEM_ID = ResourceKey.create(Registries.ITEM, EPAPI.id("liquid_xp_bucket"));

    public static final FlowingFluid LIQUID_XP = registerFluid("liquid_xp", new LiquidXPFluid(Fluid.Properties.of().
            bucketItem(LIQUID_XP_BUCKET_ITEM_ID).
            soundEvent(SoundEvents.BUCKET_FILL).
            explosionResistance(100.f).
            drag(.5f).
            fallDistanceMultiplier(.5f)));
    public static final LiquidBlock LIQUID_XP_BLOCK = createBlock("liquid_xp",
            props -> new LiquidXPFluidBlock(LIQUID_XP, props), BlockBehaviour.Properties.ofFullCopy(Blocks.LAVA).lightLevel(state -> 10));
    public static final BucketItem LIQUID_XP_BUCKET_ITEM = createItem("liquid_xp_bucket",
            LIQUID_XP, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1));

    private static <T extends Fluid> T registerFluid(String name, T fluid) {
        return Registry.register(BuiltInRegistries.FLUID, EPAPI.id(name), fluid);
    }

    private static <T extends Block> T createBlock(String name, Function<BlockBehaviour.Properties, T> factory,
                                                   BlockBehaviour.Properties props) {
        return EPBlocks.registerBlock(name, factory, props);
    }

    public static BucketItem createItem(String name, Fluid fluid, Item.Properties props) {
        return EPItems.registerItem(name, p -> new BucketItem(fluid, p), props);
    }

    public static void register() {

    }
}
