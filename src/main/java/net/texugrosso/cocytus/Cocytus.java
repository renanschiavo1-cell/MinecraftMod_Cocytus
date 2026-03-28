package net.texugrosso.cocytus;

import net.texugrosso.cocytus.block.ModBlocks;
import net.texugrosso.cocytus.item.ModCreativeTabs;
import net.texugrosso.cocytus.item.ModItems;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.texugrosso.cocytus.entity.ModEntities;
import net.texugrosso.cocytus.entity.CorruptedFishEntity;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;

@Mod(Cocytus.MOD_ID)
public class Cocytus {

    public static final String MOD_ID = "cocytus";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Cocytus(IEventBus modEventBus, ModContainer modContainer) {
        // Regista o setup comum
        modEventBus.addListener(this::commonSetup);

        // Regista todas as nossas gavetas
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModEntities.register(modEventBus);

        // Regista o ouvinte para os atributos de vida do nosso peixe
        modEventBus.addListener(this::registerAttributes);
        modEventBus.addListener(this::registerSpawnPlacements);

        NeoForge.EVENT_BUS.register(this);
    }

    // Avisa o jogo qual é a vida máxima e a velocidade do peixe
    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CORRUPTED_FISH.get(), CorruptedFishEntity.createAttributes().build());
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Iniciando a descida ao Cocytus...");
    }

    private void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(
                ModEntities.CORRUPTED_FISH.get(),
                SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.OCEAN_FLOOR,
                CorruptedFishEntity::checkFishSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = Cocytus.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    static class ClientModEvents {

        // O REGISTO DO SPRITE DA VARA PESCANDO ("CAST")
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                net.minecraft.client.renderer.item.ItemProperties.register(
                        net.texugrosso.cocytus.item.ModItems.CORRUPTED_FISHING_ROD.get(),
                        net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Cocytus.MOD_ID, "cast"),
                        (stack, level, entity, seed) -> {
                            if (entity == null) {
                                return 0.0F;
                            } else {
                                boolean isMainHand = entity.getMainHandItem() == stack;
                                boolean isOffHand = entity.getOffhandItem() == stack;
                                if (entity.getMainHandItem().getItem() instanceof net.texugrosso.cocytus.item.custom.CorruptedFishingRodItem) {
                                    isOffHand = false;
                                }
                                return (isMainHand || isOffHand) && entity instanceof net.minecraft.world.entity.player.Player player && player.fishing != null ? 1.0F : 0.0F;
                            }
                        }
                );
            });
        }

        // Regista a classe responsável por "pintar" o peixe e a boia no ecrã
        @SubscribeEvent
        public static void registerEntityRenderers(net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(net.texugrosso.cocytus.entity.ModEntities.CORRUPTED_FISH.get(), net.texugrosso.cocytus.client.renderer.CorruptedFishRenderer::new);
            event.registerEntityRenderer(net.texugrosso.cocytus.entity.ModEntities.CORRUPTED_FISHING_HOOK.get(), net.minecraft.client.renderer.entity.FishingHookRenderer::new);
            event.registerEntityRenderer(net.texugrosso.cocytus.entity.ModEntities.FISH_SPINE_ARROW.get(), net.texugrosso.cocytus.client.renderer.FishSpineArrowRenderer::new);
        }

        // Regista o esqueleto do modelo
        @SubscribeEvent
        public static void registerLayerDefinitions(net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(net.texugrosso.cocytus.client.model.CorruptedFishModel.LAYER_LOCATION, net.texugrosso.cocytus.client.model.CorruptedFishModel::createBodyLayer);
        }
    }
}