package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Helpers;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

public class SmCompatItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SmCompat.MODID);

    public static Map<MiUniqueOres, Map<EarthOres, DeferredItem<Item>>> UNIQUE_MI_ORES;
    public static Map<MiExistingOres, Map<EarthOres, DeferredItem<Item>>> EXISTING_MI_ORES;
    public static Map<MiUniqueOres, Map<OreProcessingItems, DeferredItem<Item>>> UNIQUE_MI_ORE_PROCESSING;

    public static Map<Bronzes, Map<ItemTypes, DeferredItem<Item>>> BRONZE_ITEMS;
    public static DeferredItem<Item> BISMUTH_DUST = register("bismuth_dust");
    public static DeferredItem<Item> ZINC_DUST = register("zinc_dust");
    public static DeferredItem<Item> MONAZITE = register("ore/monazite");
    public static Map<SmCompatBlocks.MiOres, TFCItems.ItemId> FLUID_BUCKETS;

    static {
        BRONZE_ITEMS = Helpers.mapOf(Bronzes.class, (bronze) -> Helpers.mapOf(ItemTypes.class, (type) -> register(bronze.name().toLowerCase() + "_" + type.name().toLowerCase())));
        UNIQUE_MI_ORES = Helpers.mapOf(MiUniqueOres.class, (ore) -> Helpers.mapOf(EarthOres.class, (grade) -> register("ore/" + grade.name().toLowerCase() + "_" + ore.name().toLowerCase())));
        EXISTING_MI_ORES = Helpers.mapOf(MiExistingOres.class, (ore) -> Helpers.mapOf(EarthOres.class, (grade) -> register("ore/" + grade.name().toLowerCase() + "_" + ore.name().toLowerCase())));
        UNIQUE_MI_ORE_PROCESSING = Helpers.mapOf(MiUniqueOres.class, (ore) -> Helpers.mapOf(OreProcessingItems.class, (type) -> register(type.name().toLowerCase() + "/" + ore.name().toLowerCase())));
        FLUID_BUCKETS = Helpers.mapOf(SmCompatBlocks.MiOres.class, (SmCompatBlocks.MiOres::isGraded), (fluid) -> register("bucket/metal/" + fluid.getMetalType(), () -> new BucketItem(SmCompatFluids.MI_METALS.get(fluid).getSource(), (new Item.Properties()).craftRemainder(Items.BUCKET).stacksTo(1))));
    }

    public static DeferredItem<Item> register(String name) {
        return ITEMS.registerSimpleItem(name);
    }

    private static TFCItems.ItemId register(String name, Supplier<Item> item)
    {
        return new TFCItems.ItemId(ITEMS.register(name.toLowerCase(Locale.ROOT), item));
    }

    public enum Bronzes {
        BISMUTH_BRONZE,
        BLACK_BRONZE
    }

    public enum ItemTypes {
        BOLT,
        RING,
        BLADE,
        ROTOR,
        CURVED_PLATE,
        DUST,
        TINY_DUST,
        DRILL_HEAD,
        DRILL
    }

    public enum MiUniqueOres {
        WOLFRAMITE("tungsten"),
        STIBNITE("antimony");
        final String metal;

        MiUniqueOres(String metal) {
            this.metal = metal;
        }

        public String getMetal() {
            return metal;
        }
    }

    public enum MiExistingOres {
        BAUXITE,
        GALENA,
        PITCHBLENDE
    }

    public enum EarthOres {
        POOR,
        NORMAL,
        RICH
    }

    public enum OreProcessingItems {
        ROCKY_CHUNKS,
        CHUNKS,
        DIRTY_DUST,
        POWDER,
        DIRTY_PILE,
        PELLET,
        BRIQUET
    }
}
