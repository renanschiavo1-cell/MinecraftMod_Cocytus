package net.texugrosso.cocytus.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.texugrosso.cocytus.entity.FishSpineArrowEntity;

import javax.annotation.Nullable;

public class FishSpineItem extends ArrowItem {

    public FishSpineItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, @Nullable ItemStack weapon) {
        return new FishSpineArrowEntity(level, shooter, ammo.copyWithCount(1), weapon);
    }
}