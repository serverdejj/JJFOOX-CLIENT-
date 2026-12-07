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
 static final int GOLD=0xffcc9417, NAVY=0xff14243d, BROWN=0xff38251d, CREAM=0xfffff0ce;
 static final String[] NAMES={"FPS", "Coordenadas", "Ping", "Keystrokes"};
 static final boolean[] enabled={true,true,true,true};
 static final Path CONFIG=FabricLoader.getInstance().getConfigDir().resolve("jjfoox-client.properties");
 static final int[] xs={8,8,8,8}, ys={8,26,44,62};
 static int opacity=180;
 static int x(int i,int w){return Math.max(0,Math.min(xs[i],w-112));}
 static int y(int i,int h){return Math.max(0,Math.min(ys[i],h-(i==3?43:16)));}
 static void reset(){for(int i=0;i<4;i++){xs[i]=8;ys[i]=8+i*18;}save();}
 private boolean wasDown;
 public void onInitializeClient(){
  load();
  ClientTickEvents.END_CLIENT_TICK.register(c->{
   boolean down = com.mojang.blaze3d.platform.InputConstants.isKeyDown(c.getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT);
   if(down&&!wasDown&&c.screen==null) c.setScreen(new ModsScreen());
   wasDown=down;
  });
  HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("jjfooxclient","hud"),(g,t)->draw(g));
 }
 static void load(){try {Properties p=new Properties();try(var in=Files.newInputStream(CONFIG)){p.load(in);}for(int i=0;i<NAMES.length;i++){enabled[i]=Boolean.parseBoolean(p.getProperty(NAMES[i],"true"));xs[i]=Integer.parseInt(p.getProperty("x."+i,"8"));ys[i]=Integer.parseInt(p.getProperty("y."+i,Integer.toString(8+i*18)));}opacity=Math.max(40,Math.min(240,Integer.parseInt(p.getProperty("opacity","180"))));}catch(Exception ignored){}}
 static void save(){try {Properties p=new Properties();for(int i=0;i<NAMES.length;i++){p.setProperty(NAMES[i],Boolean.toString(enabled[i]));p.setProperty("x."+i,Integer.toString(xs[i]));p.setProperty("y."+i,Integer.toString(ys[i]));}p.setProperty("opacity",Integer.toString(opacity));Files.createDirectories(CONFIG.getParent());try(var out=Files.newOutputStream(CONFIG)){p.store(out,"JJFOOX CLIENT");}}catch(java.io.IOException e){System.err.println("JJFOOX config: "+e);}}
 static String value(int i,Minecraft c){return switch(i){case 0->"FPS: "+c.getFps();case 1->c.player==null?"XYZ: 0 / 0 / 0":String.format(java.util.Locale.ROOT,"XYZ: %.0f / %.0f / %.0f",c.player.getX(),c.player.getY(),c.player.getZ());case 2->{var info=c.player==null||c.getConnection()==null?null:c.getConnection().getPlayerInfo(c.player.getUUID());yield "Ping: "+(info==null?"--":info.getLatency())+" ms";}default->"WASD";};}
 static int widgetWidth(int i,Minecraft c){return i==3?64:c.font.width(value(i,c))+12;}
 static void draw(GuiGraphics g){Minecraft c=Minecraft.getInstance();if(c.player==null||c.options.hideGui||c.screen instanceof HudScreen)return;for(int i=0;i<4;i++)if(enabled[i])widget(g,c,i,x(i,g.guiWidth()),y(i,g.guiHeight()));}
 static void widget(GuiGraphics g,Minecraft c,int i,int x,int y){if(i==3){key(g,c,"W",x+22,y,c.options.keyUp.isDown());key(g,c,"A",x,y+22,c.options.keyLeft.isDown());key(g,c,"S",x+22,y+22,c.options.keyDown.isDown());key(g,c,"D",x+44,y+22,c.options.keyRight.isDown());}else{String s=value(i,c);g.fill(x,y,x+widgetWidth(i,c),y+16,(opacity<<24)|0x14243d);g.fill(x,y,x+2,y+16,GOLD);g.drawString(c.font,s,x+6,y+4,CREAM,false);}}
 static void key(GuiGraphics g,Minecraft c,String s,int x,int y,boolean down){g.fill(x,y+2,x+20,y+20,BROWN);g.fill(x,y,x+20,y+17,down?GOLD:(opacity<<24)|0x14243d);g.drawString(c.font,s,x+7,y+5,down?BROWN:CREAM,false);}
}
