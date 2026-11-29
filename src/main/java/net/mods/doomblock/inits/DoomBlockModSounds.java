package net.mods.doomblock.inits;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DoomBlockModSounds {
  public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, "doom_block");
  
  public static final DeferredHolder<SoundEvent, SoundEvent> SIRENA = REGISTRY.register("sirena", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("doom_block", "sirena")));
}
