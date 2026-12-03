package net.lawliet.dw.registries;

import net.lawliet.dw.DungeonDwellerTest;
import net.lawliet.dw.entity.NewRavager;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DwEntityTypes {
    public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities( DungeonDwellerTest.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<NewRavager>> RAVAGER =registerEntityType("ravager", EntityType.Builder.of(NewRavager::new, MobCategory.MONSTER)
            .sized(1.95F, 2.2F)
            .passengerAttachments(new Vec3(0.0F, 2.2625, -0.0625F))
            .clientTrackingRange(10)
            .notInPeaceful()
    );

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> registerEntityType(String name, EntityType.Builder<T> sup) {
        return ENTITY_TYPES.register(name,() -> sup.build(ResourceKey.create(Registries.ENTITY_TYPE, DungeonDwellerTest.createIdentifier(name))));

    }
}
