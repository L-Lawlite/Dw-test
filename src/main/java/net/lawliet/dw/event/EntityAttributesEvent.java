package net.lawliet.dw.event;

import net.lawliet.dw.DungeonDwellerTest;
import net.lawliet.dw.entity.NewRavager;
import net.lawliet.dw.registries.DwEntityTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = DungeonDwellerTest.MODID)
public class EntityAttributesEvent {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(DwEntityTypes.RAVAGER.get(), NewRavager.createAttributes().build());
    }
}
