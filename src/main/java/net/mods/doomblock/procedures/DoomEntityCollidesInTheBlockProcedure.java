package net.mods.doomblock.procedures;

import java.util.List;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.inits.DoomBlockModBlocks;
import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlockModParticleTypes;
import net.mods.doomblock.inits.DoomBlocksList;
import net.mods.doomblock.block.CobwebDoomBlock;
import net.mods.doomblock.network.RainDropPacket;
import net.mods.doomblock.network.SnowDropPacket;
import net.mods.doomblock.server.SnowLayersServer;

import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.core.Holder;
import java.util.Optional;
import net.minecraft.world.clock.ServerClockManager;

public class DoomEntityCollidesInTheBlockProcedure {
	private boolean pumpkinSpawned = false;

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC_KILL)), 500.0F);
    }

    public static void executeRed(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
                "fill ~10 ~5 ~10 ~-10 ~5 ~-10 lava"
            );
        }
    }

    public static void executeOrange(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        entity.igniteForSeconds(30);
    }

    public static void executeYellow(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        DoomBlockMod.queueServerWork(10, () -> {
            if (world instanceof ServerLevel _level) {
                LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
                if (entityToSpawn != null) {
                    entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                    _level.addFreshEntity(entityToSpawn);
                }
            }
        });
    }

    public static void executeLime(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 200, 1));
        }
    }

    public static void executeLightBlue(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        entity.setTicksFrozen(300);
    }

    public static void executeCyan(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
                "fill ~3 ~3 ~3 ~-3 ~-3 ~-3 doom_block:cyan_doom"
            );
        }
    }

    public static void executeBlue(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;
 
        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
                "fill ~15 ~15 ~15 ~-15 ~15 ~-15 water"
            );
        }
    }

    public static void executePurple(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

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
        if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 1));
        }
    }

    public static void executePink(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (world instanceof ServerLevel _level) {
            DoomBlockMod.queueServerWork(20, () -> {
                Entity entityToSpawn = EntityTypes.TNT.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.TRIGGERED);
                if (entityToSpawn != null) {
                    entityToSpawn.setYRot(_level.getRandom().nextFloat() * 360F);
                }
            });
        }
    }

    public static void executeWhite(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
                "fill ~5 ~5 ~5 ~-5 ~-5 ~-5 snow_block"
            );
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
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

	public static void executeRain(LevelAccessor world, double x, double y, double z) {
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

	public static void executeSnow(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;

	    if (world.isClientSide())
	        return;

	    if (!(world instanceof ServerLevel _level))
	        return;

	    BlockPos pos = new BlockPos((int) x, (int) y, (int) z);
	    SnowLayersServer.processSnowFall(_level, pos, entity);
	    var packet = new SnowDropPacket(x, y, z);
	    ChunkPos chunkPos = new ChunkPos((int) x >> 4, (int) z >> 4);
	
	    PacketDistributor.sendToPlayersTrackingChunk(
	        _level,
	        chunkPos,
	        packet
	    );
	}
  
  public static void executePumpkin(Level level, BlockPos center, RandomSource random, int radius) {
    int x = center.getX() + random.nextIntBetweenInclusive(-radius, radius);
    int z = center.getZ() + random.nextIntBetweenInclusive(-radius, radius);
    int y = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
    BlockPos spawnPos = new BlockPos(x, y, z);
    List<Block> pumpkins = List.of(Blocks.PUMPKIN, Blocks.CARVED_PUMPKIN, Blocks.JACK_O_LANTERN);
    Block chosen = pumpkins.get(random.nextInt(pumpkins.size()));
    level.setBlockAndUpdate(spawnPos, chosen.defaultBlockState());
  }
  
  public static void executeCobweb(LevelAccessor world, double x, double y, double z, Entity entity) {
    BlockPos pos = BlockPos.containing(x, y, z);
    BlockPos pos1 = BlockPos.containing(x, y + 1.0D, z);
    BlockPos pos12 = BlockPos.containing(x, y + 2.0D, z);
    BlockState state = Blocks.COBWEB.defaultBlockState();
    BlockState currentState = world.getBlockState(pos);
    int flag = 3;
    world.setBlock(pos1, state, flag);
    world.setBlock(pos12, state, flag);
    if (world instanceof ServerLevel) {
      ServerLevel serverLevel = (ServerLevel)world;
      DoomBlockMod.queueServerWork(50, () -> {
            RandomSource rand = serverLevel.getRandom();
            int offsetX = rand.nextIntBetweenInclusive(-5, 5);
            int offsetZ = rand.nextIntBetweenInclusive(-5, 5);
            BlockPos spawnPos = pos.above().offset(offsetX, 0, offsetZ);
            Entity spider = EntityTypes.SPIDER.spawn(serverLevel, spawnPos, EntitySpawnReason.TRIGGERED);
            if (spider != null)
              spider.setYRot(rand.nextFloat() * 360.0F); 
          });
    } 
    if (!world.isClientSide()) {
      boolean killMode = ((Boolean)currentState.getValue((Property)CobwebDoomBlock.KILL)).booleanValue();
      float factor = killMode ? 0.25F : 0.99F;
      Vec3 velocity = entity.getDeltaMovement();
      velocity = velocity.scale(factor);
      entity.setDeltaMovement(velocity);
    } 
  }

	public static void executeNight(LevelAccessor world) {
		if (world instanceof ServerLevel _level) {
			ServerClockManager _clockManager = _level.getServer().clockManager();
			Optional<Holder<WorldClock>> _clock = _level.dimensionType().defaultClock();
			if (_clock.isPresent())
				_clockManager.setTotalTicks(_clock.get(), 18000);
		}
	}
}
