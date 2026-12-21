package com.carmod.entity.vehicle;

import com.carmod.entity.ModEntities;
import com.carmod.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Базовый класс для всех транспортных средств
 */
public abstract class VehicleEntity extends Entity {
    
    // Синхронизируемые данные
    private static final EntityDataAccessor<Float> DATA_FUEL =
            SynchedEntityData.defineId(VehicleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_SPEED =
            SynchedEntityData.defineId(VehicleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> DATA_HEALTH =
            SynchedEntityData.defineId(VehicleEntity.class, EntityDataSerializers.INTEGER);

    // Параметры транспорта
    protected float maxFuel = 100.0f;
    protected float maxSpeed = 1.0f;
    protected float acceleration = 0.05f;
    protected float fuelConsumption = 0.01f;
    protected int maxHealth = 40;

    // Состояние
    protected float currentSpeed = 0;
    protected float steeringAngle = 0;
    protected boolean isBeingRidden = false;

    public VehicleEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_FUEL, maxFuel);
        this.entityData.define(DATA_SPEED, 0f);
        this.entityData.define(DATA_HEALTH, maxHealth);
    }

    @Override
    public void tick() {
        super.tick();

        // Управление от игрока
        if (this.isVehicle() && this.getControllingPassenger() instanceof Player player) {
            this.steeringAngle = player.yRot;
            this.handleMovement(player);
            this.consumeFuel();
        } else {
            // Замедление когда никто не управляет
            this.currentSpeed *= 0.9f;
            if (Math.abs(this.currentSpeed) < 0.01f) {
                this.currentSpeed = 0;
            }
        }

        // Применение движения
        this.applyCurrentMotion();
        
        // Синхронизация данных
        this.entityData.set(DATA_SPEED, this.currentSpeed);
    }

    protected void handleMovement(Player player) {
        // Ускорение (W)
        if (player.getForwardImpulse() > 0) {
            this.currentSpeed = Math.min(this.currentSpeed + this.acceleration, this.maxSpeed);
        }
        // Торможение (S)
        else if (player.getForwardImpulse() < 0) {
            this.currentSpeed = Math.max(this.currentSpeed - this.acceleration, -this.maxSpeed * 0.5f);
        }

        // Поворот (A/D)
        float turnSpeed = 3.0f * (Math.abs(this.currentSpeed) / this.maxSpeed);
        this.setYRot(this.getYRot() - player.xxa * turnSpeed);
    }

    protected void consumeFuel() {
        if (Math.abs(this.currentSpeed) > 0.01f) {
            float fuel = this.getFuel();
            float consumption = this.fuelConsumption * Math.abs(this.currentSpeed);
            if (fuel > 0) {
                this.setFuel(fuel - consumption);
            } else {
                this.currentSpeed *= 0.95f; // Замедление без топлива
            }
        }
    }

    protected void applyCurrentMotion() {
        float yaw = this.getYRot() * ((float) Math.PI / 180F);
        double motionX = -Math.sin(yaw) * this.currentSpeed;
        double motionZ = Math.cos(yaw) * this.currentSpeed;

        this.setDeltaMovement(motionX, this.getDeltaMovement().y, motionZ);
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide()) {
            // Заправка топливом
            ItemStack heldItem = player.getItemInHand(hand);
            if (heldItem.getItem() == ModItems.FUEL_CANISTER.get()) {
                return this.refuel(player, heldItem);
            }
            
            // Посадка в транспорт
            if (!this.isVehicle()) {
                player.startRiding(this);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    protected InteractionResult refuel(Player player, ItemStack fuelItem) {
        float currentFuel = this.getFuel();
        if (currentFuel < this.maxFuel) {
            this.setFuel(Math.min(currentFuel + 25.0f, this.maxFuel));
            fuelItem.shrink(1);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        int health = this.getHealth();
        health -= (int) amount;
        this.entityData.set(DATA_HEALTH, Math.max(0, health));
        
        if (health <= 0) {
            this.destroy();
        }
        return true;
    }

    protected void destroy() {
        this.discard();
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setFuel(tag.getFloat("Fuel"));
        this.entityData.set(DATA_HEALTH, tag.getInt("VehicleHealth"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putFloat("Fuel", this.getFuel());
        tag.putInt("VehicleHealth", this.entityData.get(DATA_HEALTH));
    }

    // Геттеры и сеттеры
    public float getFuel() {
        return this.entityData.get(DATA_FUEL);
    }

    public void setFuel(float fuel) {
        this.entityData.set(DATA_FUEL, Math.max(0, Math.min(fuel, this.maxFuel)));
    }

    public float getCurrentSpeed() {
        return this.entityData.get(DATA_SPEED);
    }

    public int getVehicleHealth() {
        return this.entityData.get(DATA_HEALTH);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity passenger = this.getFirstPassenger();
        if (passenger instanceof LivingEntity living) {
            return living;
        }
        return null;
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity entity) {
        return new Vec3(
                this.getX() + Math.cos(this.getYRot() * Math.PI / 180) * 2,
                this.getY() + 1,
                this.getZ() + Math.sin(this.getYRot() * Math.PI / 180) * 2
        );
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }
}
