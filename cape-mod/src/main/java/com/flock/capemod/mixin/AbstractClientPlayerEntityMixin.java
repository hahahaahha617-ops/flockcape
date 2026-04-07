package com.flock.capemod.mixin;

import com.flock.capemod.CapeManager;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin {

    @Inject(method = "getSkinTextures", at = @At("RETURN"), cancellable = true)
    private void flockCapes$modifySkinTextures(CallbackInfoReturnable<SkinTextures> cir) {
        AbstractClientPlayerEntity self = (AbstractClientPlayerEntity)(Object) this;

        if (!CapeManager.isPlayerWhitelisted(self.getUuid())) return;
        if (!CapeManager.hasCustomCape()) return;

        Identifier capeTexture = CapeManager.getCurrentCapeTexture();
        if (capeTexture == null) return;

        SkinTextures original = cir.getReturnValue();
        SkinTextures modified = new SkinTextures(
                original.texture(),
                original.textureUrl(),
                capeTexture,
                capeTexture,
                original.model(),
                original.secure()
        );
        cir.setReturnValue(modified);
    }
}
