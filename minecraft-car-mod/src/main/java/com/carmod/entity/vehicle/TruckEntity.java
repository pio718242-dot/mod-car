package com.carmod.entity.vehicle;

import com.carmod.entity.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/**
 * Грузовик - медленный, но вместительный и прочный
 */
public class TruckEntity extends VehicleEntity {

    public TruckEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.maxFuel = 150.0f;
        this.maxSpeed = 0.8f;
        this.acceleration = 0.03f;
        this.fuelConsumption = 0.02f;
        this.maxHealth = 80;
    }

    public TruckEntity(Level level) {
        this(ModEntities.TRUCK.get(), level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 80.0)
                .add(Attributes.MOVEMENT_SPEED, 0.8);
    }

    @Override
    public Component getName() {
        return Component.translatable("entity.carmod.truck");
    }

    @Override
    protected void destroy() {
        // При уничтожении грузовика выпадают предметы
        this.spawnAtLocation(com.carmod.item.ModItems.STEEL_PLATE.get(), 4);
        this.spawnAtLocation(com.carmod.item.ModItems.WHEEL.get(), 4);
        this.spawnAtLocation(com.carmod.item.ModItems.ENGINE_PART.get(), 1);
        super.destroy();
    }

    @Override
    public double getPassengersRidingOffset() {
        return 0.8; // Высокая посадка
    }
}
