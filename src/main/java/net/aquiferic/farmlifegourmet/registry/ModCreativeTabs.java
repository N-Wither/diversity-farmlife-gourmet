package net.aquiferic.farmlifegourmet.registry;

import net.aquiferic.farmlifegourmet.FarmLifeGourmet;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FarmLifeGourmet.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.farmlifegourmet"))
            .icon(() -> ModItems.PLANT_OIL.get().getDefaultInstance())
            .displayItems((parameters, output) ->
                ModRegistries.CONTENT.creativeItems().forEach(item -> output.accept(item.get())))
            .build());

    private ModCreativeTabs() {}
}
