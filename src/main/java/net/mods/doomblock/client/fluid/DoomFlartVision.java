package net.mods.doomblock.client.fluid;

import net.mods.doomblock.inits.DoomBlockModFluidTypes;
import net.mods.doomblock.inits.DoomBlockModFluids;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;

@EventBusSubscriber(Dist.CLIENT)
public class DoomFlartVision {
	@SubscribeEvent
	public static void registerRegisterFluidModels(RegisterFluidModelsEvent event) {
		event.register(new FluidModel.Unbaked(new Material(Identifier.parse("doom_block:block/doomflart_a")), new Material(Identifier.parse("doom_block:block/doomflart_a")), null, null), DoomBlockModFluids.DOOM_FLART, DoomBlockModFluids.FLOWING_DOOM_FLART);
	}

	@SubscribeEvent
	public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
		event.registerFluidType(new IClientFluidTypeExtensions() {
		}, DoomBlockModFluidTypes.DOOM_FLART_TYPE);
	}
}
