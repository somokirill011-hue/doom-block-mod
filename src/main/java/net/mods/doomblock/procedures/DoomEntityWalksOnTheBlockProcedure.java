package net.mods.doomblock.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.server.level.ServerLevel;

import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlocksList;

public class DoomEntityWalksOnTheBlockProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        BlockPos pos = BlockPos.containing(x, y, z);
        BlockState currentState = world.getBlockState(pos);
        Block block = currentState.getBlock();

        if (!DoomBlocksList.isDoomBlock(block))
            return;

        if (!(world instanceof ServerLevel _serverLevel))
            return;

        if (!_serverLevel.getGameRules().getBoolean(DoomBlockModGameRules.THE_BLOCK_KILLS_THE_ENTITY))
            return;

        Property<?> propTouch = block.getStateDefinition().getProperty("killing_with_a_touch");
        Property<?> propKill = block.getStateDefinition().getProperty("kill");

        if (!(propTouch instanceof BooleanProperty) || !(propKill instanceof BooleanProperty))
            return;

        boolean shouldKill = currentState.getValue((BooleanProperty) propKill)
                          || currentState.getValue((BooleanProperty) propTouch);

        if (shouldKill) {
            entity.hurt(new DamageSource(
                _serverLevel.registryAccess()
                    .lookupOrThrow(Registries.DAMAGE_TYPE)
                    .getOrThrow(DamageTypes.GENERIC_KILL)
            ), 500.0F);
        }
    }
}
