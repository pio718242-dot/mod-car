package com.carmod.client.renderer.entity;

import com.carmod.CarMod;
import com.carmod.client.renderer.entity.model.CarModel;
import com.carmod.entity.vehicle.CarEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Рендерер для спорткара
 */
public class CarRenderer extends MobRenderer<CarEntity, CarModel<CarEntity>> {

    private static final ResourceLocation TEXTURE = 
            new ResourceLocation(CarMod.MODID, "textures/entity/car.png");

    public CarRenderer(EntityRendererProvider.Context context) {
        super(context, new CarModel<>(context.bakeLayer(CarModel.LAYER_LOCATION)), 0.8f);
    }

    @Override
    public ResourceLocation getTextureLocation(CarEntity entity) {
        return TEXTURE;
    }
}
