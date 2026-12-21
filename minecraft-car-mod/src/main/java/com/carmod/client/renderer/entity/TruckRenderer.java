package com.carmod.client.renderer.entity;

import com.carmod.CarMod;
import com.carmod.client.renderer.entity.model.TruckModel;
import com.carmod.entity.vehicle.TruckEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Рендерер для грузовика
 */
public class TruckRenderer extends MobRenderer<TruckEntity, TruckModel<TruckEntity>> {

    private static final ResourceLocation TEXTURE = 
            new ResourceLocation(CarMod.MODID, "textures/entity/truck.png");

    public TruckRenderer(EntityRendererProvider.Context context) {
        super(context, new TruckModel<>(context.bakeLayer(TruckModel.LAYER_LOCATION)), 1.2f);
    }

    @Override
    public ResourceLocation getTextureLocation(TruckEntity entity) {
        return TEXTURE;
    }
}
