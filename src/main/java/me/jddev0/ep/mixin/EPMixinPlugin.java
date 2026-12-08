package me.jddev0.ep.mixin;

import net.fabricmc.loader.api.FabricLoader;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;

public class EPMixinPlugin implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if(mixinClassName.contains("integration.rrv")) {
            return FabricLoader.getInstance().isModLoaded("rrv");
        }

        return true;
    }
}
