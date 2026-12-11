package me.jddev0.ep.datagen;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.datagen.advancement.ModAdvancedAdvancements;
import me.jddev0.ep.datagen.advancement.ModBasicsAdvancements;
import me.jddev0.ep.datagen.advancement.ModEliteAdvancements;
import me.jddev0.ep.datagen.lang.ModLanguageProvider;
import me.jddev0.ep.datagen.loot.ModBlockLootTables;
import me.jddev0.ep.datagen.recipe.ModRecipeGenerator;
import me.jddev0.ep.paintings.EPPaintingVariants;
import me.jddev0.ep.registry.EPRegistries;
import me.jddev0.ep.soil.EPSoilTypes;
import me.jddev0.ep.villager.EPTradeSets;
import me.jddev0.ep.villager.EPVillagerTrades;
import me.jddev0.ep.world.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber(modid = EPAPI.MOD_ID)
public class EnergizedPowerDataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        //Dummy rename to better match Fabric
        GatherDataEvent.Client pack = event;

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBookPageContentProvider::new);

        pack.addProvider(ModLanguageProvider.create("de_de"));
        pack.addProvider(ModLanguageProvider.create("en_us"));
        pack.addProvider(ModLanguageProvider.create("es_es"));
        pack.addProvider(ModLanguageProvider.create("es_mx"));
        pack.addProvider(ModLanguageProvider.create("it_it"));
        pack.addProvider(ModLanguageProvider.create("ja_jp"));
        pack.addProvider(ModLanguageProvider.create("pt_br"));
        pack.addProvider(ModLanguageProvider.create("ru_ru"));
        pack.addProvider(ModLanguageProvider.create("tr_tr"));
        pack.addProvider(ModLanguageProvider.create("zh_cn"));

        //Languages with copied translations
        pack.addProvider(ModLanguageProvider.create("de_at", "lang/de_de.json"));
        pack.addProvider(ModLanguageProvider.create("de_ch", "lang/de_de.json"));
        pack.addProvider(ModLanguageProvider.create("es_ar", "lang/es_mx.json"));
        pack.addProvider(ModLanguageProvider.create("es_cl", "lang/es_mx.json"));
        pack.addProvider(ModLanguageProvider.create("es_ec", "lang/es_mx.json"));
        pack.addProvider(ModLanguageProvider.create("es_uy", "lang/es_mx.json"));
        pack.addProvider(ModLanguageProvider.create("es_ve", "lang/es_mx.json"));

        pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider(ModItemTagProvider::new);
        pack.addProvider(ModFluidTagProvider::new);
        pack.addProvider(ModPoiTypeTagProvider::new);
        pack.addProvider(ModBiomeTagProvider::new);
        pack.addProvider(ModPaintingVariantTagProvider::new);
        pack.addProvider(ModVillagerTradeTagProvider::new);
        pack.addProvider(ModSoilTypeTagProvider::new);
    }

    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK));

        event.advancement(ModBasicsAdvancements::new);
        event.advancement(ModAdvancedAdvancements::new);
        event.advancement(ModEliteAdvancements::new);

        event.recipe(ModRecipeGenerator::new);

        event.add(Registries.FEATURE, ModConfiguredFeatures::bootstrap);
        event.add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap);
        event.add(Registries.TEMPLATE_POOL, ModTemplatePools::bootstrap);
        event.add(Registries.STRUCTURE, ModStructures::bootstrap);
        event.add(Registries.STRUCTURE_SET, ModStructureSets::bootstrap);
        event.add(Registries.PAINTING_VARIANT, EPPaintingVariants::bootstrap);
        event.add(Registries.VILLAGER_TRADE, EPVillagerTrades::bootstrap);
        event.add(Registries.TRADE_SET, EPTradeSets::bootstrap);
        event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap);
        event.add(EPRegistries.SOIL_TYPE, EPSoilTypes::bootstrap);
    }
}
