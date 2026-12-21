package com.carmod.item;

import com.carmod.CarMod;
import com.carmod.entity.ModEntities;
import com.carmod.item.custom.FuelCanisterItem;
import com.carmod.item.custom.CarSpawnItem;
import com.carmod.item.custom.TruckSpawnItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CarMod.MODID);

    // Предметы для крафта
    public static final RegistryObject<Item> STEEL_PLATE = ITEMS.register("steel_plate",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENGINE_PART = ITEMS.register("engine_part",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> WHEEL = ITEMS.register("wheel",
            () -> new Item(new Item.Properties()));

    // Топливо
    public static final RegistryObject<Item> FUEL_CANISTER = ITEMS.register("fuel_canister",
            () -> new FuelCanisterItem(new Item.Properties().stacksTo(1)));

    // Яйца призыва
    public static final RegistryObject<Item> CAR_SPAWN_EGG = ITEMS.register("car_spawn_egg",
            () -> new CarSpawnItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> TRUCK_SPAWN_EGG = ITEMS.register("truck_spawn_egg",
            () -> new TruckSpawnItem(new Item.Properties().stacksTo(16)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        CarMod.LOGGER.info("Предметы Car Mod зарегистрированы!");
    }
}
