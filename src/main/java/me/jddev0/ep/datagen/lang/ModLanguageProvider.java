package me.jddev0.ep.datagen.lang;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.datagen.generators.ExtensionLanguageProvider;
import me.jddev0.ep.util.NumberUtils;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.util.HashMap;
import java.util.Map;

public class ModLanguageProvider extends ExtensionLanguageProvider {
    public static DataProvider.Factory<ModLanguageProvider> create(String locale) {
        return output -> new ModLanguageProvider(output, locale);
    }

    public static DataProvider.Factory<ModLanguageProvider> create(String locale, String sourceLangFilePath) {
        return output -> new ModLanguageProvider(output, locale, sourceLangFilePath);
    }

    public ModLanguageProvider(PackOutput output, String locale, String sourceLangFilePath) {
        super(output, EPAPI.MOD_ID, locale, sourceLangFilePath);
    }

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, EPAPI.MOD_ID, locale, "lang/" + locale + ".json");
    }

    @Override
    protected final void addExtendedTranslations() {
        Map<String, Integer> upgradeModules = new HashMap<>();
        {
            upgradeModules.put("speed", 8);
            upgradeModules.put("energizing_speed", 8);
            upgradeModules.put("energy_efficiency", 8);
            upgradeModules.put("energy_production", 8);
            upgradeModules.put("energy_capacity", 8);
            upgradeModules.put("duration", 6);
            upgradeModules.put("range", 3);
            upgradeModules.put("extraction_depth", 6);
            upgradeModules.put("extraction_range", 6);
            upgradeModules.put("moon_light", 5);
            upgradeModules.put("item_ejector", 8);
            upgradeModules.put("item_pulling", 8);
            upgradeModules.put("xp_extraction", 8);
        }

        upgradeModules.forEach((upgradeModuleType, count) -> {
            String itemTemplateString = templateTranslations.get("_template.item.energizedpower." +
                    upgradeModuleType + "_upgrade_module");
            String advancementTitleTemplateString = templateTranslations.get("_template.advancements.energizedpower." +
                    upgradeModuleType + "_upgrade_module.title");
            String advancementDescriptionTemplateString = templateTranslations.get("_template.advancements.energizedpower." +
                    upgradeModuleType + "_upgrade_module.description");
            for(int i = 0;i < count;i++) {
                int tier = i + 1;

                add("item.energizedpower." + upgradeModuleType + "_upgrade_module_" + tier,
                        String.format(itemTemplateString, NumberUtils.convertToRoman(tier)));
                add("advancements.energizedpower." + upgradeModuleType + "_upgrade_module_" + tier + ".title",
                        String.format(advancementTitleTemplateString, NumberUtils.convertToRoman(tier)));
                add("advancements.energizedpower." + upgradeModuleType + "_upgrade_module_" + tier + ".description",
                        String.format(advancementDescriptionTemplateString, NumberUtils.convertToRoman(tier)));
            }
        });

        String batteryTemplateString = templateTranslations.get("_template.item.energizedpower.battery");
        for(int i = 0;i < 10;i++) {
            int tier = i + 1;

            add("item.energizedpower.battery_" + tier, String.format(batteryTemplateString, NumberUtils.convertToRoman(tier)));
        }

        String solarPanelTemplateString = templateTranslations.get("_template.block.energizedpower.solar_panel");
        for(int i = 0;i < 7;i++) {
            int tier = i + 1;

            String value = String.format(solarPanelTemplateString, NumberUtils.convertToRoman(tier));
            add("block.energizedpower.solar_panel_" + tier, value);
            add("item.energizedpower.solar_panel_" + tier, value);
            add("container.energizedpower.solar_panel_" + tier, value);
        }

        for(String templateTranslation:templateTranslations.keySet()) {
            if(templateTranslation.startsWith("_template.epblock.")) {
                String keySuffix = templateTranslation.substring("_template.epblock.".length());
                String value = templateTranslations.get(templateTranslation);

                add("block.energizedpower." + keySuffix, value);
                add("item.energizedpower." + keySuffix, value);
            }else if(templateTranslation.startsWith("_template.epcontainer.")) {
                String keySuffix = templateTranslation.substring("_template.epcontainer.".length());
                String value = templateTranslations.get(templateTranslation);

                add("block.energizedpower." + keySuffix, value);
                add("item.energizedpower." + keySuffix, value);
                add("container.energizedpower." + keySuffix, value);
            }
        }
    }
}
