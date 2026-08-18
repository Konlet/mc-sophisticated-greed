package dev.mikemoe.sophisticatedgreed;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FabricGreedConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static int maxBackpacks = 1;

    private FabricGreedConfig() {
    }

    public static void load() {
        Path configFile = FabricLoader.getInstance().getConfigDir().resolve("sophisticated_greed.json");
        try {
            if (Files.notExists(configFile)) {
                JsonObject json = new JsonObject();
                json.addProperty("maxBackpacks", 1);
                Files.createDirectories(configFile.getParent());
                Files.writeString(configFile, GSON.toJson(json));
                maxBackpacks = 1;
                return;
            }

            JsonObject json = GSON.fromJson(Files.readString(configFile), JsonObject.class);
            int value = json.has("maxBackpacks") ? json.get("maxBackpacks").getAsInt() : 1;
            maxBackpacks = Math.max(1, Math.min(27, value));
        } catch (IOException | RuntimeException exception) {
            SophisticatedGreed.LOGGER.warn("Failed to load Sophisticated Greed config, defaulting to 1 backpack.", exception);
            maxBackpacks = 1;
        }
    }

    public static int maxBackpacks() {
        return maxBackpacks;
    }
}
