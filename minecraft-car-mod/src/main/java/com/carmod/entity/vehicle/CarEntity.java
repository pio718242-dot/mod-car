package com.carmod.entity.vehicle;

import com.carmod.entity.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/**
 * Спорткар - быстрый, но с малым запасом топлива
 */
public class CarEntity extends VehicleEntity {

    public CarEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.maxFuel = 80.0f;
        this.maxSpeed = 1.5f;
        this.acceleration = 0.08f;
        this.fuelConsumption = 0.015f;
        this.maxHealth = 30;
    }

    public CarEntity(Level level) {
        this(ModEntities.CAR.get(), level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30.0)
                .add(Attributes.MOVEMENT_SPEED, 1.5);
    }

    @Override
    public Component getName() {
        return Component.translatable("entity.carmod.car");
    }

    @Override
    protected void destroy() {
        // При уничтожении машины выпадают предметы
        this.spawnAtLocation(com.carmod.item.ModItems.STEEL_PLATE.get(), 2);
        this.spawnAtLocation(com.carmod.item.ModItems.WHEEL.get(), 2);
        super.destroy();
    }

    @Override
    public double getPassengersRidingOffset() {
        return 0.3; // Низкая посадка
    }
}
