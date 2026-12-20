package com.example.jumpenchant.mixin;

import com.example.jumpenchant.JumpEnchanter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class JumpEnchantLivingEntityMixin {
    @Inject(method = "jump", at = @At("HEAD"))
    private void jumpenchant$onJump(CallbackInfo ci) {
        Object self = this;
        if (self instanceof ServerPlayerEntity player) {
            JumpEnchanter.onJump(player);
        }
    }
}
