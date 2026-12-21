package com.carmod.world;

import com.carmod.CarMod;
import com.carmod.entity.ModEntities;
import com.carmod.entity.vehicle.CarEntity;
import com.carmod.entity.vehicle.TruckEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Обработчик событий мира для спавна машин
 */
@Mod.EventBusSubscriber(modid = CarMod.MODID)
public class ModWorldEvents {

    /**
     * При загрузке мира можно добавить машины на дороги
     * (опциональная функция для будущих обновлений)
     */
    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.Load event) {
        if (!event.getLevel().isClientSide()) {
            CarMod.LOGGER.debug("Мир загружен, Car Mod готов к работе");
        }
    }
}
