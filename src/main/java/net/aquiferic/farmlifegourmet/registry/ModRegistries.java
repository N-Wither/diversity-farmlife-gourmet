package net.aquiferic.farmlifegourmet.registry;

import net.aquiferic.diversitycore.api.recipe.RecipeRegistry;
import net.aquiferic.diversitycore.api.registry.ContentRegistry;
import net.aquiferic.farmlifegourmet.FarmLifeGourmet;
import net.neoforged.bus.api.IEventBus;

public final class ModRegistries {
    public static final ContentRegistry CONTENT = new ContentRegistry(FarmLifeGourmet.MODID);

    public static final RecipeRegistry RECIPES =
        new RecipeRegistry(FarmLifeGourmet.MODID);

    private ModRegistries() {}

    public static void register(IEventBus bus) {
        ModBlocks.register(bus);
        ModItems.init();
        ModFluids.register(bus);
        ModRecipes.init();
        RECIPES.register(bus);
        CONTENT.register(bus);
        ModCreativeTabs.TABS.register(bus);
    }
}
