package com.example.lavafish;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;

import java.util.Locale;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.util.InputUtil;

public final class AutoReel {
    private static int reelIn = -1;  // tick sampai tarik
    private static int recast = -1;  // tick sampai lempar lagi

    private static boolean keyWasDown;

    public static void onText(Text text) {
        if (!Config.get().enabled || text == null || reelIn >= 0 || recast >= 0) return;
        String s = text.getString().toLowerCase(Locale.ROOT);
        if (s.contains("bite!") || s.contains("reel in now")) {
            reelIn = Config.get().reelTicks;
        }
    }

    public static void tick(MinecraftClient client) {
        boolean keyDown = InputUtil.isKeyPressed(client.getWindow().getHandle(), GLFW.GLFW_KEY_N);
        if (keyDown && !keyWasDown && client.player != null && client.currentScreen == null) {
            client.setScreen(new ConfigScreen());
        }
        keyWasDown = keyDown;

        if (!Config.get().enabled) {
            reelIn = recast = -1;
            return;
        }
        if (client.currentScreen != null) return; // jeda saat menu/chat terbuka

        if (reelIn > 0) {
            reelIn--;
        } else if (reelIn == 0) {
            reelIn = -1;
            if (useRod(client)) recast = Config.get().recastTicks;
        } else if (recast > 0) {
            recast--;
        } else if (recast == 0) {
            recast = -1;
            useRod(client);
        }
    }

    private static boolean useRod(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null || client.currentScreen != null) return false;
        Hand hand;
        if (client.player.getMainHandStack().isOf(Items.FISHING_ROD)) hand = Hand.MAIN_HAND;
        else if (client.player.getOffHandStack().isOf(Items.FISHING_ROD)) hand = Hand.OFF_HAND;
        else return false;
        client.interactionManager.interactItem(client.player, hand);
        client.player.swingHand(hand);
        return true;
    }
}
