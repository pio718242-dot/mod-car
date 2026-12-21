package com.carmod.sound;

import com.carmod.CarMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Регистрация звуков мода
 */
public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, CarMod.MODID);

    // Звук двигателя
    public static final RegistryObject<SoundEvent> ENGINE_START = SOUND_EVENTS.register("engine_start",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "engine_start")));

    public static final RegistryObject<SoundEvent> ENGINE_IDLE = SOUND_EVENTS.register("engine_idle",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "engine_idle")));

    public static final RegistryObject<SoundEvent> ENGINE_ACCELERATE = SOUND_EVENTS.register("engine_accelerate",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "engine_accelerate")));

    // Звук горна
    public static final RegistryObject<SoundEvent> HORN = SOUND_EVENTS.register("horn",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "horn")));

    // Звук торможения
    public static final RegistryObject<SoundEvent> BRAKE = SOUND_EVENTS.register("brake",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "brake")));

    // Звук удара
    public static final RegistryObject<SoundEvent> CRASH = SOUND_EVENTS.register("crash",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CarMod.MODID, "crash")));

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
