package com.carmod.client;

import com.carmod.CarMod;
import com.carmod.client.renderer.entity.CarRenderer;
import com.carmod.client.renderer.entity.TruckRenderer;
import com.carmod.client.renderer.entity.model.CarModel;
import com.carmod.client.renderer.entity.model.TruckModel;
import com.carmod.entity.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Клиентские события мода
 */
@Mod.EventBusSubscriber(modid = CarMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        CarMod.LOGGER.info("Клиентская инициализация Car Mod...");
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CarModel.LAYER_LOCATION, CarModel::createBodyLayer);
        event.registerLayerDefinition(TruckModel.LAYER_LOCATION, TruckModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CAR.get(), CarRenderer::new);
        event.registerEntityRenderer(ModEntities.TRUCK.get(), TruckRenderer::new);
    }
}
