package net.mods.doomblock.inits;

import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.mods.doomblock.DoomBlockMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleType;
import net.neoforged.neoforge.registries.DeferredHolder;

public class DoomBlockModParticles {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, DoomBlockMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SNOW_ONE_BLOCK = REGISTRY.register("snow_one_block", () -> new SimpleParticleType(false));
}