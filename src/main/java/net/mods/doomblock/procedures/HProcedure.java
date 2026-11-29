package net.mods.doomblock.procedures;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.LootTable;

@EventBusSubscriber
public class HProcedure {
	@SubscribeEvent
	public static void onLootTableLoad(LootTableLoadEvent event) {
	    ResourceLocation id = event.getName();
	
	    if (id.getNamespace().equals("minecraft") && id.getPath().startsWith("chests/village/")) {
	        ResourceKey<LootTable> lootKey = ResourceKey.create(
	            Registries.LOOT_TABLE,
	            ResourceLocation.parse("doom_block:chests/doom")
	        );
	
	        LootPool pool = LootPool.lootPool()
	            .add(NestedLootTable.lootTableReference(lootKey))
	            .setRolls(ConstantValue.exactly(1))
				.build();
	
	        event.getTable().addPool(pool);
	    }
	}
}
