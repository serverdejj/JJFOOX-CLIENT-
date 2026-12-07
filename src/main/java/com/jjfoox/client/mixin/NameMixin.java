package com.jjfoox.client.mixin;
import com.jjfoox.client.CameraFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(EntityRenderer.class)
public class NameMixin {
 @Inject(method="extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V",at=@At("TAIL"))
 private void dodo$name(Entity e,EntityRenderState state,float tick,CallbackInfo ci){Minecraft c=Minecraft.getInstance();if(CameraFeatures.nameEnabled&&e==c.player&&!c.options.getCameraType().isFirstPerson()&&!c.options.hideGui){state.nameTag=e.getDisplayName();state.nameTagAttachment=new Vec3(0,e.getBbHeight()+.25,0);}}
}
