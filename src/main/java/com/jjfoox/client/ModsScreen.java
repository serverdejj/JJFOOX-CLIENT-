package com.jjfoox.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ModsScreen extends Screen {
 public ModsScreen(){super(Component.literal("JJFOOX CLIENT"));}
 @Override protected void init(){int w=Math.min(260,width-24);int x=(width-w)/2;int y=height/2-45;for(int i=0;i<JJClient.NAMES.length;i++){final int n=i;addRenderableWidget(Button.builder(label(n),b->{JJClient.enabled[n]=!JJClient.enabled[n];JJClient.save();b.setMessage(label(n));}).bounds(x,y+i*24,w,20).build());}addRenderableWidget(Button.builder(Component.literal("Volver"),b->onClose()).bounds(x,y+104,w,20).build());}
 private Component label(int n){return Component.literal(JJClient.NAMES[n]+"  |  "+(JJClient.enabled[n]?"ACTIVADO":"DESACTIVADO"));}
 @Override public void render(GuiGraphics g,int mx,int my,float delta){g.fill(0,0,width,height,JJClient.NAVY);int w=Math.min(284,width-8);int x=(width-w)/2;int y=height/2-89;g.fill(x,y+5,x+w,y+180,JJClient.BROWN);g.fill(x,y,x+w,y+174,JJClient.GOLD);g.fill(x+4,y+4,x+w-4,y+170,JJClient.NAVY);g.drawCenteredString(font,"JJFOOX CLIENT",width/2,y+12,JJClient.GOLD);g.drawCenteredString(font,"MODS / v0.1.0",width/2,y+26,JJClient.CREAM);super.render(g,mx,my,delta);}
 @Override public boolean isPauseScreen(){return false;}
}
