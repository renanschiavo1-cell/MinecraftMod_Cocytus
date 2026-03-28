package net.texugrosso.cocytus.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.texugrosso.cocytus.Cocytus;
import net.texugrosso.cocytus.entity.CorruptedFishEntity;

public class CorruptedFishModel<T extends CorruptedFishEntity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(Cocytus.MOD_ID, "corrupted_fish"), "main");

    private final ModelPart body;
    private final ModelPart tail;

    public CorruptedFishModel(ModelPart root) {
        this.body = root.getChild("body");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.5F, -1.0F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 6).addBox(-2.0F, 0.0F, -1.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offset(0.0F, 20.5F, 0.0F));

        // Lembre-se: Se você mudou o pivô no Blockbench, atualize estes números do offset da cauda!
        PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(-7.0F, 19.775F, 1.0F));

        PartDefinition nadadeira_r1 = tail.addOrReplaceChild("nadadeira_r1", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, 0.5F, -2.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 14).addBox(1.0F, -0.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition base_calda_r1 = tail.addOrReplaceChild("base_calda_r1", CubeListBuilder.create().texOffs(12, 10).addBox(-1.0F, -0.5F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 0.475F, 0.0F, -1.5708F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.body.yRot = 0.0F;
        this.tail.yRot = 0.0F;

        float velocidadeNado = 1.0F;
        if (!entity.isInWater()) {
            velocidadeNado = 1.5F;
        }

        this.body.yRot = net.minecraft.util.Mth.cos(ageInTicks * 0.1F * velocidadeNado) * 0.1F;
        this.tail.yRot = net.minecraft.util.Mth.cos(ageInTicks * 0.2F * velocidadeNado) * 0.3F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}