package org.daylight.catify.common.mixin.client;

import net.minecraft.client.gui.screens.Screen;
import org.daylight.catify.common.util.flags.TemporaryFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {
//    @Inject(method = "extractBackground", at = @At("HEAD"))
//    private static void beforeInventoryRenderBg(CallbackInfo ci) {
//        System.out.println("Set bg true");
//        TemporaryFlags.CURRENTLY_RENDERING_SCREEN_BG.set(true);
//    }
//
//    @Inject(method = "extractBackground", at = @At("TAIL"))
//    private static void afterInventoryRenderBg(CallbackInfo ci) {
//        TemporaryFlags.CURRENTLY_RENDERING_SCREEN_BG.clear();
//    }
//
//    @Inject(method = "extractRenderState", at = @At("HEAD"))
//    private static void beforeInventoryRender(CallbackInfo ci) {
//        System.out.println("Set main true");
//        TemporaryFlags.CURRENTLY_RENDERING_SCREEN_MAIN.set(true);
//    }
//
//    @Inject(method = "extractRenderState", at = @At("TAIL"))
//    private static void afterInventoryRender(CallbackInfo ci) {
//        TemporaryFlags.CURRENTLY_RENDERING_SCREEN_MAIN.clear();
//    }
}
