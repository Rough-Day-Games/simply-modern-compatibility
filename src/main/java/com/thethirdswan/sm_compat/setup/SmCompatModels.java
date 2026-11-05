package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class SmCompatModels extends ItemModelProvider {
    public SmCompatModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SmCompat.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(SmCompatItems.MONAZITE.get());
        basicItem(SmCompatItems.BISMUTH_DUST.get());
        basicItem(SmCompatItems.ZINC_DUST.get());

        SmCompatItems.BRONZE_ITEMS.forEach((bronze, itemMap) -> itemMap.forEach((itemType, item) -> withExistingParent(item.getRegisteredName(), ResourceLocation.parse("item/generated")).texture("layer0", ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, "item/" + item.getId().getPath()))));
        SmCompatItems.UNIQUE_MI_ORE_PROCESSING.forEach((oreType, itemMap) -> itemMap.forEach((itemType, item) -> {
            withExistingParent(item.getRegisteredName(), ResourceLocation.parse("item/generated")).texture("layer0", ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, "item/" + itemType.name().toLowerCase() + "/" + oreType.name().toLowerCase()));
        }));
    }
}
