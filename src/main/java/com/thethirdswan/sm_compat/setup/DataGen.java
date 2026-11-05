package com.thethirdswan.sm_compat.setup;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public class DataGen {
    @SubscribeEvent
    public static void GatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> future = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        SmCompatBlockTags blockTags = new SmCompatBlockTags(output, future, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new SmCompatRecipeProvider(output, future));
        generator.addProvider(event.includeServer(), new SmCompatItemTags(output, future, blockTags.contentsGetter()));
        generator.addProvider(event.includeServer(), new SmCompatBlockTags.SmCompatFluidTags(output, future, existingFileHelper));

        generator.addProvider(event.includeClient(), new SmCompatModels(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output, "en_us"));
    }
}
