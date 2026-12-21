package com.carmod.client.gui.overlay;

import com.carmod.CarMod;
import com.carmod.entity.vehicle.VehicleEntity;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * HUD-оверлей для отображения информации о транспорте
 * Показывает скорость и уровень топлива при езде
 */
@Mod.EventBusSubscriber(modid = CarMod.MODID, value = Dist.CLIENT)
public class VehicleHudOverlay {

    private static final ResourceLocation FUEL_BAR = 
            new ResourceLocation(CarMod.MODID, "textures/gui/fuel_bar.png");

    @SubscribeEvent
    public static void onRenderOverlay(RenderGuiOverlayEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        
        if (mc.player == null) return;
        
        // Проверяем, сидит ли игрок в транспорте
        if (mc.player.getVehicle() instanceof VehicleEntity vehicle) {
            GuiGraphics guiGraphics = event.getGuiGraphics();
            int screenWidth = mc.getWindow().getGuiScaledWidth();
            int screenHeight = mc.getWindow().getGuiScaledHeight();

            // Позиция HUD (нижний центр)
            int barX = screenWidth / 2 - 50;
            int barY = screenHeight - 40;
            int barWidth = 100;
            int barHeight = 8;

            // Рисуем фон полосы топлива
            guiGraphics.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + barHeight + 1, 0x80000000);
            guiGraphics.fill(barX, barY, barX + barWidth, barY + barHeight, 0xFF333333);

            // Рисуем заполнение топлива
            float fuelPercent = vehicle.getFuel() / vehicle.maxFuel;
            int fuelWidth = (int) (barWidth * fuelPercent);
            
            // Цвет зависит от уровня топлива
            int fuelColor;
            if (fuelPercent > 0.5f) {
                fuelColor = 0xFF00CC00; // Зелёный
            } else if (fuelPercent > 0.25f) {
                fuelColor = 0xFFCCCC00; // Жёлтый
            } else {
                fuelColor = 0xFFCC0000; // Красный
            }
            
            guiGraphics.fill(barX, barY, barX + fuelWidth, barY + barHeight, fuelColor);

            // Текст скорости
            int speedKmh = (int) (Math.abs(vehicle.getCurrentSpeed()) * 80);
            String speedText = speedKmh + " km/h";
            guiGraphics.drawString(mc.font, speedText, 
                    screenWidth / 2 - mc.font.width(speedText) / 2, 
                    barY - 12, 0xFFFFFF);

            // Текст топлива
            String fuelText = "⛽ " + (int) vehicle.getFuel() + "/" + (int) vehicle.maxFuel;
            guiGraphics.drawString(mc.font, fuelText, 
                    barX, barY - 12, 0xFFAA00);
        }
    }
}
