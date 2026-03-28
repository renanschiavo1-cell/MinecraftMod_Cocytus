package net.texugrosso.cocytus.client.renderer;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.texugrosso.cocytus.Cocytus;
import net.texugrosso.cocytus.entity.FishSpineArrowEntity;

public class FishSpineArrowRenderer extends ArrowRenderer<FishSpineArrowEntity> {
    public FishSpineArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(FishSpineArrowEntity entity) {
        // Vai procurar a textura da flecha voando nesta pasta
        return ResourceLocation.fromNamespaceAndPath(Cocytus.MOD_ID, "textures/entity/projectiles/fish_spine.png");
    }
}