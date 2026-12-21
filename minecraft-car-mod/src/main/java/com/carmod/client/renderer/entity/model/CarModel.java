package com.carmod.client.renderer.entity.model;

import com.carmod.CarMod;
import com.carmod.entity.vehicle.CarEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

/**
 * 3D модель спорткара
 */
public class CarModel<T extends CarEntity> extends EntityModel<T> {
    
    public static final ModelLayerLocation LAYER_LOCATION = 
            new ModelLayerLocation(new ResourceLocation(CarMod.MODID, "car"), "main");

    private final ModelPart body;
    private final ModelPart hood;
    private final ModelPart roof;
    private final ModelPart frontLeftWheel;
    private final ModelPart frontRightWheel;
    private final ModelPart rearLeftWheel;
    private final ModelPart rearRightWheel;

    public CarModel(ModelPart root) {
        this.body = root.getChild("body");
        this.hood = root.getChild("hood");
        this.roof = root.getChild("roof");
        this.frontLeftWheel = root.getChild("front_left_wheel");
        this.frontRightWheel = root.getChild("front_right_wheel");
        this.rearLeftWheel = root.getChild("rear_left_wheel");
        this.rearRightWheel = root.getChild("rear_right_wheel");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Кузов (основание)
        partdefinition.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-8.0F, -4.0F, -16.0F, 16.0F, 6.0F, 32.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Капот
        partdefinition.addOrReplaceChild("hood",
                CubeListBuilder.create()
                        .texOffs(0, 38)
                        .addBox(-7.0F, -6.0F, -14.0F, 14.0F, 3.0F, 12.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Крыша/кабина
        partdefinition.addOrReplaceChild("roof",
                CubeListBuilder.create()
                        .texOffs(0, 53)
                        .addBox(-6.0F, -9.0F, 2.0F, 12.0F, 5.0F, 10.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Колёса
        partdefinition.addOrReplaceChild("front_left_wheel",
                CubeListBuilder.create()
                        .texOffs(44, 0)
                        .addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(-8.0F, 2.0F, -10.0F));

        partdefinition.addOrReplaceChild("front_right_wheel",
                CubeListBuilder.create()
                        .texOffs(44, 0)
                        .addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(8.0F, 2.0F, -10.0F));

        partdefinition.addOrReplaceChild("rear_left_wheel",
                CubeListBuilder.create()
                        .texOffs(44, 0)
                        .addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(-8.0F, 2.0F, 10.0F));

        partdefinition.addOrReplaceChild("rear_right_wheel",
                CubeListBuilder.create()
                        .texOffs(44, 0)
                        .addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(8.0F, 2.0F, 10.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // Вращение колёс при движении
        float wheelRotation = entity.getCurrentSpeed() * 10.0F;
        this.frontLeftWheel.xRot = wheelRotation;
        this.frontRightWheel.xRot = wheelRotation;
        this.rearLeftWheel.xRot = wheelRotation;
        this.rearRightWheel.xRot = wheelRotation;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        body.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        hood.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        roof.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        frontLeftWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        frontRightWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearLeftWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearRightWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
