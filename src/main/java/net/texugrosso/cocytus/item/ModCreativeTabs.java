package net.texugrosso.cocytus.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.texugrosso.cocytus.Cocytus;

public class ModCreativeTabs {
    // Cria a gaveta de abas criativas do mod
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Cocytus.MOD_ID);

    // Registra a Aba do Cocytus
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> COCYTUS_TAB =
            CREATIVE_MODE_TABS.register("cocytus_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.cocytus_tab"))
                    .icon(() -> new ItemStack(ModItems.SOUL_ANCHOR.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CORRUPTED_SCALE.get());
                        output.accept(ModItems.SOUL_ANCHOR.get());
                        output.accept(ModItems.CORRUPTED_SAND_ITEM.get());
                        output.accept(ModItems.CORRUPTED_CORAL_ITEM.get());
                        output.accept(ModItems.CORRUPTED_FISH_SPAWN_EGG.get());
                        output.accept(ModItems.CORRUPTED_FISHING_ROD.get());
                        output.accept(ModItems.CORRUPTED_HELMET.get());
                        output.accept(ModItems.CORRUPTED_CHESTPLATE.get());
                        output.accept(ModItems.CORRUPTED_LEGGINGS.get());
                        output.accept(ModItems.CORRUPTED_BOOTS.get());
                        output.accept(ModItems.CORRUPTED_SWORD.get());
                        output.accept(ModItems.FISH_SPINE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}