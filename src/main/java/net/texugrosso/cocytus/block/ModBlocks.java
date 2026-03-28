package net.texugrosso.cocytus.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.texugrosso.cocytus.Cocytus;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Cocytus.MOD_ID);

    public static final DeferredBlock<Block> CORRUPTED_SAND = BLOCKS.register("corrupted_sand",
            () -> new CorruptedSandBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5f)
                    .sound(SoundType.SOUL_SAND)
            )
    );

    public static final DeferredBlock<Block> CORRUPTED_CORAL = BLOCKS.register("corrupted_coral",
            () -> new CorruptedCoralBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noOcclusion() // Transparente
                    .noCollission() // Dá para nadar através
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
            )
    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}