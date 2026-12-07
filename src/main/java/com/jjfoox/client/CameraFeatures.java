package com.jjfoox.client;
import net.minecraft.client.Minecraft;
import net.minecraft.client.CameraType;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;
import java.util.Properties;
public final class CameraFeatures {
 public static boolean zoomEnabled=true, freeEnabled=false, nameEnabled=true;
 public static boolean orbit=false, zoom=false;
 public static float yaw,pitch;
 public static int zoomPercent=35;
 private static CameraType previous;
 private static Object player;
 private static boolean key(Minecraft c,int k){return InputConstants.isKeyDown(c.getWindow(),k);}
 public static void tick(Minecraft c){
  boolean ready=c.player!=null&&c.level!=null&&c.screen==null;
  zoom=ready&&zoomEnabled&&key(c,GLFW.GLFW_KEY_C);
  boolean want=ready&&freeEnabled&&(key(c,GLFW.GLFW_KEY_LEFT_ALT)||key(c,GLFW.GLFW_KEY_RIGHT_ALT));
  if(orbit&&(!want||player!=c.player||c.options.getCameraType()!=CameraType.THIRD_PERSON_BACK)){orbit=false;if(c.options.getCameraType()==CameraType.THIRD_PERSON_BACK&&previous!=null)c.options.setCameraType(previous);previous=null;player=null;return;}
  if(want&&!orbit){previous=c.options.getCameraType();yaw=c.player.getYRot();pitch=c.player.getXRot();player=c.player;orbit=true;c.options.setCameraType(CameraType.THIRD_PERSON_BACK);}
 }
 public static boolean turn(double dx,double dy){if(!orbit)return false;yaw=(float)((yaw+dx*.15)%360);pitch=Math.max(-90,Math.min(90,pitch+(float)(dy*.15)));return true;}
 static void load(Properties p){zoomEnabled=Boolean.parseBoolean(p.getProperty("camera.zoom","true"));freeEnabled=Boolean.parseBoolean(p.getProperty("camera.freelook","false"));nameEnabled=Boolean.parseBoolean(p.getProperty("camera.nametag","true"));zoomPercent=JJClient.clamp(JJClient.read(p,"camera.zoomPercent",35),15,75);}
 static void save(Properties p){p.setProperty("camera.zoom",""+zoomEnabled);p.setProperty("camera.freelook",""+freeEnabled);p.setProperty("camera.nametag",""+nameEnabled);p.setProperty("camera.zoomPercent",""+zoomPercent);}
}
