package com.jjfoox.client.mixin;
import com.jjfoox.client.CameraFeatures;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(GameRenderer.class)
public class FovMixin {
 private float dodo$factor=1;
 private long dodo$last=0;
 @Inject(method="getFov",at=@At("RETURN"),cancellable=true)
 private void dodo$zoom(Camera camera,float tick,boolean changing,CallbackInfoReturnable<Float> cir){if(!changing)return;long now=System.nanoTime();float dt=dodo$last==0?.016f:Math.min(.1f,(now-dodo$last)/1e9f);dodo$last=now;float target=CameraFeatures.zoom?CameraFeatures.zoomPercent/100f:1f;dodo$factor+=(target-dodo$factor)*(1-(float)Math.exp(-16*dt));cir.setReturnValue(cir.getReturnValue()*dodo$factor);}
}
