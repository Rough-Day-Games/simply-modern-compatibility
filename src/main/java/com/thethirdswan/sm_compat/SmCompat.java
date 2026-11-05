package com.thethirdswan.sm_compat;

import com.thethirdswan.sm_compat.setup.DataGen;
import com.thethirdswan.sm_compat.setup.SmCompatBlocks;
import com.thethirdswan.sm_compat.setup.SmCompatFluids;
import com.thethirdswan.sm_compat.setup.SmCompatItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.thethirdswan.sm_compat.setup.SmCompatItems.*;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(com.thethirdswan.sm_compat.SmCompat.MODID)
public class SmCompat {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "sm_compat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SMC_ITEM_TAB = CREATIVE_MODE_TABS.register("sm_compat_item_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.sm_compat"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> BISMUTH_DUST.toStack())
            .displayItems((parameters, output) -> {
                output.accept(BISMUTH_DUST);
                output.accept(ZINC_DUST);
                output.accept(MONAZITE);
                BRONZE_ITEMS.forEach((name, itemMap) -> itemMap.values().forEach(output::accept));
                UNIQUE_MI_ORES.forEach((name, itemMap) -> itemMap.values().forEach(output::accept));
                EXISTING_MI_ORES.forEach((name, itemMap) -> itemMap.values().forEach(output::accept));
                UNIQUE_MI_ORE_PROCESSING.forEach((name, itemMap) -> itemMap.values().forEach(output::accept));
                FLUID_BUCKETS.values().forEach(output::accept);
            }).build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SMC_BLOCKS_TAB = CREATIVE_MODE_TABS.register("sm_compat_block_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.sm_compat.blocks"))
            .withTabsBefore(SMC_ITEM_TAB.getId())
            .icon(() -> SmCompatBlocks.MI_SMALL_ORES.get(SmCompatBlocks.MiOres.STIBNITE).asItem().getDefaultInstance())
            .displayItems((parameters, output) -> {
                SmCompatBlocks.MI_ORES.forEach((rock, oreMap) -> oreMap.forEach((ore, gradeMap) -> gradeMap.values().forEach(block -> output.accept(block.get()))));
                SmCompatBlocks.MI_GEMS.values().forEach(oreMap -> oreMap.values().forEach(block -> output.accept(block.get())));
                SmCompatBlocks.MI_SMALL_ORES.values().forEach(block -> output.accept(block.get().asItem()));
            }).build());

    public SmCompat(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(DataGen::GatherData);

        SmCompatItems.ITEMS.register(modEventBus);
        SmCompatBlocks.BLOCKS.register(modEventBus);
        SmCompatFluids.FLUIDS.register(modEventBus);
        SmCompatFluids.FLUID_TYPES.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts

    }
}
