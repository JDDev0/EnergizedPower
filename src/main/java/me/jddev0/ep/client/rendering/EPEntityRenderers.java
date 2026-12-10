package me.jddev0.ep.client.rendering;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.entity.renderer.ItemConveyorBeltBlockEntityRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MinecartRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class EPEntityRenderers {
    private EPEntityRenderers() {}

    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS =
            DependentDeferredRegister.create(ClientRegistries.ENTITY_RENDERER, EPAPI.MOD_ID);

    private static <T extends Entity> DeferredHolder<EntityRendererProvider<?>,
            EntityRendererProvider<T>> registerEntityRenderer(String name, EntityRendererProvider<T> renderer) {
        return ENTITY_RENDERERS.register(name, () -> renderer);
    }

    public static final Supplier<?> BATTERY_BOX_MINECART_RENDERER = registerEntityRenderer("battery_box_minecart",
            entity -> new MinecartRenderer(entity, new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath("minecraft", "chest_minecart"), "main")));

    public static final Supplier<?> ADVANCED_BATTERY_BOX_MINECART_RENDERER = registerEntityRenderer("advanced_battery_box_minecart",
            entity -> new MinecartRenderer(entity, new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath("minecraft", "chest_minecart"), "main")));

    public static final Supplier<?> ELITE_BATTERY_BOX_MINECART_RENDERER = registerEntityRenderer("elite_battery_box_minecart",
            entity -> new MinecartRenderer(entity, new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath("minecraft", "chest_minecart"), "main")));

    public static void register(IEventBus modEventBus) {
        ENTITY_RENDERERS.register(modEventBus);
    }
}
