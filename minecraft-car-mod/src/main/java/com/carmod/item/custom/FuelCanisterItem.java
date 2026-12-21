package com.carmod.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Канистра с топливом для заправки машин
 */
public class FuelCanisterItem extends Item {

    public static final int FUEL_AMOUNT = 25;

    public FuelCanisterItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return 13; // Полная полоска
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0xFFAA00; // Оранжевый цвет
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.carmod.fuel_canister.tooltip")
                .withStyle(net.minecraft.ChatFormatting.GOLD));
        tooltip.add(Component.translatable("item.carmod.fuel_canister.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
    }
}
