package net.mods.doomblock.world;

import net.minecraft.world.level.material.MapColor;

public final class DoomMapColor {
    public static final MapColor DOOM_FLART = create(63, 0x7F0707);

    private static MapColor create(int id, int color) {
        try {
            var ctor = MapColor.class.getDeclaredConstructor(int.class, int.class);
            ctor.setAccessible(true);
            return (MapColor) ctor.newInstance(id, color);
        } catch (Exception e) {
            throw new IllegalStateException("Не удалось создать DoomMapColor", e);
        }
    }
}
