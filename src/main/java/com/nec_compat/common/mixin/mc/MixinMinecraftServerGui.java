package com.nec_compat.common.mixin.mc;

import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.gui.MinecraftServerGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftServerGui.class)
public abstract class MixinMinecraftServerGui {

    // 静态目标方法 showFrameFor(DedicatedServer)
    // handler参数顺序：原版入参 DedicatedServer 在前，CallbackInfoReturnable放在最后！
    @Inject(
            method = "showFrameFor",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void onShowFrameForHead(DedicatedServer dedicatedServer, CallbackInfoReturnable<MinecraftServerGui> cir) {
        // 头部直接拦截，设置返回null，取消原版执行
        cir.setReturnValue(null);
        cir.cancel();
    }
}
