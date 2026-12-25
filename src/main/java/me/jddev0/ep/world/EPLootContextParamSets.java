package me.jddev0.ep.world;

import me.jddev0.ep.api.EPAPI;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.NeoForgeLootContextParams;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;

public final class EPLootContextParamSets {
    private EPLootContextParamSets() {}

    public static final DeferredRegister<ContextKeySet> CONTEXT_KEY_SETS = DeferredRegister.create(Registries.CONTEXT_KEY_SET, EPAPI.MOD_ID);

    private static DeferredHolder<ContextKeySet, ContextKeySet> registerContextKeySet(String name, Consumer<ContextKeySet.Builder> consumer) {
        return CONTEXT_KEY_SETS.register(name, () -> {
            ContextKeySet.Builder builder = new ContextKeySet.Builder();
            consumer.accept(builder);

            return builder.build();
        });
    }

    public static final DeferredHolder<ContextKeySet, ContextKeySet> TOOL_USAGE = registerContextKeySet(
        "tool_usage",
        builder -> builder.required(LootContextParams.TOOL).
                optional(NeoForgeLootContextParams.QUERIED_STACK)
    );

    public static void register(IEventBus modEventBus) {
        CONTEXT_KEY_SETS.register(modEventBus);
    }
}
