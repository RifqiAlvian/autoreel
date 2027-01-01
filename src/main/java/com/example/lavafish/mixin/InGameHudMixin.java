package com.example.lavafish.mixin;

import com.example.lavafish.AutoReel;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "setTitle", at = @At("HEAD"))
    private void lavafish$title(Text title, CallbackInfo ci) {
        AutoReel.onText(title);
    }

    @Inject(method = "setSubtitle", at = @At("HEAD"))
    private void lavafish$subtitle(Text subtitle, CallbackInfo ci) {
        AutoReel.onText(subtitle);
    }
}
