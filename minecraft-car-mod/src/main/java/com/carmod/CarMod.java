package com.carmod;

import com.carmod.entity.ModEntities;
import com.carmod.entity.vehicle.CarEntity;
import com.carmod.entity.vehicle.TruckEntity;
import com.carmod.item.ModItems;
import com.carmod.sound.ModSounds;
import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(CarMod.MODID)
public class CarMod {
    public static final String MODID = "carmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CarMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Регистрация предметов
        ModItems.register(modEventBus);

        // Регистрация сущностей
        ModEntities.register(modEventBus);

        // Регистрация звуков
        ModSounds.register(modEventBus);

        // Слушатели событий
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Car Mod загружен!");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Настройка Car Mod...");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TRANSPORTATION) {
            event.accept(ModItems.CAR_SPAWN_EGG.get());
            event.accept(ModItems.TRUCK_SPAWN_EGG.get());
            event.accept(ModItems.FUEL_CANISTER.get());
            event.accept(ModItems.ENGINE_PART.get());
            event.accept(ModItems.WHEEL.get());
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ENGINE_PART.get());
            event.accept(ModItems.WHEEL.get());
            event.accept(ModItems.STEEL_PLATE.get());
            event.accept(ModItems.FUEL_CANISTER.get());
        }
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CAR.get(), CarEntity.createAttributes().build());
        event.put(ModEntities.TRUCK.get(), TruckEntity.createAttributes().build());
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("Клиентская настройка Car Mod...");
        }
    }
}
