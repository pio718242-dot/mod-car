package com.carmod.network;

import com.carmod.CarMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

/**
 * Сетевой канал для синхронизации данных мода
 */
public class ModNetworking {
    private static final String PROTOCOL_VERSION = "1";
    
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(CarMod.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void register() {
        int id = 0;
        // Здесь можно зарегистрировать пакеты для синхронизации
        // CHANNEL.registerMessage(id++, PacketClass.class, PacketClass::encode, PacketClass::decode, PacketClass::handle);
        
        CarMod.LOGGER.info("Сетевой канал Car Mod зарегистрирован!");
    }
}
