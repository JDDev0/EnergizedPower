package me.jddev0.ep.villager;

import com.google.common.collect.ImmutableSet;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.block.EPBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;

public class EPPoiTypes {
    private EPPoiTypes() {}

    public static final ResourceKey<PoiType> ELECTRICIAN_KEY = poiKey("electrician");

    public static final Holder<PoiType> ELECTRICIAN = registerPOI(ELECTRICIAN_KEY, EPBlocks.BASIC_MACHINE_FRAME);

    private static Holder<PoiType> registerPOI(ResourceKey<PoiType> poiTypeKey, Block block) {
        return PoiTypes.register(poiTypeKey, ImmutableSet.copyOf(block.getStateDefinition().getPossibleStates()),
                1, 1);
    }

    private static ResourceKey<PoiType> poiKey(String name) {
        return ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, EPAPI.id(name));
    }

    public static void register() {}
}
