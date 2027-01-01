package com.example.lavafish;

import com.google.gson.Gson;
import net.minecraft.client.MinecraftClient;

import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    public boolean enabled = true;
    public int reelTicks = 4;    // 20 tick = 1 detik
    public int recastTicks = 20;

    private static Config instance;

    private static Path file() {
        return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("autoreel.json");
    }

    public static Config get() {
        if (instance == null) {
            try {
                instance = new Gson().fromJson(Files.readString(file()), Config.class);
            } catch (Exception ignored) {
                // belum ada file atau rusak: pakai default
            }
            if (instance == null) instance = new Config();
        }
        return instance;
    }

    public static void save() {
        try {
            Files.createDirectories(file().getParent());
            Files.writeString(file(), new Gson().toJson(get()));
        } catch (Exception e) {
            System.err.println("[AutoReel] Gagal menyimpan: " + e);
        }
    }
}
