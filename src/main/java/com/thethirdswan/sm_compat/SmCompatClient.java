package com.thethirdswan.sm_compat;

import com.thethirdswan.sm_compat.setup.SmCompatBlocks;
import com.thethirdswan.sm_compat.setup.SmCompatFluids;
import com.thethirdswan.sm_compat.setup.SmCompatItems;
import net.dries007.tfc.client.ClientEventHandler;
import net.dries007.tfc.client.extensions.FluidRendererExtension;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SmCompat.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SmCompat.MODID, value = Dist.CLIENT)
public class SmCompatClient {
    public SmCompatClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SuppressWarnings("deprecation")
    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        SmCompat.LOGGER.info("HELLO FROM CLIENT SETUP");
        SmCompat.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());

        SmCompatBlocks.MI_ORES.values().forEach(oreMap -> oreMap.values().forEach(gradeMap -> gradeMap.values().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout()))));
        SmCompatBlocks.MI_GEMS.values().forEach(oreMap -> oreMap.values().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout())));
        SmCompatBlocks.MI_SMALL_ORES.values().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout()));
    }

    @SubscribeEvent
    static void registerExtensions(RegisterClientExtensionsEvent event) {
        SmCompatFluids.MI_METALS.forEach((metal, holder) -> event.registerFluidType(
                new FluidRendererExtension(TFCFluids.ALPHA_MASK | metal.color(), ClientEventHandler.MOLTEN_STILL, ClientEventHandler.MOLTEN_FLOW, null, null), holder.getType()
        ));
    }

    @SubscribeEvent
    static void addTooltip(ItemTooltipEvent event) {
        SmCompatItems.UNIQUE_MI_ORE_PROCESSING.forEach((oreType, itemMap) -> itemMap.forEach((itemType, item) -> {
            if (event.getItemStack().is(item)) {
                if (itemType == SmCompatItems.OreProcessingItems.ROCKY_CHUNKS) {
                    event.getToolTip().add(Component.translatable("item.sm_compat.sluice.rocky_chunk"));
                } else if (itemType == SmCompatItems.OreProcessingItems.DIRTY_DUST) {
                    event.getToolTip().add(Component.translatable("item.sm_compat.sluice.dirty_dust"));
                }
            }
        }));
    }
}
