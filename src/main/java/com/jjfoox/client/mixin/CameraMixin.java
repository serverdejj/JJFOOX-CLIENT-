package com.jjfoox.client.mixin;
import com.jjfoox.client.CameraFeatures;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
@Mixin(Camera.class)
public class CameraMixin {
 @ModifyArgs(method="setup",at=@At(value="INVOKE",target="Lnet/minecraft/client/Camera;setRotation(FF)V"))
 private void dodo$orbit(Args args){if(CameraFeatures.orbit){args.set(0,CameraFeatures.yaw);args.set(1,CameraFeatures.pitch);}}
}
