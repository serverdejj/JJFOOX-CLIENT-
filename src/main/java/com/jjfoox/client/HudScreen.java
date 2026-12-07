package com.jjfoox.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
public final class HudScreen extends Screen {
 private int drag=-1;private double dx,dy;
 public HudScreen(){super(Component.literal("Editor HUD · Dodo Client"));}
 @Override public void renderBackground(GuiGraphics g,int x,int y,float d){}
 @Override public void render(GuiGraphics g,int mx,int my,float d){g.fill(0,0,width,height,0x20000000);for(int x=0;x<width;x+=16)g.fill(x,0,x+1,height,0x12ffffff);for(int y=0;y<height;y+=16)g.fill(0,y,width,y+1,0x12ffffff);for(int i=0;i<4;i++)if(JJClient.enabled[i]){int x=JJClient.x(i,width),y=JJClient.y(i,height),w=JJClient.widgetWidth(i,minecraft),h=JJClient.widgetHeight(i);if(i==drag){g.fill(x-1,y-1,x+w+1,y,JJClient.GOLD);g.fill(x-1,y+h,x+w+1,y+h+1,JJClient.GOLD);}JJClient.widget(g,minecraft,i,x,y);}ModsScreen.panel(g,width/2-100,height-38,200,32,0xe014243d);g.drawCenteredString(font,"Arrastra los modulos | ESC para volver",width/2,height-33,JJClient.CREAM);g.drawCenteredString(font,"GUARDAR Y VOLVER",width/2,height-18,JJClient.GOLD);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.button()!=0)return false;if(e.y()>=height-25&&Math.abs(e.x()-width/2)<100){onClose();return true;}for(int i=3;i>=0;i--)if(JJClient.enabled[i]){int x=JJClient.x(i,width),y=JJClient.y(i,height);if(e.x()>=x&&e.x()<x+JJClient.widgetWidth(i,minecraft)&&e.y()>=y&&e.y()<y+JJClient.widgetHeight(i)){drag=i;dx=e.x()-x;dy=e.y()-y;return true;}}return false;}
 @Override public boolean mouseDragged(MouseButtonEvent e,double a,double b){if(drag<0)return false;JJClient.xs[drag]=Math.max(0,Math.min(width-JJClient.widgetWidth(drag,minecraft),(int)(e.x()-dx)));JJClient.ys[drag]=Math.max(0,Math.min(height-JJClient.widgetHeight(drag),(int)(e.y()-dy)));return true;}
 @Override public boolean mouseReleased(MouseButtonEvent e){if(drag<0)return false;drag=-1;JJClient.save();return true;}
 @Override public void onClose(){JJClient.save();minecraft.setScreen(new ModsScreen());}
 @Override public boolean isPauseScreen(){return false;}
}
