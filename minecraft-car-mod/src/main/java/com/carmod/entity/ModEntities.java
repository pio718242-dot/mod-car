package com.carmod.entity;

import com.carmod.CarMod;
import com.carmod.entity.vehicle.CarEntity;
import com.carmod.entity.vehicle.TruckEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CarMod.MODID);

    // Спорткар
    public static final RegistryObject<EntityType<CarEntity>> CAR = ENTITY_TYPES.register("car",
            () -> EntityType.Builder.of(CarEntity::new, MobCategory.MISC)
                    .sized(1.8f, 1.2f)
                    .clientTrackingRange(10)
                    .build("car"));

    // Грузовик
    public static final RegistryObject<EntityType<TruckEntity>> TRUCK = ENTITY_TYPES.register("truck",
            () -> EntityType.Builder.of(TruckEntity::new, MobCategory.MISC)
                    .sized(2.5f, 1.8f)
                    .clientTrackingRange(10)
                    .build("truck"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
        CarMod.LOGGER.info("Сущности Car Mod зарегистрированы!");
    }
}
