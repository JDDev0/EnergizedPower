package me.jddev0.ep.client.item.property;

import com.mojang.serialization.MapCodec;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.client.item.property.bool.ActiveProperty;
import me.jddev0.ep.client.item.property.bool.WorkingProperty;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class EPConditionalItemModelProperties {
    private EPConditionalItemModelProperties() {}

    public static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_MODEL_PROPERTIES =
            DependentDeferredRegister.create(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, EPAPI.MOD_ID);

    private static DeferredHolder<MapCodec<? extends ConditionalItemModelProperty>,
            MapCodec<? extends ConditionalItemModelProperty>> registerConditionalItemModelProperty(String name, MapCodec<? extends ConditionalItemModelProperty> codec) {
        return CONDITIONAL_ITEM_MODEL_PROPERTIES.register(name, () -> codec);
    }

    public static final Supplier<?> ACTIVE_PROPERTY = registerConditionalItemModelProperty("active", ActiveProperty.CODEC);
    public static final Supplier<?> WORKING_PROPERTY = registerConditionalItemModelProperty("working", WorkingProperty.CODEC);

    public static void register(IEventBus modEventBus) {
        CONDITIONAL_ITEM_MODEL_PROPERTIES.register(modEventBus);
    }
}
