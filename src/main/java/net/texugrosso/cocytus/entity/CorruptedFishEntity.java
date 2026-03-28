package net.texugrosso.cocytus.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.TryFindWaterGoal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.texugrosso.cocytus.block.ModBlocks;

public class CorruptedFishEntity extends WaterAnimal {

    public CorruptedFishEntity(EntityType<? extends WaterAnimal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        // Prioridade 0: Se cair na terra, tenta voltar para a água
        this.goalSelector.addGoal(0, new TryFindWaterGoal(this));

        // Prioridade 1: Foge quando atacado
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.4D));

        // Prioridade 4: Nada aleatoriamente.
        // O último parâmetro (80) é a chance de 1 em 80 ticks de mudar de direção
        // — mais alto = movimentos mais suaves e menos frenéticos
        this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1.0D, 80));

        // Prioridade 5: Olha para o jogador quando está perto (toque de vida)
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));

        // Prioridade 6: Olha para os lados aleatoriamente
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();

        // Lógica de flutuação: evita que o peixe afunde e morra no fundo
        if (this.isInWater()) {
            BlockPos posAbaixo = this.blockPosition().below();
            boolean fundoProximo = this.level().getBlockState(posAbaixo).isSolid();

            if (fundoProximo) {
                // Empurra o peixe para cima quando está a tocar no fundo
                Vec3 movimento = this.getDeltaMovement();
                this.setDeltaMovement(movimento.x, Math.max(movimento.y, 0.08D), movimento.z);
            }
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return WaterAnimal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)   // 5 corações
                .add(Attributes.MOVEMENT_SPEED, 0.8D); // ← Era 1.2, estava rápido demais
    }

    // Verifica se há Areia Corrompida em qualquer ponto abaixo do spawn
    public static boolean checkFishSpawnRules(EntityType<? extends WaterAnimal> type,
                                              LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {

        if (!level.getFluidState(pos).is(FluidTags.WATER)) {
            return false;
        }

        for (int i = 1; i <= 25; i++) {
            BlockState state = level.getBlockState(pos.below(i));

            if (state.is(ModBlocks.CORRUPTED_SAND.get())) {
                return true;
            }

            if (state.isSolid()) {
                return false;
            }
        }
        return false;
    }
}