package net.aquiferic.farmlifegourmet.registry;

import net.aquiferic.diversitycore.api.fluid.FixedFluidContainers;
import net.aquiferic.diversitycore.api.fluid.FluidTankInteraction;
import net.aquiferic.diversitycore.api.registry.FluidEntry;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

public final class ModFluids {
    public static final FluidEntry PLANT_OIL = ModRegistries.CONTENT.fluids().createThin("plant_oil")
        .noBlock()
        .tint(0xE9B844)
        .displayName("en_us", "Plant Oil")
        .tag("c:plant_oil")
        .tag("c:seed_oil")
        .type(properties -> properties.density(920).viscosity(2000))
        .register();

    public static final FluidEntry GRAPE_JUICE = ModRegistries.CONTENT.fluids().createThin("grape_juice")
        .noBlock()
        .tint(0x4B1D52)
        .displayName("en_us", "Grape Juice")
        .tag("c:grape_juice")
        .type(properties -> properties.density(920).viscosity(2000))
        .register();

    private ModFluids() {}

    static void register(IEventBus bus) {
        bus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            FixedFluidContainers.register(Items.GLASS_BOTTLE, ModItems.PLANT_OIL.get(), PLANT_OIL.source().get(), FluidTankInteraction.BOTTLE_VOLUME);
            FixedFluidContainers.register(Items.GLASS_BOTTLE, ModItems.GRAPE_JUICE.get(), GRAPE_JUICE.source().get(), FluidTankInteraction.BOTTLE_VOLUME);
        }));
    }
}
