package net.mods.doomblock.client.fluid;

import net.minecraft.resources.ResourceLocation;
import net.mods.doomblock.inits.DoomBlockModFluidTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;

@EventBusSubscriber(Dist.CLIENT)
public class DoomFlartVision {
  @SubscribeEvent
  public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
    event.registerFluidType(new IClientFluidTypeExtensions() {
          private static final ResourceLocation STILL_TEXTURE = ResourceLocation.parse("doom_block:block/doomflart_a");
          
          private static final ResourceLocation FLOWING_TEXTURE = ResourceLocation.parse("doom_block:block/doomflart_a");
          
          public ResourceLocation getStillTexture() {
            return STILL_TEXTURE;
          }
          
          public ResourceLocation getFlowingTexture() {
            return FLOWING_TEXTURE;
          }
        }, DoomBlockModFluidTypes.DOOM_FLART_TYPE.get());
  }
}
