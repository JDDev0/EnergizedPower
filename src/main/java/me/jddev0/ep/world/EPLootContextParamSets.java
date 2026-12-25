package me.jddev0.ep.world;

import me.jddev0.ep.api.EPAPI;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.function.Consumer;

public final class EPLootContextParamSets {
    private EPLootContextParamSets() {}

    private static ContextKeySet registerContextKeySet(String name, Consumer<ContextKeySet.Builder> consumer) {
        ContextKeySet.Builder builder = new ContextKeySet.Builder();
        consumer.accept(builder);

        return Registry.register(BuiltInRegistries.CONTEXT_KEY_SET, EPAPI.id(name), builder.build());
    }

    public static final ContextKeySet TOOL_USAGE = registerContextKeySet(
        "tool_usage",
        builder -> builder.required(LootContextParams.TOOL)
    );

    public static void register() {

    }
}
