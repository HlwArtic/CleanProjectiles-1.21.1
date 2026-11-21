package com.example.cleanprojectiles.mixin;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {

    // Arrows and snowballs are never drawn (model, shadow, hitbox, glow). Gameplay is untouched.
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void cleanprojectiles$hide(Entity entity, Frustum frustum, double x, double y, double z,
                                       CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof ArrowEntity
                || entity instanceof SpectralArrowEntity
                || entity instanceof SnowballEntity) {
            cir.setReturnValue(false);
        }
    }
}
