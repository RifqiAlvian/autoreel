package com.example.lavafish;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.Locale;
import java.util.function.IntConsumer;

public class ConfigScreen extends Screen {
    private static final int W = 220, H = 150;

    public ConfigScreen() {
        super(Text.literal("Auto Reel"));
    }

    @Override
    protected void init() {
        Config c = Config.get();
        int x = (width - W) / 2 + 12, y = (height - H) / 2;
        int w = W - 24;

        addDrawableChild(ButtonWidget.builder(status(), b -> {
            c.enabled = !c.enabled;
            b.setMessage(status());
        }).dimensions(x, y + 32, w, 20).build());

        addDrawableChild(new DelaySlider(x, y + 58, w, "Jeda tarik", c.reelTicks, 0, 60, v -> c.reelTicks = v));
        addDrawableChild(new DelaySlider(x, y + 82, w, "Jeda lempar", c.recastTicks, 5, 100, v -> c.recastTicks = v));

        addDrawableChild(ButtonWidget.builder(Text.literal("Selesai"), b -> close())
                .dimensions(x, y + 118, w, 20).build());
    }

    private static Text status() {
        return Text.literal(Config.get().enabled ? "Status: §aAKTIF" : "Status: §cMATI");
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.renderBackground(ctx, mouseX, mouseY, delta);
        int x = (width - W) / 2, y = (height - H) / 2;
        ctx.fill(x, y, x + W, y + H, 0xE0141A22);
        ctx.fill(x, y, x + W, y + 3, 0xFFFF8A1F); // garis oranye lava
        ctx.drawBorder(x, y, W, H, 0xFF2C3642);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, y + 13, 0xFFFFB15C);
    }

    @Override
    public void close() {
        Config.save();
        super.close();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private static class DelaySlider extends SliderWidget {
        private final String label;
        private final int min, max;
        private final IntConsumer setter;

        DelaySlider(int x, int y, int w, String label, int start, int min, int max, IntConsumer setter) {
            super(x, y, w, 20, Text.empty(), Math.max(0, Math.min(1, (start - min) / (double) (max - min))));
            this.label = label;
            this.min = min;
            this.max = max;
            this.setter = setter;
            updateMessage();
        }

        private int ticks() {
            return (int) Math.round(min + value * (max - min));
        }

        @Override
        protected void updateMessage() {
            setMessage(Text.literal(String.format(Locale.ROOT, "%s: %.2f detik", label, ticks() / 20.0)));
        }

        @Override
        protected void applyValue() {
            setter.accept(ticks());
        }
    }
}
