package net.texugrosso.cocytus.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.texugrosso.cocytus.Cocytus;
import net.texugrosso.cocytus.client.model.CorruptedFishModel;
import net.texugrosso.cocytus.entity.CorruptedFishEntity;

public class CorruptedFishRenderer extends MobRenderer<CorruptedFishEntity, CorruptedFishModel<CorruptedFishEntity>> {

    // Aponta para o ficheiro de textura do peixe
    private static final ResourceLocation FISH_TEXTURE = ResourceLocation.fromNamespaceAndPath(Cocytus.MOD_ID, "textures/entity/corrupted_fish.png");

    public CorruptedFishRenderer(EntityRendererProvider.Context context) {
        // O "0.3f" no final é o tamanho da sombra do peixe no chão
        super(context, new CorruptedFishModel<>(context.bakeLayer(CorruptedFishModel.LAYER_LOCATION)), 0.3f);
    }

    @Override
    public ResourceLocation getTextureLocation(CorruptedFishEntity entity) {
        return FISH_TEXTURE;
    }
}