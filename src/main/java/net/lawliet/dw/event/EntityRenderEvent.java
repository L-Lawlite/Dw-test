package net.lawliet.dw.event;

import net.lawliet.dw.DungeonDwellerTest;
import net.lawliet.dw.registries.DwEntityTypes;
import net.minecraft.client.renderer.entity.RavagerRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = DungeonDwellerTest.MODID, value = Dist.CLIENT)
public class EntityRenderEvent {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DwEntityTypes.RAVAGER.get(), RavagerRenderer::new);
    }
}
