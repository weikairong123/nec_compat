package com.nec_compat.common.mixin.mc;

import net.minecraft.server.Main;
import net.minecraft.server.dedicated.DedicatedServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public abstract class MixinMain {

    /**
     * 拦截 DedicatedServer#showGui() 调用，直接取消。
     * 不依赖局部变量ordinal，不怕main新增布尔局部变量；
     * 不受GUI类(MinecraftServerGui/DedicatedServerGui)改名影响。
     * 只要服务端还调用showGui()，就生效。
     */
    @Inject(
            method = "main",
            at = @At(
                    value = "INVOKE",
                    target = "net/minecraft/server/dedicated/DedicatedServer.showGui()V"
            ),
            cancellable = true
    )
    private static void blockServerShowGui(CallbackInfo ci) {
        ci.cancel();
    }
}
