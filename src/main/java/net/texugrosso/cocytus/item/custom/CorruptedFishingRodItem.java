package net.texugrosso.cocytus.item.custom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.texugrosso.cocytus.entity.CorruptedFishingHookEntity;

public class CorruptedFishingRodItem extends FishingRodItem {

    public CorruptedFishingRodItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        // Se a boia já estiver no mundo, puxamos ela de volta
        if (player.fishing != null) {
            if (!level.isClientSide) {
                int damage = player.fishing.retrieve(itemstack);
                itemstack.hurtAndBreak(damage, player, Player.getSlotForHand(hand));
            }
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_RETRIEVE, SoundSource.NEUTRAL, 1.0F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));

            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        } else {
            // Se não, lançamos a nossa boia imune à lava!
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));

            if (!level.isClientSide) {
                // Lança a entidade passando 0 e 0 para os status de encantamentos por enquanto
                CorruptedFishingHookEntity boia = new CorruptedFishingHookEntity(player, level, 0, 0);
                level.addFreshEntity(boia);
            }

            player.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }
    }
}