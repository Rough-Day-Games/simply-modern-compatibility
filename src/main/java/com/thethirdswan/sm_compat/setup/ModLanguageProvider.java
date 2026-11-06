package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static com.thethirdswan.sm_compat.setup.SmCompatItems.*;

public class ModLanguageProvider extends LanguageProvider {
    final Pattern pattern = Pattern.compile("^[A-Za-z]+");

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, SmCompat.MODID, locale);
    }

    public static String paragraphNormalizer(String text, boolean isUppercase) {
        List<String> words = Arrays.asList(text.split("_"));
        List<String> normalizedWords = new java.util.ArrayList<>(List.of());
        String normalized;
        words.forEach(word -> {
            if (isUppercase) {
                word = word.charAt(0) + word.substring(1).toLowerCase();
            } else {
                word = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            }
            normalizedWords.add(word);
        });
        normalized = String.join(" ", normalizedWords);
        return normalized;
    }

    public static String textNormalizer(String word) {
        return word.charAt(0) + word.substring(1).toLowerCase();
    }

    @Override
    protected void addTranslations() {
        BRONZE_ITEMS.forEach((key, itemMap) -> itemMap.values().forEach(item -> add(item.get(), paragraphNormalizer(item.getId().getPath(), false))));
        UNIQUE_MI_ORES.forEach((key, itemMap) -> itemMap.forEach((grade, item) -> add(item.get(), textNormalizer(grade.name()) + " " + textNormalizer(key.name()))));
        EXISTING_MI_ORES.forEach((key, itemMap) -> itemMap.forEach((grade, item) -> add(item.get(), textNormalizer(grade.name()) + " " + textNormalizer(key.name()))));
        UNIQUE_MI_ORE_PROCESSING.forEach((key, itemMap) -> itemMap.forEach((type, item) -> add(item.get(), textNormalizer(key.name()) + " " + paragraphNormalizer(type.name(), true))));

        SmCompatBlocks.MI_ORES.forEach((rockType, oreMap) -> oreMap.forEach((oreType, gradeMap) -> gradeMap.forEach((grade, blockMap) -> {
            add(blockMap.get(), textNormalizer(grade.name()) + " " + textNormalizer(rockType.name()) + " " + textNormalizer(oreType.name()));
            add(blockMap.get().getName().getString() + ".prospected", textNormalizer(oreType.name()));
        })));
        SmCompatBlocks.MI_GEMS.forEach((rockType, oreMap) -> oreMap.forEach((oreType, blockMap) -> {
            add(blockMap.get(), textNormalizer(rockType.name()) + " " + textNormalizer(oreType.name()));
            add(blockMap.get().getName().getString() + ".prospected", textNormalizer(oreType.name()));
        }));
        SmCompatBlocks.MI_SMALL_ORES.forEach((oreType, block) -> add(block.get(), "Small " + textNormalizer(oreType.name())));

        add(SmCompatItems.BISMUTH_DUST.get(), "Bismuth Dust");
        add(SmCompatItems.ZINC_DUST.get(), "Zinc Dust");
        add(SmCompatItems.MONAZITE.get(), "Monazite");
        add("itemGroup.sm_compat", "Simply Modern Compatibility Items");
        add("itemGroup.sm_compat.blocks", "Simply Modern Compatibility Blocks");

        add("item.sm_compat.sluice.dirty_dust", "§6Use sluices to cleanse dirty dusts.");
        add("item.sm_compat.sluice.rocky_chunk", "§6Use sluices to wash rocky chunks.");

        add("block.sm_compat.fluid.metal.tungsten", "Molten Tungsten");
        add("fluid.sm_compat.metal.tungsten", "Tungsten");
        add("item.sm_compat.bucket.metal.tungsten", "Molten Tungsten Bucket");
        add("block.sm_compat.fluid.metal.uranium", "Molten Uranium");
        add("fluid.sm_compat.metal.uranium", "Uranium");
        add("item.sm_compat.bucket.metal.uranium", "Molten Uranium Bucket");
        add("block.sm_compat.fluid.metal.aluminum", "Molten Aluminum");
        add("fluid.sm_compat.metal.aluminum", "Aluminum");
        add("item.sm_compat.bucket.metal.aluminum", "Molten Aluminum Bucket");
        add("block.sm_compat.fluid.metal.lead", "Molten Lead");
        add("fluid.sm_compat.metal.lead", "Lead");
        add("item.sm_compat.bucket.metal.lead", "Molten Lead Bucket");
        add("block.sm_compat.fluid.metal.antimony", "Molten Antimony");
        add("fluid.sm_compat.metal.antimony", "Antimony");
        add("item.sm_compat.bucket.metal.antimony", "Molten Antimony Bucket");
    }
}
