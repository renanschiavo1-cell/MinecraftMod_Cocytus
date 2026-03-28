package net.texugrosso.cocytus.entity;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.texugrosso.cocytus.item.ModItems;

import javax.annotation.Nullable;

public class FishSpineArrowEntity extends AbstractArrow {

    public FishSpineArrowEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    public FishSpineArrowEntity(Level level, LivingEntity shooter, ItemStack pickupItem, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.FISH_SPINE_ARROW.get(), shooter, level, pickupItem, firedFromWeapon);
    }

    @Override
    protected void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        target.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 1));
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.FISH_SPINE.get());
    }
}