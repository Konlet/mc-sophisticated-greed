package dev.mikemoe.sophisticatedgreed;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ForgeGreedConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue MAX_BACKPACKS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        MAX_BACKPACKS = builder
                .comment("Maximum number of Sophisticated Backpacks a player may carry at once.",
                        "Counts the player's inventory, armor, offhand, and any backpack slots added by compatibility mods.")
                .defineInRange("maxBackpacks", 1, 1, 27);
        SPEC = builder.build();
    }

    private ForgeGreedConfig() {
    }

    public static int maxBackpacks() {
        if (!SPEC.isLoaded()) {
            return 1;
        }
        return MAX_BACKPACKS.get();
    }
}
