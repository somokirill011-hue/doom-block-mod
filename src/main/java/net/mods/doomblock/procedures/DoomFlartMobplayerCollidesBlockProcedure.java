package net.mods.doomblock.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

public class DoomFlartMobplayerCollidesBlockProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 500);
	}
}