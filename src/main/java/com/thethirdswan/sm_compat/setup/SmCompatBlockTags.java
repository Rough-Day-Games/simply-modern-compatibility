package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static com.thethirdswan.sm_compat.setup.SmCompatBlocks.MI_GEMS;
import static com.thethirdswan.sm_compat.setup.SmCompatBlocks.MI_ORES;

public class SmCompatBlockTags extends BlockTagsProvider {
    public SmCompatBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SmCompat.MODID, existingFileHelper);
    }

    public static TagKey<Block> ORES = createUniversal("ores");

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        MI_ORES.forEach((rockType, oreMap) -> oreMap.forEach((oreType, gradeMap) -> gradeMap.forEach((grade, block) -> {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block.get());
            tag(TFCTags.Blocks.PROSPECTABLE).add(block.get());
            tag(TFCTags.Blocks.CAN_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.CAN_START_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.CAN_TRIGGER_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.POWDERKEG_CAN_BREAK).add(block.get());
            tag(TFCTags.Blocks.MONSTER_SPAWNS_ON).add(block.get());

            tag(ORES).add(block.get());
            tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "ores/" + oreType.getMetalType() + "/" + grade.name().toLowerCase()))).add(block.get());
        })));

        MI_GEMS.forEach((rockType, oreMap) -> oreMap.forEach((oreType, block) -> {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block.get());
            tag(TFCTags.Blocks.PROSPECTABLE).add(block.get());
            tag(TFCTags.Blocks.CAN_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.CAN_START_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.CAN_TRIGGER_COLLAPSE).add(block.get());
            tag(TFCTags.Blocks.POWDERKEG_CAN_BREAK).add(block.get());
            tag(TFCTags.Blocks.MONSTER_SPAWNS_ON).add(block.get());

            tag(ORES).add(block.get());
            tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "ores/" + oreType.getMetalType()))).add(block.get());
        }));
    }

    public static TagKey<Block> createUniversal(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", name));
    }

    public static class SmCompatFluidTags extends FluidTagsProvider {
        public SmCompatFluidTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, provider, SmCompat.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            SmCompatFluids.MI_METALS.forEach((metalType, fluidHolder) -> {
                if (!metalType.isGraded()) return;
                tag(TFCTags.Fluids.USABLE_IN_INGOT_MOLD).add(fluidHolder.getSource());
                tag(TFCTags.Fluids.MOLTEN_METALS).add(fluidHolder.getSource());
            });
        }
    }
}
