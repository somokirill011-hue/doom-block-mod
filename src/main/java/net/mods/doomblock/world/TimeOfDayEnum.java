package net.mods.doomblock.world;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.ServerClockManager;

public enum TimeOfDayEnum {
    MIDNIGHT("doom_block.enum.time_of_day.midnight", 18000),
    HALLOWEEN_NIGHT("doom_block.enum.time_of_day.halloween_night", 21000),
    QUIET_MORNING("doom_block.enum.time_of_day.quiet_morning", 0),
    DAY("doom_block.enum.time_of_day.day", 3000),
    NOON("doom_block.enum.time_of_day.noon", 6000),
    AFTER_NOON("doom_block.enum.time_of_day.after_noon", 9000),
    TWILIGHT("doom_block.enum.time_of_day.twilight", 12000),
    DEEP_TWILIGHT("doom_block.enum.time_of_day.deep_twilight", 15000);

    private final String translationKey;
    private final int tickValue;

    TimeOfDayEnum(String translationKey, int tickValue) {
        this.translationKey = translationKey;
        this.tickValue = tickValue;
    }

    public String getTranslationKey() {
        return translationKey;
    }

    public int getTickValue() {
        return tickValue;
    }

    public Component getDisplayName() {
        return Component.translatable(this.translationKey);
    }

	public void applyTo(Level world) {
	    if (world instanceof ServerLevel level) {
	        ServerClockManager _clockManager = level.getServer().clockManager();
			Optional<Holder<WorldClock>> _clock = level.dimensionType().defaultClock();
			if (_clock.isPresent())
				_clockManager.setTotalTicks(_clock.get(), tickValue);
	    }
	}

	public static TimeOfDayEnum fromTickValue(int tickValue) {
	    for (TimeOfDayEnum t : values()) {
	        if (t.tickValue == tickValue) {
	            return t;
	        }
	    }
	    return null;
	}
}
