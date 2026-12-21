package com.carmod.item.custom;

import com.carmod.entity.vehicle.TruckEntity;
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
 * Предмет для призыва грузовика
 */
public class TruckSpawnItem extends Item {

    public TruckSpawnItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (!level.isClientSide()) {
            TruckEntity truck = new TruckEntity(level);
            truck.setPos(
                    context.getClickLocation().x(),
                    context.getClickLocation().y() + 0.5,
                    context.getClickLocation().z()
            );
            truck.setFuel(truck.maxFuel); // Полный бак при создании
            level.addFreshEntity(truck);

            if (player != null && !player.getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.carmod.truck_spawn_egg.tooltip"));
        tooltip.add(Component.translatable("item.carmod.truck_spawn_egg.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
    }
}
