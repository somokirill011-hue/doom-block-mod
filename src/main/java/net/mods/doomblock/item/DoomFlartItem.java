package net.mods.doomblock.item;

import net.mods.doomblock.inits.DoomBlockModFluids;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

public class DoomFlartItem extends BucketItem {
	public DoomFlartItem(Item.Properties properties) {
		super(DoomBlockModFluids.DOOM_FLART.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.RARE));
	}
}