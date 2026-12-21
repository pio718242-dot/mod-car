package com.carmod.client.renderer.entity.model;

import com.carmod.CarMod;
import com.carmod.entity.vehicle.TruckEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

/**
 * 3D модель грузовика
 */
public class TruckModel<T extends TruckEntity> extends EntityModel<T> {
    
    public static final ModelLayerLocation LAYER_LOCATION = 
            new ModelLayerLocation(new ResourceLocation(CarMod.MODID, "truck"), "main");

    private final ModelPart body;
    private final ModelPart cabin;
    private final ModelPart cargoBed;
    private final ModelPart frontLeftWheel;
    private final ModelPart frontRightWheel;
    private final ModelPart rearLeftWheel1;
    private final ModelPart rearRightWheel1;
    private final ModelPart rearLeftWheel2;
    private final ModelPart rearRightWheel2;

    public TruckModel(ModelPart root) {
        this.body = root.getChild("body");
        this.cabin = root.getChild("cabin");
        this.cargoBed = root.getChild("cargo_bed");
        this.frontLeftWheel = root.getChild("front_left_wheel");
        this.frontRightWheel = root.getChild("front_right_wheel");
        this.rearLeftWheel1 = root.getChild("rear_left_wheel_1");
        this.rearRightWheel1 = root.getChild("rear_right_wheel_1");
        this.rearLeftWheel2 = root.getChild("rear_left_wheel_2");
        this.rearRightWheel2 = root.getChild("rear_right_wheel_2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Рама грузовика
        partdefinition.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-10.0F, -4.0F, -20.0F, 20.0F, 6.0F, 40.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Кабина
        partdefinition.addOrReplaceChild("cabin",
                CubeListBuilder.create()
                        .texOffs(0, 46)
                        .addBox(-9.0F, -12.0F, -18.0F, 18.0F, 8.0F, 14.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Кузов (грузовой отсек)
        partdefinition.addOrReplaceChild("cargo_bed",
                CubeListBuilder.create()
                        .texOffs(0, 68)
                        .addBox(-10.0F, -8.0F, -2.0F, 20.0F, 4.0F, 20.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Передние колёса
        partdefinition.addOrReplaceChild("front_left_wheel",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(-11.0F, 2.0F, -14.0F));

        partdefinition.addOrReplaceChild("front_right_wheel",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(11.0F, 2.0F, -14.0F));

        // Задние колёса (двойные)
        partdefinition.addOrReplaceChild("rear_left_wheel_1",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(-11.0F, 2.0F, 12.0F));

        partdefinition.addOrReplaceChild("rear_right_wheel_1",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(11.0F, 2.0F, 12.0F));

        partdefinition.addOrReplaceChild("rear_left_wheel_2",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(-11.0F, 2.0F, 16.0F));

        partdefinition.addOrReplaceChild("rear_right_wheel_2",
                CubeListBuilder.create()
                        .texOffs(60, 0)
                        .addBox(-2.5F, -3.0F, -3.0F, 5.0F, 6.0F, 6.0F,
                                new CubeDeformation(0.0F)),
                PartPose.offset(11.0F, 2.0F, 16.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float wheelRotation = entity.getCurrentSpeed() * 8.0F;
        this.frontLeftWheel.xRot = wheelRotation;
        this.frontRightWheel.xRot = wheelRotation;
        this.rearLeftWheel1.xRot = wheelRotation;
        this.rearRightWheel1.xRot = wheelRotation;
        this.rearLeftWheel2.xRot = wheelRotation;
        this.rearRightWheel2.xRot = wheelRotation;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float r, float g, float b, float a) {
        body.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        cabin.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        cargoBed.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        frontLeftWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        frontRightWheel.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearLeftWheel1.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearRightWheel1.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearLeftWheel2.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
        rearRightWheel2.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
