package net.aquiferic.farmlifegourmet.client;

import net.aquiferic.farmlifegourmet.FarmLifeGourmet;
import net.aquiferic.farmlifegourmet.client.render.PlateRenderer;
import net.aquiferic.farmlifegourmet.registry.ModBlocks;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FarmLifeGourmet.MODID, value = Dist.CLIENT)
public final class GourmetClient {
    private GourmetClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlocks.PLATE_ENTITY.get(),
            context -> new PlateRenderer(Minecraft.getInstance().getItemModelResolver()));
    }
}
