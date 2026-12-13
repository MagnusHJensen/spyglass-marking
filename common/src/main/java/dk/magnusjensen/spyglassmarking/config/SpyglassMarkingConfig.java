package dk.magnusjensen.spyglassmarking.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.regex.Pattern;

/**
 * Stored in config/ on the server. Clients get everything they need in the mark itself.
 * Registered natively on Forge, and through Forge Config API Port on Fabric.
 */
public final class SpyglassMarkingConfig {
    public static final SpyglassMarkingConfig CONFIG;
    public static final ForgeConfigSpec SPEC;
    private static final Pattern HEX_COLOR = Pattern.compile("#?[0-9a-fA-F]{6}");

    public final ForgeConfigSpec.EnumValue<Visibility> visibleTo;
    public final ForgeConfigSpec.IntValue glowSeconds;
    public final ForgeConfigSpec.ConfigValue<String> glowColor;
    public final ForgeConfigSpec.DoubleValue cooldownSeconds;
    public final ForgeConfigSpec.IntValue maxDistance;

    private SpyglassMarkingConfig(ForgeConfigSpec.Builder builder) {
        visibleTo = builder
            .comment("Who sees a mark. TEAM: the marker and players on their scoreboard team (/team). ALL: every player.")
            .defineEnum("visibleTo", Visibility.TEAM);
        glowSeconds = builder
            .comment("How long a marked mob or player glows, in seconds.")
            .defineInRange("glowSeconds", 5, 1, 300);
        glowColor = builder
            .comment("Glow color as a hex RGB value, like #FF5555 (red).")
            .define("glowColor", "#FF5555", value -> value instanceof String s && HEX_COLOR.matcher(s).matches());
        cooldownSeconds = builder
            .comment("Time a player has to wait between marks, in seconds. 0 disables the cooldown.")
            .defineInRange("cooldownSeconds", 1.0, 0.0, 60.0);
        maxDistance = builder
            .comment("How far away a mob or player can be marked, in blocks.")
            .defineInRange("maxDistance", 128, 8, 512);
    }

    public int glowColorRgb() {
        String value = glowColor.get();
        return Integer.parseInt(value.startsWith("#") ? value.substring(1) : value, 16);
    }

    public enum Visibility {
        TEAM,
        ALL
    }

    static {
        Pair<SpyglassMarkingConfig, ForgeConfigSpec> pair = new ForgeConfigSpec.Builder().configure(SpyglassMarkingConfig::new);
        CONFIG = pair.getLeft();
        SPEC = pair.getRight();
    }
}
