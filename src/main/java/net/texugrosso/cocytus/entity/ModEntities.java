package net.texugrosso.cocytus.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.texugrosso.cocytus.Cocytus;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Cocytus.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<CorruptedFishEntity>> CORRUPTED_FISH =
            ENTITY_TYPES.register("corrupted_fish",
                    () -> EntityType.Builder.of(CorruptedFishEntity::new, MobCategory.WATER_AMBIENT) // <--- MUDANÇA AQUI!
                            .sized(0.5f, 0.5f)
                            .build("corrupted_fish"));

    public static final DeferredHolder<EntityType<?>, EntityType<CorruptedFishingHookEntity>> CORRUPTED_FISHING_HOOK =
            ENTITY_TYPES.register("corrupted_fishing_hook",
                    () -> EntityType.Builder.<CorruptedFishingHookEntity>of(CorruptedFishingHookEntity::new, MobCategory.MISC)
                            .noSave()
                            .noSummon()
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(5)
                            .build("corrupted_fishing_hook"));

    public static final DeferredHolder<EntityType<?>, EntityType<FishSpineArrowEntity>> FISH_SPINE_ARROW =
            ENTITY_TYPES.register("fish_spine_arrow",
                    () -> EntityType.Builder.<FishSpineArrowEntity>of(FishSpineArrowEntity::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .clientTrackingRange(4)
                            .updateInterval(20)
                            .build("fish_spine_arrow"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}