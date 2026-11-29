package net.mods.doomblock.inits;

import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.mods.doomblock.inits.DoomBlockModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;

public class DoomBlocksList {
    private static final Set<Block> DOOM_BLOCKS = Set.of(
        DoomBlockModBlocks.DOOM.get(),
        DoomBlockModBlocks.RED_DOOM.get(),
        DoomBlockModBlocks.ORANGE_DOOM.get(),
        DoomBlockModBlocks.YELLOW_DOOM.get(),
        DoomBlockModBlocks.LIME_DOOM.get(),
        DoomBlockModBlocks.LIGHT_BLUE_DOOM.get(),
        DoomBlockModBlocks.BLUE_DOOM.get(),
        DoomBlockModBlocks.PURPLE_DOOM.get(),
        DoomBlockModBlocks.MAGENTA_DOOM.get(),
        DoomBlockModBlocks.PINK_DOOM.get(),
        DoomBlockModBlocks.WHITE_DOOM.get(),
        DoomBlockModBlocks.INVISIBLE_DOOM.get(),
        DoomBlockModBlocks.FIRE_DOOM.get(),
        DoomBlockModBlocks.RAINING_DOOM.get(),
        DoomBlockModBlocks.SNOWING_DOOM.get(),
        DoomBlockModBlocks.COBWEB_DOOM.get(),
        DoomBlockModBlocks.NIGHT_DOOM.get(),
        DoomBlockModBlocks.PUMPKIN_DOOM.get()
    );

    public static boolean isDoomBlock(Block block) {
        return DOOM_BLOCKS.contains(block);
    }

    public static boolean matchesDoomType(Block block, String type) {
        if (!isDoomBlock(block)) {
            return false;
        }

        var loc = BuiltInRegistries.BLOCK.getKey(block);
        if (loc == null) {
            return false;
        }

        String path = loc.getPath();
        return path.equals(type);
    }
}
