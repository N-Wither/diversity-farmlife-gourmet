package net.aquiferic.farmlifegourmet.datagen;

import java.nio.file.Path;
import net.aquiferic.diversitycore.datagen.ModFluidTagsProvider;
import net.aquiferic.diversitycore.datagen.ModItemTagsProvider;
import net.aquiferic.diversitycore.datagen.ModLanguageProvider;
import net.aquiferic.diversitycore.datagen.ModModelProvider;
import net.aquiferic.diversitycore.datagen.TranslationSources;
import net.aquiferic.farmlifegourmet.FarmLifeGourmet;
import net.aquiferic.diversitycore.datagen.ModRecipeProvider;
import net.aquiferic.farmlifegourmet.registry.ModRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = FarmLifeGourmet.MODID, value = Dist.CLIENT)
public final class ModDataGenerators {
    private ModDataGenerators() {}

    @SubscribeEvent
    public static void gather(GatherDataEvent.Client event) {
        var output = event.getGenerator().getPackOutput();
        var content = ModRegistries.CONTENT;
        event.addProvider(new ModModelProvider(output, content));
        event.addProvider(new ModFluidTagsProvider(output, content, event.getWorldLookupProvider()));
        event.addProvider(new ModRecipeProvider(output, ModRegistries.RECIPES, event.getWorldLookupProvider(), event.getReloadableLookupProvider()));
        event.addProvider(new ModItemTagsProvider(output, content, event.getWorldLookupProvider()));
        var translations = TranslationSources.read(Path.of( System.getProperty("farmlifegourmet.translationSources", "src/main/translations")));
        translations.forEach((locale, lines) -> event.addProvider(new ModLanguageProvider(output, content, locale, lines)));
    }
}
