package com.thethirdswan.sm_compat.setup;

import aztech.modern_industrialization.MIItem;
import aztech.modern_industrialization.MITags;
import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import tfcorewashing.init.TfcorewashingModItems;

import java.util.concurrent.CompletableFuture;

import static com.thethirdswan.sm_compat.setup.SmCompatItems.BRONZE_ITEMS;
import static com.thethirdswan.sm_compat.setup.SmCompatItems.UNIQUE_MI_ORES;

public class SmCompatItemTags extends ItemTagsProvider {
    public SmCompatItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags) {
        super(output, lookupProvider, blockTags);
    }
    public static TagKey<Item> BLACK_BRONZE_DUSTS = createUniversal("dusts/black_bronze");
    public static TagKey<Item> BISMUTH_BRONZE_DUSTS = createUniversal("dusts/bismuth_bronze");
    public static TagKey<Item> BISMUTH_DUSTS = createUniversal("dusts/bismuth");
    public static TagKey<Item> ZINC_DUSTS = createUniversal("dusts/zinc");
    public static TagKey<Item> BLACK_BRONZE_TINY_DUSTS = createUniversal("tiny_dusts/black_bronze");
    public static TagKey<Item> BISMUTH_BRONZE_TINY_DUSTS = createUniversal("tiny_dusts/bismuth_bronze");
    public static TagKey<Item> CLEAN_DUSTS = createUniversal("ores/clean_dusts");
    public static TagKey<Item> CHUNKS = createUniversal("ores/chunks");
    public static TagKey<Item> ROCKY_CHUNKS = createUniversal("ores/rocky_chunks");
    public static TagKey<Item> DIRTY_DUSTS = createUniversal("ores/dirty_dusts");
    public static TagKey<Item> METAL_PELLET = createUniversal("metal/pellet");
    public static TagKey<Item> METAL_BRIQUET = createUniversal("metal/briquet");

    public static TagKey<Item> ANY_BRONZE_SHEET = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("tfc", "sheets/any_bronze"));

    public static TagKey<Item> COPPER_BEARING_POWDER = create("powder/copper_bearing");
    public static TagKey<Item> COPPER_BEARING_PELLET = create("pellet/copper_bearing");
    public static TagKey<Item> COPPER_BEARING_BRIQUET = create("briquet/copper_bearing");
    public static TagKey<Item> ANY_BRONZE_DRILLS = create("any_bronze_drills");

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BISMUTH_BRONZE_DUSTS).add(BRONZE_ITEMS.get(SmCompatItems.Bronzes.BISMUTH_BRONZE).get(SmCompatItems.ItemTypes.DUST).get());
        tag(BLACK_BRONZE_DUSTS).add(BRONZE_ITEMS.get(SmCompatItems.Bronzes.BLACK_BRONZE).get(SmCompatItems.ItemTypes.DUST).get());
        tag(BISMUTH_DUSTS).add(SmCompatItems.BISMUTH_DUST.get());
        tag(ZINC_DUSTS).add(SmCompatItems.ZINC_DUST.get());

        tag(BISMUTH_BRONZE_TINY_DUSTS).add(BRONZE_ITEMS.get(SmCompatItems.Bronzes.BISMUTH_BRONZE).get(SmCompatItems.ItemTypes.TINY_DUST).get());
        tag(BLACK_BRONZE_TINY_DUSTS).add(BRONZE_ITEMS.get(SmCompatItems.Bronzes.BLACK_BRONZE).get(SmCompatItems.ItemTypes.TINY_DUST).get());

        tag(COPPER_BEARING_POWDER).add(TfcorewashingModItems.COPPER_POWDER.get(), TFCItems.ORE_POWDERS.get(Ore.MALACHITE).get(), TfcorewashingModItems.TETRAHEDRITE_POWDER.get());
        tag(COPPER_BEARING_PELLET).add(TfcorewashingModItems.PELLET_COPPER.get(), TfcorewashingModItems.PELLET_MALACHITE.get(), TfcorewashingModItems.PELLET_TETRAHEDRITE.get());
        tag(COPPER_BEARING_BRIQUET).add(TfcorewashingModItems.BRIQUET_COPPER.get(), TfcorewashingModItems.BRIQUET_MALACHITE.get(), TfcorewashingModItems.BRIQUET_TETRAHEDRITE.get());

        UNIQUE_MI_ORES.values().forEach(itemMap -> itemMap.values().forEach(item -> {
            tag(TFCTags.Items.METAL_ORES).add(item.get());
            tag(TFCTags.Items.ORE_PIECES).add(item.get());
        }));

        SmCompatItems.EXISTING_MI_ORES.values().forEach(itemMap -> itemMap.values().forEach(item -> {
            tag(TFCTags.Items.METAL_ORES).add(item.get());
            tag(TFCTags.Items.ORE_PIECES).add(item.get());
        }));

        SmCompatItems.UNIQUE_MI_ORE_PROCESSING.forEach((oreType, itemMap) -> itemMap.forEach((itemType, item) -> {
            if (itemType == SmCompatItems.OreProcessingItems.PELLET) {
                tag(METAL_PELLET).add(item.get());
            }
            if (itemType == SmCompatItems.OreProcessingItems.BRIQUET) {
                tag(METAL_BRIQUET).add(item.get());
            }
            if (itemType == SmCompatItems.OreProcessingItems.POWDER) {
                tag(CLEAN_DUSTS).add(item.get());
                tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ores/clean_dusts/" + oreType.getMetal()))).add(item.get());
            }
            if (itemType == SmCompatItems.OreProcessingItems.CHUNKS) {
                tag(CHUNKS).add(item.get());
                tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ores/chunks/" + oreType.getMetal()))).add(item.get());
            }
            if (itemType == SmCompatItems.OreProcessingItems.ROCKY_CHUNKS) {
                tag(ROCKY_CHUNKS).add(item.get());
            }
            if (itemType == SmCompatItems.OreProcessingItems.DIRTY_DUST) {
                tag(DIRTY_DUSTS).add(item.get());
            }
        }));

        tag(ANY_BRONZE_SHEET).add(
                TFCItems.METAL_ITEMS.get(Metal.BRONZE).get(Metal.ItemType.SHEET).get(),
                TFCItems.METAL_ITEMS.get(Metal.BISMUTH_BRONZE).get(Metal.ItemType.SHEET).get(),
                TFCItems.METAL_ITEMS.get(Metal.BLACK_BRONZE).get(Metal.ItemType.SHEET).get()
        );

        tag(ANY_BRONZE_DRILLS).add(
                BRONZE_ITEMS.get(SmCompatItems.Bronzes.BLACK_BRONZE).get(SmCompatItems.ItemTypes.DRILL).get(),
                BRONZE_ITEMS.get(SmCompatItems.Bronzes.BISMUTH_BRONZE).get(SmCompatItems.ItemTypes.DRILL).get(),
                BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "bronze_drill"))
        );
    }

    public static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, name));
    }

    public static TagKey<Item> createUniversal(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", name));
    }
}
