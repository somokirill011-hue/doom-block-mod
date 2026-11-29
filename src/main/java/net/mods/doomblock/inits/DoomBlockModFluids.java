package net.mods.doomblock.inits;

import java.util.function.Supplier;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.mods.doomblock.DoomBlockMod;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class DoomBlockModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, DoomBlockMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> DOOM_FLART = REGISTRY.register("doom_flart", () -> new net.mods.doomblock.fluid.DoomFlartFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_DOOM_FLART = REGISTRY.register("flowing_doom_flart", () -> new net.mods.doomblock.fluid.DoomFlartFluid.Flowing());

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(DOOM_FLART.get(), ChunkSectionLayer.TRANSLUCENT);
			ItemBlockRenderTypes.setRenderLayer(FLOWING_DOOM_FLART.get(), ChunkSectionLayer.TRANSLUCENT);
		}
	}
}
