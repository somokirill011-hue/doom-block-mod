/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mods.doomblock.inits;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mods.doomblock.client.particle.SnowOneBlockParticle;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DoomBlockModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(DoomBlockModParticleTypes.SNOW_ONE_BLOCK.get(), SnowOneBlockParticle::provider);
	}
}