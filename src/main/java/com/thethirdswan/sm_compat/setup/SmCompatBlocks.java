package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.blocks.GroundcoverBlock;
import net.dries007.tfc.common.blocks.MoltenFluidBlock;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.registry.RegistrationHelpers;
import net.dries007.tfc.util.registry.RegistryRock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public class SmCompatBlocks {
    public static DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, SmCompat.MODID);

    public static Map<Rock, Map<MiOres, TFCBlocks.Id<Block>>> MI_GEMS;
    public static Map<Rock, Map<MiOres, Map<Ore.Grade, TFCBlocks.Id<Block>>>> MI_ORES;
    public static Map<MiOres, TFCBlocks.Id<Block>> MI_SMALL_ORES;
    public static Map<MiOres, TFCBlocks.Id<LiquidBlock>> MI_METAL_FLUIDS;

    static {
        MI_GEMS = Helpers.mapOf(Rock.class, rock ->
                Helpers.mapOf(MiOres.class, ore -> (!ore.isGraded()), ore ->
                        register(("ore/" + ore.name() + "/" + rock.name()), () -> ore.create(rock)))
        );
        MI_ORES = Helpers.mapOf(Rock.class, (rock) ->
                Helpers.mapOf(MiOres.class, MiOres::isGraded, (ore) ->
                        Helpers.mapOf(Ore.Grade.class, (grade) ->
                                register("ore/" + grade.name() + "_" + ore.name() + "/" + rock.name(), () -> ore.create(rock)))));
        MI_SMALL_ORES = Helpers.mapOf(MiOres.class, MiOres::isGraded, (type) -> register("ore/small_" + type.name(), () -> GroundcoverBlock.looseOre(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).strength(0.05F, 0.0F).sound(SoundType.NETHER_ORE).noCollission().pushReaction(PushReaction.DESTROY))));
        MI_METAL_FLUIDS = Helpers.mapOf(MiOres.class, MiOres::isGraded, (metal) -> registerNoItem("fluid/metal/" + metal.getMetalType(), () -> new MoltenFluidBlock((SmCompatFluids.MI_METALS.get(metal)).source(), BlockBehaviour.Properties.ofFullCopy(Blocks.LAVA).noLootTable())));
    }

    private static <T extends Block> TFCBlocks.Id<T> registerNoItem(String name, Supplier<T> blockSupplier) {
        return register(name, blockSupplier, null);
    }

    private static <T extends Block> TFCBlocks.Id<T> register(String name, Supplier<T> blockSupplier) {
        return register(name, blockSupplier, block -> new BlockItem(block, new Item.Properties()));
    }

    private static <T extends Block> TFCBlocks.Id<T> register(String name, Supplier<T> blockSupplier, @Nullable Function<T, ? extends BlockItem> blockItemFactory) {
        return new TFCBlocks.Id<>(RegistrationHelpers.registerBlock(BLOCKS, SmCompatItems.ITEMS, name, blockSupplier, blockItemFactory));
    }

    public enum MiOres {
        STIBNITE("antimony", Type.GRADED, Rarity.COMMON, 0xFFB8BCCF),
        BAUXITE("aluminum", Type.GRADED, Rarity.COMMON, 0xFFB6BEC0),
        GALENA("lead", Type.GRADED, Rarity.COMMON, 0xFF676E85),
        MONAZITE("monazite", Type.GEM, Rarity.COMMON, 0),
        WOLFRAMITE("tungsten", Type.GRADED, Rarity.RARE, 0xFF535975),
        PITCHBLENDE("uranium", Type.GRADED, Rarity.UNCOMMON, 0xFF2E2315);

        public final String metalType;
        public final Type type;
        public final Rarity rarity;
        public final int metalColor;

        MiOres(String metalType, Type type, Rarity rarity, int color) {
            this.metalType = metalType;
            this.type = type;
            this.rarity = rarity;
            this.metalColor = color;
        }

        public String getMetalType() {
            return metalType;
        }

        public boolean isGraded() {
            return type == Type.GRADED;
        }

        public Block create(RegistryRock rock) {
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(rock.category().hardness(6.5F), 10.0F).requiresCorrectToolForDrops();
            return new Block(properties);
        }

        public Rarity rarity() {
            return rarity;
        }

        public int color() {
            return metalColor;
        }

        public enum Type {
            GRADED,
            GEM
        }
    }
}
