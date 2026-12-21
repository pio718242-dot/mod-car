package com.carmod.item.custom;

import com.carmod.entity.vehicle.CarEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Предмет для призыва спорткара
 */
public class CarSpawnItem extends Item {

    public CarSpawnItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (!level.isClientSide()) {
            CarEntity car = new CarEntity(level);
            car.setPos(
                    context.getClickLocation().x(),
                    context.getClickLocation().y() + 0.5,
                    context.getClickLocation().z()
            );
            car.setFuel(car.maxFuel); // Полный бак при создании
            level.addFreshEntity(car);

            if (player != null && !player.getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.carmod.car_spawn_egg.tooltip"));
        tooltip.add(Component.translatable("item.carmod.car_spawn_egg.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
    }
}
