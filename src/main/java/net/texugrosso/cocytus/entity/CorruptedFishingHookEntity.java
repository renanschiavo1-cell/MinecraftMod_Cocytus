package net.texugrosso.cocytus.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.texugrosso.cocytus.item.ModItems;

public class CorruptedFishingHookEntity extends FishingHook {

    private int tempoAteFisgar = 0;
    private boolean fisgou = false;
    private int tempoFisgado = 0;

    public CorruptedFishingHookEntity(EntityType<? extends FishingHook> entityType, Level level) {
        super(entityType, level);
    }

    public CorruptedFishingHookEntity(Player player, Level level, int luck, int lureSpeed) {
        super(ModEntities.CORRUPTED_FISHING_HOOK.get(), level);
        this.setOwner(player);
        player.fishing = this;

        float f = player.getXRot();
        float f1 = player.getYRot();
        float f2 = net.minecraft.util.Mth.cos(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f3 = net.minecraft.util.Mth.sin(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f4 = -net.minecraft.util.Mth.cos(-f * ((float)Math.PI / 180F));
        float f5 = net.minecraft.util.Mth.sin(-f * ((float)Math.PI / 180F));
        double d0 = player.getX() - (double)f3 * 0.3D;
        double d1 = player.getEyeY();
        double d2 = player.getZ() - (double)f2 * 0.3D;
        this.moveTo(d0, d1, d2, f1, f);
        Vec3 vec3 = new Vec3((double)(-f3), (double)net.minecraft.util.Mth.clamp(-(f5 / f4), -5.0F, 5.0F), (double)(-f2));
        double d3 = vec3.length();
        vec3 = vec3.multiply(0.6D / d3 + 0.5D + this.random.nextGaussian() * 0.0045D, 0.6D / d3 + 0.5D + this.random.nextGaussian() * 0.0045D, 0.6D / d3 + 0.5D + this.random.nextGaussian() * 0.0045D);
        this.setDeltaMovement(vec3);
        this.setYRot((float)(net.minecraft.util.Mth.atan2(vec3.x, vec3.z) * (double)(180F / (float)Math.PI)));
        this.setXRot((float)(net.minecraft.util.Mth.atan2(vec3.y, vec3.horizontalDistance()) * (double)(180F / (float)Math.PI)));
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        BlockPos pos = this.blockPosition();
        FluidState fluidState = this.level().getFluidState(pos);

        if (!fluidState.is(FluidTags.LAVA) && this.level().getFluidState(pos.below()).is(FluidTags.LAVA)) {
            pos = pos.below();
            fluidState = this.level().getFluidState(pos);
        }

        if (fluidState.is(FluidTags.LAVA)) {
            this.setNoGravity(true);
            double surfaceY = pos.getY() + fluidState.getHeight(this.level(), pos) - 0.15;

            if (!this.fisgou) {
                if (this.getY() < surfaceY) {
                    this.setDeltaMovement(0, 0.05, 0);
                } else {
                    this.setDeltaMovement(0, 0, 0);
                    this.setPos(this.getX(), surfaceY, this.getZ());
                }
            }

            if (!this.level().isClientSide) {
                if (this.tempoAteFisgar <= 0 && !this.fisgou) {
                    this.tempoAteFisgar = this.random.nextInt(200) + 100;
                }

                if (this.tempoAteFisgar > 0) {
                    this.tempoAteFisgar--;

                    if (this.tempoAteFisgar > 0 && this.tempoAteFisgar < 40) {
                        float mathAngle = (float)this.tempoAteFisgar * (float)Math.PI * 0.1F;
                        float distance = (float)(this.tempoAteFisgar * this.tempoAteFisgar) * 0.002F;
                        float pX = (float)this.getX() + net.minecraft.util.Mth.sin(mathAngle) * distance;
                        float pZ = (float)this.getZ() + net.minecraft.util.Mth.cos(mathAngle) * distance;
                        float pY = (float)this.getY();

                        if (this.level() instanceof ServerLevel serverLevel) {
                            serverLevel.sendParticles(ParticleTypes.SMOKE, pX, pY, pZ, 1, 0, 0, 0, 0);
                            serverLevel.sendParticles(ParticleTypes.FLAME, pX, pY, pZ, 1, 0, 0, 0, 0);
                        }
                    }

                    if (this.tempoAteFisgar <= 0) {
                        this.fisgou = true;
                        this.tempoFisgado = 0;
                        this.setDeltaMovement(0, -0.2, 0);
                        this.playSound(SoundEvents.LAVA_EXTINGUISH, 0.5f, 1.0f);

                        if (this.level() instanceof ServerLevel serverLevel) {
                            serverLevel.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 0.2, this.getZ(), 10, 0.1, 0.1, 0.1, 0.2);
                        }
                    }
                }

                if (this.fisgou) {
                    this.tempoFisgado++;
                    if (this.tempoFisgado > 40) {
                        this.fisgou = false;
                        this.tempoAteFisgar = 0;
                    }
                }
            } else {
                if (this.fisgou && this.random.nextInt(2) == 0) {
                    this.level().addParticle(ParticleTypes.LAVA, this.getX(), this.getY() + 0.2, this.getZ(), 0, 0.1, 0);
                    this.level().addParticle(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.2, this.getZ(), 0, 0.05, 0);
                }
            }
        } else {
            this.setNoGravity(false);
        }
    }

    // A ENTREGA DO LOOT (Roleta com ItemStack)
    @Override
    public int retrieve(ItemStack stack) {
        Player player = this.getPlayerOwner();
        if (player == null) return super.retrieve(stack);

        boolean inLava = this.level().getFluidState(this.blockPosition()).is(FluidTags.LAVA) ||
                this.level().getFluidState(this.blockPosition().below()).is(FluidTags.LAVA);

        if (inLava && !this.level().isClientSide) {
            if (this.fisgou) {
                // AGORA USAMOS ITEMSTACK PARA PODERMOS ADICIONAR DADOS (COMO ENCANTAMENTOS)
                ItemStack stackPescado = new ItemStack(Items.GOLD_NUGGET);

                if (this.level().dimension() == Level.NETHER) {
                    int roleta = this.random.nextInt(100);

                    if (roleta < 10) {
                        // 10% - Escama
                        stackPescado = new ItemStack(ModItems.CORRUPTED_SCALE.get());
                    } else if (roleta < 15) {
                        // 5% - GRANDE PRÉMIO: Livro de Caminhar nas Almas III
                        Holder<Enchantment> soulSpeed = this.level().registryAccess()
                                .registryOrThrow(Registries.ENCHANTMENT)
                                .getHolderOrThrow(Enchantments.SOUL_SPEED);

                        stackPescado = EnchantedBookItem.createForEnchantment(new EnchantmentInstance(soulSpeed, 3));
                    } else if (roleta < 20) {
                        // 5% - Lágrima de Ghast
                        stackPescado = new ItemStack(Items.GHAST_TEAR);
                    } else if (roleta < 30) {
                        // 10% - Ender Pearl
                        stackPescado = new ItemStack(Items.ENDER_PEARL);
                    } else if (roleta < 40) {
                        // 10% - Vara de Blaze
                        stackPescado = new ItemStack(Items.BLAZE_ROD);
                    } else if (roleta < 55) {
                        // 15% - Fungo do Nether
                        stackPescado = new ItemStack(Items.NETHER_WART);
                    } else {
                        // 45% - Quartzo
                        stackPescado = new ItemStack(Items.QUARTZ);
                    }
                }
                else if (this.level().dimension() == Level.OVERWORLD) {
                    int roleta = this.random.nextInt(100);
                    if (roleta < 20) {
                        // 20% - O peixe morto cozido! Dá de 2 a 5 espinhas de uma vez.
                        stackPescado = new ItemStack(ModItems.FISH_SPINE.get(), this.random.nextInt(4) + 2);
                    } else if (roleta < 50) {
                        // 30%
                        stackPescado = new ItemStack(Items.MAGMA_CREAM);
                    } else if (roleta < 90) {
                        // 40%
                        stackPescado = new ItemStack(Items.OBSIDIAN);
                    } else {
                        // 10%
                        stackPescado = new ItemStack(Items.GOLD_INGOT);
                    }
                }

                // Cria o item no mundo (usando o stackPescado) com o escudo anti-fogo
                ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY() + 0.5, this.getZ(), stackPescado);
                itemEntity.setInvulnerable(true);

                // Faz o item voar para o jogador
                double d0 = player.getX() - this.getX();
                double d1 = player.getY() - this.getY();
                double d2 = player.getZ() - this.getZ();
                itemEntity.setDeltaMovement(d0 * 0.1D, d1 * 0.1D + Math.sqrt(Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2)) * 0.08D, d2 * 0.1D);
                this.level().addFreshEntity(itemEntity);

                // Dá bolinhas de XP
                this.level().addFreshEntity(new ExperienceOrb(this.level(), player.getX(), player.getY() + 0.5D, player.getZ() + 0.5D, this.random.nextInt(10) + 5));
            }

            this.discard();
            return 1;
        }

        return super.retrieve(stack);
    }
}