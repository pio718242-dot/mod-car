package com.carmod.event;

import com.carmod.CarMod;
import com.carmod.entity.vehicle.VehicleEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Обработчик событий для транспорта
 */
@Mod.EventBusSubscriber(modid = CarMod.MODID)
public class ModEvents {

    /**
     * Показываем информацию о транспорте при приседании и взгляде на него
     */
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        Entity target = event.getTarget();

        if (target instanceof VehicleEntity vehicle) {
            if (player.isShiftKeyDown()) {
                // Показываем информацию о машине
                float fuelPercent = (vehicle.getFuel() / vehicle.maxFuel) * 100;
                player.displayClientMessage(
                        Component.translatable("tooltip.carmod.fuel",
                                String.format("%.0f", vehicle.getFuel()),
                                String.format("%.0f", vehicle.maxFuel)),
                        true
                );
            }
        }
    }
}
