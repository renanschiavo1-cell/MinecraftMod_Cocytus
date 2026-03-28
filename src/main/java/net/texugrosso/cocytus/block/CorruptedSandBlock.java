package net.texugrosso.cocytus.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class CorruptedSandBlock extends Block {

    // Construtor obrigatório do bloco
    public CorruptedSandBlock(Properties properties) {
        super(properties);
    }

    // Este método roda o tempo todo apenas no "lado do cliente" (visual)
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        // Colocamos uma chance (1 em 4) para não soltar zilhões de partículas e lagar o jogo
        if (random.nextInt(4) == 0) {

            // Calcula uma posição aleatória em cima do quadrado do bloco
            double x = (double) pos.getX() + random.nextDouble();
            double y = (double) pos.getY() + 1.05D; // Um pouquinho acima da superfície
            double z = (double) pos.getZ() + random.nextDouble();

            // Adiciona a partícula de Fogo das Almas (Azul) subindo devagarinho
            level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 0.0D, 0.03D, 0.0D);

            // Adiciona uma fumaça preta saindo junto
            level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.05D, 0.0D);
        }
    }
}