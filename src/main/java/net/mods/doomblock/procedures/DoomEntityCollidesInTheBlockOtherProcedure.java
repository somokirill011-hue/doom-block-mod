package net.mods.doomblock.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;

import net.mods.doomblock.inits.DoomBlockModBlocks;

public class DoomEntityCollidesInTheBlockOtherProcedure {
    public static class Invisible {
        public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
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
    }

    public static class Fire {
		public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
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
		
		private static boolean getBoolProperty(BlockState state, Block block, String name) {
		    Property<?> prop = block.getStateDefinition().getProperty(name);
		    if (prop instanceof BooleanProperty boolProp) {
		        return state.getValue(boolProp);
		    }
		    return false;
		}
    }
}
