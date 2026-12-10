package org.daylight.catify.common.mixin.client;

import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.daylight.catify.common.util.StateStorage;
import org.daylight.catify.common.util.flags.TemporaryFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> {
    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("HEAD")
    )
    public void updateRenderState(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        if((entity instanceof ClientAvatarEntity || entity instanceof LocalPlayer) && state instanceof AvatarRenderState) {
//            System.out.println("Adding from PlayerEntityRenderer: " + state);
//            System.out.println("CURRENTLY_RENDERING_SCREEN_BG: " + TemporaryFlags.CURRENTLY_RENDERING_SCREEN_BG.isSet());
            if(TemporaryFlags.CURRENTLY_RENDERING_SCREEN.isSet() && TemporaryFlags.CURRENTLY_RENDERING_SCREEN.get() == true) {
//                System.out.println("SET NEW -- INVENTORY -- STATE, state " + state + ", uuid " + entity.getStringUUID() + ", entity " + entity);
                StateStorage.inventoryPlayerUUID = entity.getUUID();
            } else {
//                System.out.println("SET NEW STATE, state " + state + ", uuid " + entity.getStringUUID() + ", entity " + entity);
                StateStorage.currentStates.put(state, entity.getUUID());
            }
        }
    }
}
