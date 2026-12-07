package com.jjfoox.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import java.nio.file.*;
import java.util.Properties;

public final class JJClient implements ClientModInitializer {
 static final String CLIENT_NAME="Dodo Client";
 static final int GOLD=0xffcc9417, NAVY=0xff14243d, BROWN=0xff38251d, CREAM=0xfffff0ce;
 static final String[] NAMES={"FPS", "Coordenadas", "Ping", "Keystrokes"};
 static final boolean[] enabled={true,true,true,true};
 static final Path CONFIG=FabricLoader.getInstance().getConfigDir().resolve("jjfoox-client.properties");
 static final int[] xs={8,8,8,8}, ys={8,26,44,62};
 static int opacity=180;
 static final int[] scale={100,100,100,100}, text={CREAM,CREAM,CREAM,CREAM}, bg={NAVY,NAVY,NAVY,NAVY}, alpha={180,180,180,180}, border={GOLD,GOLD,GOLD,GOLD}, thick={0,0,0,0};
 static final boolean[] shadow={false,false,false,false}, background={true,true,true,true}, rounded={true,true,true,true};
 static int menuAlpha=176;
 static int clamp(int v,int lo,int hi){return Math.max(lo,Math.min(hi,v));}
 static int read(Properties p,String k,int def){try{return Integer.parseInt(p.getProperty(k,Integer.toString(def)));}catch(Exception e){return def;}}
 static void resetStyle(int i){scale[i]=100;text[i]=CREAM;bg[i]=NAVY;alpha[i]=180;border[i]=GOLD;thick[i]=0;shadow[i]=false;background[i]=true;rounded[i]=true;}
 static int scaled(int i,int n){return (int)Math.ceil(n*scale[i]/100f);}
 static int widgetHeight(int i){return scaled(i,i==3?42:18);}

 static int x(int i,int w){return Math.max(0,Math.min(xs[i],w-widgetWidth(i,Minecraft.getInstance())));}
 static int y(int i,int h){return Math.max(0,Math.min(ys[i],h-widgetHeight(i)));}
 static void reset(){for(int i=0;i<4;i++){xs[i]=8;ys[i]=8+i*18;}save();}
 private boolean wasDown;
 private boolean zoomDown;
 private int previousFov=-1;
 public void onInitializeClient(){
  load();
  ClientTickEvents.END_CLIENT_TICK.register(c->{
   boolean down = com.mojang.blaze3d.platform.InputConstants.isKeyDown(c.getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT);
   if(down&&!wasDown&&c.screen==null) c.setScreen(new ModsScreen());
   wasDown=down;

   boolean zoom = c.screen==null && com.mojang.blaze3d.platform.InputConstants.isKeyDown(c.getWindow(), GLFW.GLFW_KEY_C);
   try{
    if(zoom && !zoomDown){
     previousFov = ((Integer)c.options.fov().get()).intValue();
     c.options.fov().set(30);
    }else if(!zoom && zoomDown && previousFov>0){
     c.options.fov().set(previousFov);
     previousFov=-1;
    }
    zoomDown=zoom;
   }catch(Throwable ignored){}
  });
  HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("jjfooxclient","hud"),(g,t)->draw(g));
 }
 static void load(){try {Properties p=new Properties();try(var in=Files.newInputStream(CONFIG)){p.load(in);}for(int i=0;i<NAMES.length;i++){enabled[i]=Boolean.parseBoolean(p.getProperty(NAMES[i],"true"));xs[i]=Integer.parseInt(p.getProperty("x."+i,"8"));ys[i]=Integer.parseInt(p.getProperty("y."+i,Integer.toString(8+i*18)));}opacity=clamp(read(p,"opacity",180),0,255);menuAlpha=clamp(read(p,"menuAlpha",176),60,255);for(int i=0;i<4;i++){scale[i]=clamp(read(p,"scale."+i,100),50,200);text[i]=read(p,"text."+i,CREAM)|0xff000000;bg[i]=read(p,"bg."+i,NAVY)|0xff000000;alpha[i]=clamp(read(p,"alpha."+i,opacity),0,255);border[i]=read(p,"border."+i,GOLD)|0xff000000;thick[i]=clamp(read(p,"thick."+i,0),0,3);shadow[i]=Boolean.parseBoolean(p.getProperty("shadow."+i,"false"));background[i]=Boolean.parseBoolean(p.getProperty("background."+i,"true"));rounded[i]=Boolean.parseBoolean(p.getProperty("rounded."+i,"true"));}}catch(Exception ignored){}}
 static void save(){try {Properties p=new Properties();for(int i=0;i<NAMES.length;i++){p.setProperty(NAMES[i],Boolean.toString(enabled[i]));p.setProperty("x."+i,Integer.toString(xs[i]));p.setProperty("y."+i,Integer.toString(ys[i]));}p.setProperty("opacity",Integer.toString(opacity));p.setProperty("menuAlpha",Integer.toString(menuAlpha));for(int i=0;i<4;i++){p.setProperty("scale."+i,""+scale[i]);p.setProperty("text."+i,""+text[i]);p.setProperty("bg."+i,""+bg[i]);p.setProperty("alpha."+i,""+alpha[i]);p.setProperty("border."+i,""+border[i]);p.setProperty("thick."+i,""+thick[i]);p.setProperty("shadow."+i,""+shadow[i]);p.setProperty("background."+i,""+background[i]);p.setProperty("rounded."+i,""+rounded[i]);}Files.createDirectories(CONFIG.getParent());try(var out=Files.newOutputStream(CONFIG)){p.store(out,"DODO CLIENT");}}catch(java.io.IOException e){System.err.println("JJFOOX config: "+e);}}
 static String value(int i,Minecraft c){return switch(i){case 0->"FPS: "+c.getFps();case 1->c.player==null?"XYZ: 0 / 0 / 0":String.format(java.util.Locale.ROOT,"XYZ: %.0f / %.0f / %.0f",c.player.getX(),c.player.getY(),c.player.getZ());case 2->{var info=c.player==null||c.getConnection()==null?null:c.getConnection().getPlayerInfo(c.player.getUUID());yield "Ping: "+(info==null?"--":info.getLatency())+" ms";}default->"WASD";};}
 static int baseWidth(int i,Minecraft c){return i==3?64:c.font.width(value(i,c))+12;}
 static int widgetWidth(int i,Minecraft c){return scaled(i,baseWidth(i,c));}
 static void draw(GuiGraphics g){Minecraft c=Minecraft.getInstance();if(c.player==null||c.options.hideGui||c.screen instanceof HudScreen)return;for(int i=0;i<4;i++)if(enabled[i])widget(g,c,i,x(i,g.guiWidth()),y(i,g.guiHeight()));}
 static void widget(GuiGraphics g,Minecraft c,int i,int x,int y){
  var pose=g.pose();pose.pushMatrix();try{pose.translate((float)x,(float)y);pose.scale(scale[i]/100f,scale[i]/100f);
  if(i==3){key(g,c,i,"W",22,0,c.options.keyUp.isDown());key(g,c,i,"A",0,22,c.options.keyLeft.isDown());key(g,c,i,"S",22,22,c.options.keyDown.isDown());key(g,c,i,"D",44,22,c.options.keyRight.isDown());}
  else{String s=value(i,c);tile(g,i,0,0,baseWidth(i,c),18,false);g.drawString(c.font,s,6,5,text[i],shadow[i]);}
  }finally{pose.popMatrix();}
 }
 static void shape(GuiGraphics g,int i,int x,int y,int w,int h,int color){if(rounded[i])ModsScreen.panel(g,x,y,w,h,color);else g.fill(x,y,x+w,y+h,color);}
 static void tile(GuiGraphics g,int i,int x,int y,int w,int h,boolean pressed){int a=alpha[i], b=thick[i];if(b>0){int col=(a<<24)|(border[i]&0xffffff);g.fill(x,y,x+w,y+b,col);g.fill(x,y+h-b,x+w,y+h,col);g.fill(x,y+b,x+b,y+h-b,col);g.fill(x+w-b,y+b,x+w,y+h-b,col);}if(background[i]||pressed){shape(g,i,x+b,y+b,w-2*b,h-2*b,(a<<24)|((pressed?GOLD:bg[i])&0xffffff));}else if(b>0){ // outline only, no fill
  // Border strips are rendered separately when the background is disabled.
 }}
 static void key(GuiGraphics g,Minecraft c,int i,String s,int x,int y,boolean down){tile(g,i,x,y,20,20,down);g.drawString(c.font,s,x+7,y+6,down?BROWN:text[i],shadow[i]);}
}
