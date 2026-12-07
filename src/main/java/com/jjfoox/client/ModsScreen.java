package com.jjfoox.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class ModsScreen extends Screen {
 private static final String[] DESC={"Fotogramas por segundo","Tu posicion en el mundo","Latencia del servidor","Visualizacion de teclas"};
 private static final String[] ICON={"FPS","XYZ","MS","W"};
 private int tab=0;
 public ModsScreen(){super(Component.literal(JJClient.CLIENT_NAME));}
 private int left(){return Math.max(6,(width-480)/2);}
 private int right(){return width-left();}
 private int top(){return Math.max(6,(height-230)/2);}
 private int cw(){return (right()-left()-30)/2;}
 private boolean hit(double x,double y,int l,int t,int w,int h){return x>=l&&x<l+w&&y>=t&&y<t+h;}
 static void panel(GuiGraphics g,int x,int y,int w,int h,int color){g.fill(x+3,y,x+w-3,y+h,color);g.fill(x,y+3,x+3,y+h-3,color);g.fill(x+w-3,y+3,x+w,y+h-3,color);}
 @Override public void renderBackground(GuiGraphics g,int x,int y,float d){}
 @Override public void render(GuiGraphics g,int mx,int my,float delta){int l=left(),r=right(),t=top(),w=r-l;g.fill(0,0,width,height,0x30000000);panel(g,l,t,w,218,(JJClient.menuAlpha<<24)|0x14243d);g.fill(l+12,t+30,r-12,t+31,0x80cc9417);g.drawString(font,JJClient.CLIENT_NAME.toUpperCase(),l+12,t+11,JJClient.GOLD,false);g.drawString(font,"X",r-17,t+11,JJClient.CREAM,false);
 String[] tabs={"MODULOS","AJUSTES","EDITOR HUD","CAMARA"};for(int i=0;i<4;i++){int x=l+12+i*(w-24)/4;int tw=(w-36)/4;panel(g,x,t+39,tw,22,i==tab?0xb0cc9417:0x9038251d);g.drawCenteredString(font,tabs[i],x+tw/2,t+46,i==tab?JJClient.BROWN:JJClient.CREAM);}
 if(tab==0){for(int i=0;i<4;i++){int x=l+12+(i%2)*(cw()+6),y=t+70+(i/2)*65;boolean en=JJClient.enabled[i];boolean hover=hit(mx,my,x,y,cw(),59);panel(g,x,y,cw(),59,hover?0xe038251d:0xa038251d);g.fill(x+4,y+5,x+6,y+54,en?JJClient.GOLD:0xff657083);panel(g,x+11,y+9,32,23,0xa0cc9417);g.drawCenteredString(font,ICON[i],x+27,y+17,JJClient.CREAM);g.drawString(font,JJClient.NAMES[i],x+11,y+35,JJClient.CREAM,false);if(cw()>145)g.drawString(font,DESC[i],x+11,y+46,0xffd2c3aa,false);g.drawString(font,"+",x+cw()-53,y+14,JJClient.GOLD,false);int sx=x+cw()-37;panel(g,sx,y+11,29,13,en?JJClient.GOLD:0xff586375);panel(g,sx+(en?16:2),y+13,11,9,JJClient.CREAM);}}
 else{g.drawCenteredString(font,"Opacidad del menu: "+Math.round(JJClient.menuAlpha/255f*100)+"%",width/2,t+90,JJClient.CREAM);panel(g,l+20,t+110,w-40,14,0x9038251d);g.fill(l+20,t+110,l+20+(w-40)*JJClient.menuAlpha/255,t+124,JJClient.GOLD);g.drawCenteredString(font,"Haz clic en la barra para ajustar",width/2,t+139,JJClient.CREAM);
 g.drawCenteredString(font,"Zoom: tecla C | Menu: Shift derecho",width/2,t+153,JJClient.CREAM);g.drawCenteredString(font,"Restablecer HUD",width/2,t+187,JJClient.GOLD);}
 }
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.button()!=0)return false;double x=e.x(),y=e.y();int l=left(),r=right(),t=top(),w=r-l;if(hit(x,y,r-25,t,25,30)){onClose();return true;}for(int i=0;i<4;i++)if(hit(x,y,l+12+i*(w-24)/4,t+39,(w-36)/4,22)){if(i==2)minecraft.setScreen(new HudScreen());else if(i==3)minecraft.setScreen(new CameraScreen());else tab=i;return true;}if(tab==0){for(int i=0;i<4;i++)if(hit(x,y,l+12+i%2*(cw()+6),t+70+i/2*65,cw(),59)){if(x>=l+12+i%2*(cw()+6)+cw()-60&&x<l+12+i%2*(cw()+6)+cw()-38&&y<t+70+i/2*65+32){minecraft.setScreen(new StyleScreen(i));return true;}JJClient.enabled[i]=!JJClient.enabled[i];JJClient.save();return true;}}else{if(hit(x,y,l+20,t+110,w-40,14)){JJClient.menuAlpha=Math.max(60,Math.min(255,(int)((x-l-20)*255/(w-40))));JJClient.save();return true;}if(hit(x,y,l+20,t+174,w-40,25)){JJClient.reset();return true;}}return false;}
 @Override public boolean isPauseScreen(){return false;}
}
