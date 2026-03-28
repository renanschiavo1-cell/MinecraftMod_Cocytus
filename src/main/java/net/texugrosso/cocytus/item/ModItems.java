package net.texugrosso.cocytus.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.texugrosso.cocytus.Cocytus;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.PickaxeItem;

public class ModItems {
    // 1. Cria a gaveta oficial de Itens do mod (Usando o ID "cocytus")
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Cocytus.MOD_ID);

    // 1. O Nível de Força do Cocytus
    public static final Tier CORRUPTED_TIER = new Tier() {
        @Override public int getUses() { return 750; }
        @Override public float getSpeed() { return 7.0f; }
        @Override public float getAttackDamageBonus() { return 2.5f; } // Dano bônus
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_IRON_TOOL; }
        @Override public int getEnchantmentValue() { return 20; } // Sorte na mesa de encantamentos
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.CORRUPTED_SCALE.get()); }
    };

    // 2. Registra a Lâmina Corrompida!
    public static final DeferredItem<SwordItem> CORRUPTED_SWORD = ITEMS.register("corrupted_sword",
            () -> new net.texugrosso.cocytus.item.custom.CorruptedSwordItem(CORRUPTED_TIER,
                    new Item.Properties().attributes(SwordItem.createAttributes(CORRUPTED_TIER, 3, -2.4F))));

    // 1. Cria a gaveta para os Materiais de Armadura
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, Cocytus.MOD_ID);

    // 2. Define os status do nosso Material Corrompido
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CORRUPTED_ARMOR_MATERIAL = ARMOR_MATERIALS.register("corrupted", () -> new ArmorMaterial(
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 3);
                map.put(ArmorItem.Type.LEGGINGS, 5);
                map.put(ArmorItem.Type.CHESTPLATE, 7);
                map.put(ArmorItem.Type.HELMET, 3);
            }),
            20,
            SoundEvents.ARMOR_EQUIP_CHAIN,
            () -> Ingredient.of(ModItems.CORRUPTED_SCALE.get()),
            List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(Cocytus.MOD_ID, "corrupted"))), // O nome do ficheiro de textura no corpo
            1F,
            0.0F
    ));

    // 3. Cria as 4 peças de Armadura usando o material acima
    public static final DeferredItem<ArmorItem> CORRUPTED_HELMET = ITEMS.register("corrupted_helmet",
            () -> new ArmorItem(CORRUPTED_ARMOR_MATERIAL, ArmorItem.Type.HELMET, new Item.Properties().durability(500)));

    public static final DeferredItem<ArmorItem> CORRUPTED_CHESTPLATE = ITEMS.register("corrupted_chestplate",
            () -> new ArmorItem(CORRUPTED_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(500)));

    public static final DeferredItem<ArmorItem> CORRUPTED_LEGGINGS = ITEMS.register("corrupted_leggings",
            () -> new ArmorItem(CORRUPTED_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(500)));

    public static final DeferredItem<ArmorItem> CORRUPTED_BOOTS = ITEMS.register("corrupted_boots",
            () -> new ArmorItem(CORRUPTED_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, new Item.Properties().durability(500)));

    public static final DeferredItem<Item> CORRUPTED_SCALE = ITEMS.register("corrupted_scale",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SOUL_ANCHOR = ITEMS.register("soul_anchor",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<net.minecraft.world.item.BlockItem> CORRUPTED_SAND_ITEM =
            ITEMS.registerSimpleBlockItem("corrupted_sand", net.texugrosso.cocytus.block.ModBlocks.CORRUPTED_SAND);

    public static final DeferredItem<net.minecraft.world.item.BlockItem> CORRUPTED_CORAL_ITEM =
            ITEMS.registerSimpleBlockItem("corrupted_coral", net.texugrosso.cocytus.block.ModBlocks.CORRUPTED_CORAL);

    public static final DeferredItem<net.minecraft.world.item.SpawnEggItem> CORRUPTED_FISH_SPAWN_EGG =
            ITEMS.register("corrupted_fish_spawn_egg",
                    () -> new net.neoforged.neoforge.common.DeferredSpawnEggItem(
                            net.texugrosso.cocytus.entity.ModEntities.CORRUPTED_FISH,
                            0x2E004F,
                            0x00FFCC,
                            new net.minecraft.world.item.Item.Properties()
                    ));

    public static final DeferredItem<Item> CORRUPTED_FISHING_ROD = ITEMS.register("corrupted_fishing_rod",
            () -> new net.texugrosso.cocytus.item.custom.CorruptedFishingRodItem(
                    new Item.Properties().durability(400)
            ));

    public static final DeferredItem<Item> FISH_SPINE = ITEMS.register("fish_spine",
            () -> new net.texugrosso.cocytus.item.custom.FishSpineItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        ARMOR_MATERIALS.register(eventBus);
    }
}