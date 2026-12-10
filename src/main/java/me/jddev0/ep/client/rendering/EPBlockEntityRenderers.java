package me.jddev0.ep.client.rendering;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.entity.renderer.FluidTankBlockEntityRenderer;
import me.jddev0.ep.block.entity.renderer.ItemConveyorBeltBlockEntityRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class EPBlockEntityRenderers {
    private EPBlockEntityRenderers() {}

    public static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, EPAPI.MOD_ID);

    private static <T extends BlockEntity, S extends BlockEntityRenderState> DeferredHolder<BlockEntityRendererProvider<?, ?>,
            BlockEntityRendererProvider<T, S>> registerBlockEntityRenderer(String name, BlockEntityRendererProvider<T, S> renderer) {
        return BLOCK_ENTITY_RENDERERS.register(name, () -> renderer);
    }

    public static final Supplier<?> BASIC_ITEM_CONVEYOR_BELT_ENTITY_RENDERER = registerBlockEntityRenderer("item_conveyor_belt",
            ItemConveyorBeltBlockEntityRenderer::new);
    public static final Supplier<?> FAST_ITEM_CONVEYOR_BELT_ENTITY_RENDERER = registerBlockEntityRenderer("fast_item_conveyor_belt",
            ItemConveyorBeltBlockEntityRenderer::new);
    public static final Supplier<?> EXPRESS_ITEM_CONVEYOR_BELT_ENTITY_RENDERER = registerBlockEntityRenderer("express_item_conveyor_belt",
            ItemConveyorBeltBlockEntityRenderer::new);
    public static final Supplier<?> TURBO_ITEM_CONVEYOR_BELT_ENTITY_RENDERER = registerBlockEntityRenderer("turbo_item_conveyor_belt",
            ItemConveyorBeltBlockEntityRenderer::new);

    public static final Supplier<?> FLUID_TANK_SMALL_ENTITY_RENDERER = registerBlockEntityRenderer("fluid_tank_small",
            FluidTankBlockEntityRenderer::new);
    public static final Supplier<?> FLUID_TANK_MEDIUM_ENTITY_RENDERER = registerBlockEntityRenderer("fluid_tank_medium",
            FluidTankBlockEntityRenderer::new);
    public static final Supplier<?> FLUID_TANK_LARGE_ENTITY_RENDERER = registerBlockEntityRenderer("fluid_tank_large",
            FluidTankBlockEntityRenderer::new);

    public static final Supplier<?> CREATIVE_FLUID_TANK_ENTITY_RENDERER = registerBlockEntityRenderer("creative_fluid_tank",
            FluidTankBlockEntityRenderer::new);

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITY_RENDERERS.register(modEventBus);
    }
}
