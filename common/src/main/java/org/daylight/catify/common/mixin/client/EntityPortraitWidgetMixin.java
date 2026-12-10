package org.daylight.catify.common.mixin.client;

import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import org.daylight.catify.common.util.flags.TemporaryFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPortraitWidget.class)
public class EntityPortraitWidgetMixin {
    @Inject(method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFFLnet/minecraft/client/renderer/entity/state/EntityRenderState;)V", at = @At("HEAD"))
    private static void beforeInventoryRender1(CallbackInfo ci) {
        TemporaryFlags.CURRENTLY_RENDERING_SCREEN.set(true);
    }

    @Inject(method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFLnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private static void beforeInventoryRender2(CallbackInfo ci) {
        TemporaryFlags.CURRENTLY_RENDERING_SCREEN.set(true);
    }

    @Inject(method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFFLnet/minecraft/client/renderer/entity/state/EntityRenderState;)V", at = @At("TAIL"))
    private static void afterInventoryRender1(CallbackInfo ci) {
        TemporaryFlags.CURRENTLY_RENDERING_SCREEN.clear();
    }

    @Inject(method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFLnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private static void afterInventoryRender2(CallbackInfo ci) {
        TemporaryFlags.CURRENTLY_RENDERING_SCREEN.clear();
    }
}
