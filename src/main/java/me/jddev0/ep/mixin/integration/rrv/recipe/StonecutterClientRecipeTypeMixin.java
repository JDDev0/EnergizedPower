package me.jddev0.ep.mixin.integration.rrv.recipe;

import cc.cassian.rrv.common.builtin.stonecutting.StonecutterClientRecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(StonecutterClientRecipeType.class)
public interface StonecutterClientRecipeTypeMixin {
	@Accessor("INSTANCE")
	static StonecutterClientRecipeType getInstance() {
		throw new AssertionError();
	}
}
