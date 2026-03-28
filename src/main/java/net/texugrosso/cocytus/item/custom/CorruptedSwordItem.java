package net.texugrosso.cocytus.item.custom;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class CorruptedSwordItem extends SwordItem {

    public CorruptedSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    // Esse método é chamado TODA VEZ que você bate em uma entidade (monstro, animal ou jogador)
    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {

        // Aplica o efeito de Wither (Decomposição Nível 2) por 3 segundos (60 ticks)
        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 1), attacker);

        // Dá um "Uppercut"! Arremessa o inimigo um pouquinho para cima no ar
        target.setDeltaMovement(target.getDeltaMovement().add(0, 0.3D, 0));

        // Deixa o Minecraft dar o dano base da espada e gastar a durabilidade normalmente
        return super.hurtEnemy(stack, target, attacker);
    }
}