package com.example.cleanprojectiles.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerWorld.class)
public abstract class ServerWorldMixin {

    // Blocks any small fireball (fire charge) owned by a blaze from entering the world.
    @Inject(method = "spawnEntity", at = @At("HEAD"), cancellable = true)
    private void cleanprojectiles$blockBlazeFireballs(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof SmallFireballEntity fireball && fireball.getOwner() instanceof BlazeEntity) {
            cir.setReturnValue(false);
        }
    }
}
