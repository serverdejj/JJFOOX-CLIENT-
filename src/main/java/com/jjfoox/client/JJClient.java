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
 static void load(){try {Properties p=new Properties(); try(var in=Files.newInputStream(CONFIG)){p.load(in);} for(int i=0;i<NAMES.length;i++)enabled[i]=Boolean.parseBoolean(p.getProperty(NAMES[i],"true"));}catch(java.io.IOException ignored){}}
 static void save(){try {Properties p=new Properties();for(int i=0;i<NAMES.length;i++)p.setProperty(NAMES[i],Boolean.toString(enabled[i]));Files.createDirectories(CONFIG.getParent());try(var out=Files.newOutputStream(CONFIG)){p.store(out,"JJFOOX CLIENT");}}catch(java.io.IOException e){System.err.println("JJFOOX config: "+e);}}
 static void draw(GuiGraphics g){Minecraft c=Minecraft.getInstance();if(c.player==null||c.options.hideGui)return;int y=8;
  if(enabled[0]){line(g,c,"FPS: "+c.getFps(),y);y+=17;}
  if(enabled[1]){line(g,c,String.format(java.util.Locale.ROOT,"XYZ: %.0f / %.0f / %.0f",c.player.getX(),c.player.getY(),c.player.getZ()),y);y+=17;}
  if(enabled[2]&&c.getConnection()!=null){var info=c.getConnection().getPlayerInfo(c.player.getUUID());if(info!=null){line(g,c,"Ping: "+info.getLatency()+" ms",y);y+=17;}}
  if(enabled[3]){key(g,c,"W",30,y,c.options.keyUp.isDown());key(g,c,"A",8,y+22,c.options.keyLeft.isDown());key(g,c,"S",30,y+22,c.options.keyDown.isDown());key(g,c,"D",52,y+22,c.options.keyRight.isDown());}
 }
 static void line(GuiGraphics g,Minecraft c,String s,int y){g.fill(8,y,18+c.font.width(s),y+15,NAVY);g.fill(8,y,10,y+15,GOLD);g.drawString(c.font,s,13,y+4,CREAM,false);}
 static void key(GuiGraphics g,Minecraft c,String s,int x,int y,boolean down){g.fill(x,y+2,x+20,y+20,BROWN);g.fill(x,y,x+20,y+17,down?GOLD:NAVY);g.drawString(c.font,s,x+7,y+5,down?BROWN:CREAM,false);}
}
