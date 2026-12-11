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
import net.minecraft.data.DataGenerator;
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
        DataGenerator.PackGenerator generator = event.getGenerator().getPackGenerator(true, "");

        generator.addProvider(ModModelProvider::new);
        event.addProvider(ModBookPageContentProvider::new);

        //Languages with separate localization
        generator.addProvider(output -> new ModLanguageProvider(output, "de_de"));
        generator.addProvider(output -> new ModLanguageProvider(output, "en_us"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_es"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_mx"));
        generator.addProvider(output -> new ModLanguageProvider(output, "it_it"));
        generator.addProvider(output -> new ModLanguageProvider(output, "ja_jp"));
        generator.addProvider(output -> new ModLanguageProvider(output, "pt_br"));
        generator.addProvider(output -> new ModLanguageProvider(output, "ru_ru"));
        generator.addProvider(output -> new ModLanguageProvider(output, "tr_tr"));
        generator.addProvider(output -> new ModLanguageProvider(output, "zh_cn"));

        //Languages with copied translations
        generator.addProvider(output -> new ModLanguageProvider(output, "de_at", "lang/de_de.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "de_ch", "lang/de_de.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_ar", "lang/es_mx.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_cl", "lang/es_mx.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_ec", "lang/es_mx.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_uy", "lang/es_mx.json"));
        generator.addProvider(output -> new ModLanguageProvider(output, "es_ve", "lang/es_mx.json"));

        event.addProvider(ModBlockTagProvider::new);
        event.addProvider(ModItemTagProvider::new);
        event.addProvider(ModFluidTagProvider::new);
        event.addProvider(ModPoiTypeTagProvider::new);
        event.addProvider(ModBiomeTagProvider::new);
        event.addProvider(ModPaintingVariantTagProvider::new);
        event.addProvider(ModVillagerTradeTagProvider::new);
        event.addProvider(ModSoilTypeTagProvider::new);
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
