package net.mods.doomblock.inits;

import net.minecraft.world.level.gamerules.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import com.mojang.serialization.Codec;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.mods.doomblock.DoomBlockMod;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class DoomBlockModGameRules {
	public static final DeferredRegister<GameRule<?>> REGISTRY = DeferredRegister.create(Registries.GAME_RULE, DoomBlockMod.MODID);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> THE_BLOCK_KILLS_THE_ENTITY = registerBoolean("the_block_kills_the_entity", GameRuleCategory.MOBS, true);

	private static DeferredHolder<GameRule<?>, GameRule<Boolean>> registerBoolean(String registryname, GameRuleCategory category, boolean value) {
		return REGISTRY.register(registryname, () -> new GameRule<>(category, GameRuleType.BOOL, BoolArgumentType.bool(), GameRuleTypeVisitor::visitBoolean, Codec.BOOL, b -> b ? 1 : 0, value, FeatureFlagSet.of()));
	}
}
