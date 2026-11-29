package net.mods.doomblock.procedures;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.inits.DoomBlockModBlocks;
import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlockModParticleTypes;
import net.mods.doomblock.inits.DoomBlocksList;
import net.mods.doomblock.network.RainDropPacket;
import net.mods.doomblock.network.SnowDropPacket;

import java.util.List;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.particles.ParticleTypes;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.server.permissions.LevelBasedPermissionSet;

public class DoomEntityCollidesInTheBlockProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        BlockPos pos = BlockPos.containing(x, y, z);
        BlockState currentState = world.getBlockState(pos);
        Block block = currentState.getBlock();

        if (!DoomBlocksList.isDoomBlock(block))
            return;

        if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(DoomBlockModGameRules.THE_BLOCK_KILLS_THE_ENTITY.get())))
            return;

        Property<?> propTouch = block.getStateDefinition().getProperty("killing_with_a_touch");
        Property<?> propKill = block.getStateDefinition().getProperty("kill");

        if (!(propTouch instanceof BooleanProperty) || !(propKill instanceof BooleanProperty))
            return;

        boolean shouldKill = currentState.getValue((BooleanProperty) propKill)
                          || currentState.getValue((BooleanProperty) propTouch);

        if (shouldKill) {
            entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC_KILL)), 500.0F);
        }
    }

    public static void executeRed(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.RED_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.RED_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "fill ~10 ~5 ~10 ~-10 ~5 ~-10 lava"
            );
        }
    }

    public static void executeOrange(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.ORANGE_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.ORANGE_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        entity.igniteForSeconds(30);
    }

    public static void executeYellow(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.YELLOW_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.YELLOW_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        DoomBlockMod.queueServerWork(10, () -> {
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));;
				_level.addFreshEntity(entityToSpawn);
			}
        });
    }

    public static void executeLime(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.LIME_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.LIME_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 200, 1));
        }
    }

    public static void executeLightBlue(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.LIGHT_BLUE_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.LIGHT_BLUE_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        entity.setTicksFrozen(300);
    }

    public static void executeCyan(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.CYAN_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.CYAN_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "fill ~3 ~3 ~3 ~-3 ~-3 ~-3 doom_block:cyan_doom"
            );
        }
    }

    public static void executeBlue(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.BLUE_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.BLUE_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "fill ~15 ~15 ~15 ~-15 ~15 ~-15 water"
            );
        }
    }

    public static void executePurple(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockPos pos = BlockPos.containing(x, y, z);
        BlockState state = world.getBlockState(pos);

        if (!state.is(DoomBlockModBlocks.PURPLE_DOOM.get())) return;

        Property<?> prop = DoomBlockModBlocks.PURPLE_DOOM.get().getStateDefinition().getProperty("kill");
        boolean isLethal = false;
        if (prop instanceof BooleanProperty bp) {
            isLethal = state.getValue(bp);
        }

        if (!isLethal) return;

        entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 500);

        if (world instanceof ServerLevel serverLevel) {
            startDoomRadiusLoop(serverLevel, x, y, z, 600, entity);
        }
    }

    private static void startDoomRadiusLoop(ServerLevel level, double centerX, double centerY, double centerZ, int remainingTicks, Entity source) {
        doOneStepOfDoom(level, centerX, centerY, centerZ, remainingTicks, source);
    }

    private static void doOneStepOfDoom(ServerLevel level, double centerX, double centerY, double centerZ, int remainingTicks, Entity source) {
        if (remainingTicks <= 0) return;

        double radius = 15.0;
        AABB searchBox = new AABB(
            centerX - radius, centerY - radius, centerZ - radius,
            centerX + radius, centerY + radius, centerZ + radius
        );

        List<Entity> entitiesInRange = level.getEntities(
            source,
            searchBox,
            e -> !e.equals(source)
        );

        int killedThisStep = 0;
        int maxTargetsPerStep = 2;

        for (Entity target : entitiesInRange) {
            if (killedThisStep >= maxTargetsPerStep) break;
            target.hurt(new DamageSource(level.holderOrThrow(DamageTypes.GENERIC)), 500);
            killedThisStep++;
        }

        DoomBlockMod.queueServerWork(5, () -> {
            doOneStepOfDoom(level, centerX, centerY, centerZ, remainingTicks - 5, source);
        });
    }

    public static void executeMagenta(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.MAGENTA_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.MAGENTA_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 1));
        }
    }

    public static void executePink(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.PINK_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.PINK_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (world instanceof ServerLevel _level) {
            DoomBlockMod.queueServerWork(20, () -> {
                Entity entityToSpawn = EntityType.TNT.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.TRIGGERED);
                if (entityToSpawn != null) {
                    entityToSpawn.setYRot(_level.getRandom().nextFloat() * 360F);
                }
            });
        }
    }

    public static void executeWhite(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        BlockState currentState = world.getBlockState(BlockPos.containing(x, y, z));
        BlockState targetState = DoomBlockModBlocks.WHITE_DOOM.get().defaultBlockState();
        
        Property<?> prop = DoomBlockModBlocks.WHITE_DOOM.get().getStateDefinition().getProperty("kill");
        if (prop instanceof BooleanProperty bp) {
            targetState = targetState.setValue(bp, true);
        }

        if (!currentState.equals(targetState)) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "fill ~5 ~5 ~5 ~-5 ~-5 ~-5 snow_block"
            );
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "fill ~5 ~6 ~5 ~-5 ~6 ~-5 snow"
            );
        }
    }

    public static void executeInvisible(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (!(entity instanceof LivingEntity living))
            return;

        BlockPos pos = BlockPos.containing(x, y, z);
        BlockState state = world.getBlockState(pos);
        Block block = state.getBlock();

        if (block != DoomBlockModBlocks.INVISIBLE_DOOM.get()) {
            living.removeEffect(MobEffects.INVISIBILITY);
            return;
        }

        boolean isKillActive = getBoolProperty(state, block, "kill");
        boolean isTouchActive = getBoolProperty(state, block, "killing_with_a_touch");

        if (isKillActive || isTouchActive) {
            if (!world.isClientSide()) {
                living.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, Integer.MAX_VALUE, 0, false, false));
            }
        } else {
            living.removeEffect(MobEffects.INVISIBILITY);
        }
    }

    private static boolean getBoolProperty(BlockState state, Block block, String name) {
        Property<?> prop = block.getStateDefinition().getProperty(name);
        if (prop instanceof BooleanProperty boolProp) {
            return state.getValue(boolProp);
        }
        return false;
    }

	public static void executeFire(LevelAccessor world, double x, double y, double z, Entity entity) {
	    BlockPos pos = new BlockPos((int) x, (int) y, (int) z);
	    BlockState state = world.getBlockState(pos);
	    Block block = state.getBlock();
	
	    boolean isKillActive = getBoolProperty(state, block, "kill");
	    boolean isTouchActive = getBoolProperty(state, block, "killing_with_a_touch");
	
	    if (!isKillActive) {
	        return;
	    }
	
	    entity.igniteForTicks(1);
	
	    java.util.Random random = new java.util.Random();
	    int particleCount = 12;
	
	    for (int i = 0; i < particleCount; i++) {
	        double spawnY = y + (random.nextDouble() * 1.2);
	        double heightFromBase = spawnY - y;
	        double spreadFactor = heightFromBase * 0.8;
	
	        double offsetX = (random.nextDouble() * (1.0 + spreadFactor)) - (0.5 + (spreadFactor * 0.5));
	        double offsetZ = (random.nextDouble() * (1.0 + spreadFactor)) - (0.5 + (spreadFactor * 0.5));
	
	        double velocityY = 1.5 + (random.nextDouble() * 1.5);
	
	        double velocityX = (random.nextDouble() * (0.2 + spreadFactor)) - (0.1 + (spreadFactor * 0.1));
	        double velocityZ = (random.nextDouble() * (0.2 + spreadFactor)) - (0.1 + (spreadFactor * 0.1));
	
	        world.addParticle(
	            net.minecraft.core.particles.ParticleTypes.FLAME,
	            x + offsetX,
	            spawnY,
	            z + offsetZ,
	            velocityX,
	            velocityY,
	            velocityZ
	        );
	    }
	}

	public static void executeRaining(LevelAccessor world, double x, double y, double z) {
	    if (!(world instanceof net.minecraft.world.level.Level _level) || _level.isClientSide()) {
	        return;
	    }

	    _level.playSound(
	        null,
	        new BlockPos((int) x, (int) y, (int) z),
	        SoundEvents.WEATHER_RAIN,
	        SoundSource.NEUTRAL,
	        1, 1
	    );
	
	    var packet = new RainDropPacket(x, y, z);

	    ChunkPos chunkPos = new ChunkPos((int) x >> 4, (int) z >> 4);
	
	    PacketDistributor.sendToPlayersTrackingChunk(
	        (net.minecraft.server.level.ServerLevel) _level,
	        chunkPos,
	        packet
	    );
	}

	public static void executeSnowing(LevelAccessor world, double x, double y, double z) {
	    if (!(world instanceof net.minecraft.world.level.Level _level) || _level.isClientSide()) {
	        return;
	    }
	
	    var packet = new SnowDropPacket(x, y, z);

	    ChunkPos chunkPos = new ChunkPos((int) x >> 4, (int) z >> 4);

	    PacketDistributor.sendToPlayersTrackingChunk(
	        (net.minecraft.server.level.ServerLevel) _level,
	        chunkPos,
	        packet
	    );
	}
}
