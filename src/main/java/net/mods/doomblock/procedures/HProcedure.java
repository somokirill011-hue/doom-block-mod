package net.mods.doomblock.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;

public class HProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (!(world instanceof ServerLevel serverLevel))
            return;

        BlockPos pos = BlockPos.containing(x, y, z);

        // Правильный способ создать ResourceLocation в NeoForge 1.21.1
        ResourceLocation villageLoc = ResourceLocation.parse("minecraft:village");
        TagKey<Structure> villageTag = TagKey.create(Registries.STRUCTURE, villageLoc);

        StructureStart start = serverLevel.structureManager().getStructureWithPieceAt(pos, villageTag);

        if (start != null && start.isValid()) {
            serverLevel.setBlock(pos, Blocks.CHEST.defaultBlockState(), 3);

            if (serverLevel.getBlockEntity(pos) instanceof RandomizableContainerBlockEntity container) {
                ResourceLocation lootLoc = ResourceLocation.parse("doom_block:chests/doom");
                ResourceKey<net.minecraft.world.level.storage.loot.LootTable> lootTableKey =
                    ResourceKey.create(Registries.LOOT_TABLE, lootLoc);

                container.setLootTable(lootTableKey, serverLevel.getRandom().nextLong());
            }
        }
    }
}
