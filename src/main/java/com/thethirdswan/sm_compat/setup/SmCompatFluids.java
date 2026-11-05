package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.fluids.FluidHolder;
import net.dries007.tfc.common.fluids.FluidId;
import net.dries007.tfc.common.fluids.MoltenFluid;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.registry.RegistrationHelpers;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

public class SmCompatFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, SmCompat.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, SmCompat.MODID);

    private static FluidType.Properties lavaLike() {
        return FluidType.Properties.create().adjacentPathType(PathType.LAVA).sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA).lightLevel(15).density(3000).viscosity(6000).temperature(1300).canConvertToSource(false).canDrown(false).canExtinguish(false).canHydrate(false).canPushEntity(false).canSwim(false).supportsBoating(false).fallDistanceModifier(0.0F);
    }

    public static final Map<SmCompatBlocks.MiOres, FluidHolder<BaseFlowingFluid>> MI_METALS = Helpers.mapOf(SmCompatBlocks.MiOres.class, SmCompatBlocks.MiOres::isGraded, metal -> register(
            "metal/" + metal.getMetalType(),
            properties -> properties
                    .block(SmCompatBlocks.MI_METAL_FLUIDS.get(metal))
                    .bucket(SmCompatItems.FLUID_BUCKETS.get(metal))
                    .explosionResistance(100.0F), lavaLike().descriptionId("fluid.sm_compat.metal." + metal.getMetalType()).rarity(metal.rarity()), MoltenFluid.Source::new, MoltenFluid.Flowing::new
    ));

    private static <F extends FlowingFluid> FluidHolder<F> register(String name, Consumer<BaseFlowingFluid.Properties> builder, FluidType.Properties typeProperties, Function<BaseFlowingFluid.Properties, F> sourceFactory, Function<BaseFlowingFluid.Properties, F> flowingFactory)
    {
        final int index = name.lastIndexOf('/');
        final String flowingName = index == -1 ? "flowing_" + name : name.substring(0, index) + "/flowing_" + name.substring(index + 1);

        return RegistrationHelpers.registerFluid(FLUID_TYPES, FLUIDS, name, name, flowingName, builder, () -> new FluidType(typeProperties), sourceFactory, flowingFactory);
    }
}
