/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mods.doomblock.inits;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.mods.doomblock.DoomBlockMod;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

public class DoomBlockModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, DoomBlockMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SNOW_ONE_BLOCK = REGISTRY.register("snow_one_block", () -> new SimpleParticleType(false));
}