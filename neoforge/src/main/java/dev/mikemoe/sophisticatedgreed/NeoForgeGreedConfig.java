package dev.mikemoe.sophisticatedgreed;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class NeoForgeGreedConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.IntValue MAX_BACKPACKS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        MAX_BACKPACKS = builder
                .comment("Maximum number of Sophisticated Backpacks a player may carry at once.",
                        "Counts the player's inventory, armor, offhand, and any backpack slots added by compatibility mods.")
                .defineInRange("maxBackpacks", 1, 1, 27);
        SPEC = builder.build();
    }

    private NeoForgeGreedConfig() {
    }

    public static int maxBackpacks() {
        if (!SPEC.isLoaded()) {
            return 1;
        }
        return MAX_BACKPACKS.get();
    }
}
