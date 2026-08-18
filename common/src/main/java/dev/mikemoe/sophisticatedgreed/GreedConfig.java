package dev.mikemoe.sophisticatedgreed;

import java.util.function.IntSupplier;

public final class GreedConfig {
    private static IntSupplier maxBackpacks = () -> 1;

    private GreedConfig() {
    }

    public static void bind(IntSupplier supplier) {
        maxBackpacks = supplier;
    }

    public static int maxBackpacks() {
        return maxBackpacks.getAsInt();
    }
}
