package com.jjfoox.client.mixin;
import com.jjfoox.client.CameraFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Entity.class)
public class EntityMixin {
 @Inject(method="turn",at=@At("HEAD"),cancellable=true)
 private void dodo$turn(double dx,double dy,CallbackInfo ci){if((Object)this==Minecraft.getInstance().player&&CameraFeatures.turn(dx,dy))ci.cancel();}
}
