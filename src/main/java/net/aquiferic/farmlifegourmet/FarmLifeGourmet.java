package net.aquiferic.farmlifegourmet;

import net.aquiferic.farmlifegourmet.registry.ModRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(FarmLifeGourmet.MODID)
public final class FarmLifeGourmet {
    public static final String MODID = "farmlifegourmet";

    public FarmLifeGourmet(IEventBus modBus) {
        ModRegistries.register(modBus);
    }
}
