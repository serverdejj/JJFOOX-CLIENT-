package com.jjfoox.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
public class CameraScreen extends Screen {
 public CameraScreen(){super(Component.literal("Dodo Client / Camara"));}
 private int l(){return Math.max(4,(width-300)/2);}private int t(){return Math.max(4,(height-190)/2);}private int w(){return Math.min(300,width-8);}
 @Override public void renderBackground(GuiGraphics g,int x,int y,float d){}
 @Override public void render(GuiGraphics g,int mx,int my,float d){int l=l(),t=t(),w=w();g.fill(0,0,width,height,0x30000000);ModsScreen.panel(g,l,t,w,186,(JJClient.menuAlpha<<24)|0x14243d);g.drawString(font,"DODO CLIENT / CAMARA",l+10,t+8,JJClient.GOLD,false);String[] names={"Zoom (C)","Freelook (ALT)","Mi nametag (F5)","Discord Rich Presence"};boolean[] active={CameraFeatures.zoomEnabled,CameraFeatures.freeEnabled,CameraFeatures.nameEnabled,DiscordPresence.enabled};for(int i=0;i<4;i++){int y=t+27+i*25;ModsScreen.panel(g,l+8,y,w-16,21,0xb038251d);g.drawString(font,names[i],l+14,y+7,JJClient.CREAM,false);g.drawString(font,active[i]?"ON":"OFF",l+w-34,y+7,active[i]?JJClient.GOLD:JJClient.CREAM,false);}g.drawString(font,"Zoom: "+CameraFeatures.zoomPercent+"% FOV",l+10,t+130,JJClient.CREAM,false);ModsScreen.panel(g,l+10,t+145,w-20,10,0xff38251d);g.fill(l+10,t+145,l+10+(w-20)*(CameraFeatures.zoomPercent-15)/60,t+155,JJClient.GOLD);g.drawCenteredString(font,"GUARDAR Y VOLVER",width/2,t+170,JJClient.GOLD);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.button()!=0||e.x()<l()||e.x()>=l()+w())return false;int y=(int)e.y()-t();if(y>=27&&y<127){switch((y-27)/25){case 0->CameraFeatures.zoomEnabled=!CameraFeatures.zoomEnabled;case 1->CameraFeatures.freeEnabled=!CameraFeatures.freeEnabled;case 2->CameraFeatures.nameEnabled=!CameraFeatures.nameEnabled;case 3->DiscordPresence.enabled=!DiscordPresence.enabled;}JJClient.save();return true;}if(y>=140&&y<160){CameraFeatures.zoomPercent=JJClient.clamp(15+(int)((e.x()-l()-10)*60/(w()-20)),15,75);JJClient.save();return true;}if(y>=163){onClose();return true;}return false;}
 @Override public void onClose(){JJClient.save();minecraft.setScreen(new ModsScreen());}
 @Override public boolean isPauseScreen(){return false;}
}
