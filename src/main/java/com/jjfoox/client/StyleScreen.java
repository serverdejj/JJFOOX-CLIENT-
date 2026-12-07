package com.jjfoox.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
public final class StyleScreen extends Screen {
 private final int i;
 private static final int[] COLORS={0xffffffff,JJClient.CREAM,JJClient.GOLD,0xffff5555,0xff55ff55,0xff55aaff,0xffbb77ff,0xffff77bb,JJClient.NAVY,JJClient.BROWN,0xff000000,0xff888888};
 public StyleScreen(int index){super(Component.literal("Estilo HUD · Dodo Client"));i=index;}
 private int w(){return Math.min(360,width-12);} private int l(){return (width-w())/2;} private int t(){return Math.max(2,(height-230)/2);} private int bar(){return w()-145;}
 private boolean hit(double x,double y,int a,int b,int c,int d){return x>=a&&x<a+c&&y>=b&&y<b+d;}
 private void slider(GuiGraphics g,String label,int y,int v,int min,int max){int x=l()+120;g.drawString(font,label,l()+10,y+3,JJClient.CREAM,false);ModsScreen.panel(g,x,y,bar(),12,0xff38251d);int k=(v-min)*bar()/(max-min);if(k>0)g.fill(x,y+2,x+k,y+10,JJClient.GOLD);g.drawString(font,""+v,x+bar()+4,y+2,JJClient.CREAM,false);}
 private void colors(GuiGraphics g,String label,int y,int active){g.drawString(font,label,l()+10,y+3,JJClient.CREAM,false);int step=Math.max(8,(w()-120)/COLORS.length);for(int j=0;j<COLORS.length;j++){int x=l()+110+j*step;g.fill(x,y,x+step-2,y+13,COLORS[j]);if(active==COLORS[j]){g.fill(x,y-2,x+step-2,y,0xffffffff);g.fill(x,y+13,x+step-2,y+15,0xffffffff);}}}
 private void toggle(GuiGraphics g,String label,int x,int y,boolean on){ModsScreen.panel(g,x,y,(w()-26)/3,19,on?0xffcc9417:0xff38251d);g.drawCenteredString(font,label,x+(w()-26)/6,y+5,on?JJClient.BROWN:JJClient.CREAM);}
 @Override public void renderBackground(GuiGraphics g,int x,int y,float d){}
 @Override public void render(GuiGraphics g,int mx,int my,float d){int l=l(),t=t(),w=w();g.fill(0,0,width,height,0x40000000);ModsScreen.panel(g,l,t,w,230,(JJClient.menuAlpha<<24)|0x14243d);g.drawString(font,"HUD / "+JJClient.NAMES[i],l+10,t+8,JJClient.GOLD,false);g.drawString(font,"X",l+w-17,t+8,JJClient.CREAM,false);int ww=JJClient.widgetWidth(i,minecraft),hh=JJClient.widgetHeight(i);int px=l+(w-ww)/2;g.enableScissor(l+6,t+22,l+w-6,t+76);JJClient.widget(g,minecraft,i,px,t+22+(54-hh)/2);g.disableScissor();slider(g,"Tamano %",t+80,JJClient.scale[i],50,200);slider(g,"Opacidad",t+97,Math.round(JJClient.alpha[i]*100/255f),0,100);slider(g,"Grosor borde",t+114,JJClient.thick[i],0,3);colors(g,"Texto",t+132,JJClient.text[i]);colors(g,"Fondo",t+150,JJClient.bg[i]);colors(g,"Borde",t+168,JJClient.border[i]);int step=(w()-26)/3+3;toggle(g,"Fondo",l+8,t+188,JJClient.background[i]);toggle(g,"Sombra",l+8+step,t+188,JJClient.shadow[i]);toggle(g,"Redondear",l+8+step*2,t+188,JJClient.rounded[i]);g.drawCenteredString(font,"Restablecer estilo",l+w/4,t+216,JJClient.CREAM);g.drawCenteredString(font,"Guardar",l+w*3/4,t+216,JJClient.GOLD);}
 private boolean adjust(double x,double y){int t=t(),l=l();for(int j=0;j<3;j++)if(hit(x,y,l+120,t+80+j*17,bar(),12)){float f=(float)((x-l-120)/bar());if(j==0)JJClient.scale[i]=50+Math.round(f*150);if(j==1)JJClient.alpha[i]=Math.round(f*255);if(j==2)JJClient.thick[i]=Math.round(f*3);return true;}return false;}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.button()!=0)return false;double x=e.x(),y=e.y();int l=l(),t=t(),w=w();if(hit(x,y,l+w-25,t,25,24)){onClose();return true;}if(adjust(x,y)){JJClient.save();return true;}int step=Math.max(8,(w-120)/COLORS.length);for(int k=0;k<3;k++)for(int j=0;j<COLORS.length;j++)if(hit(x,y,l+110+j*step,t+132+k*18,step,15)){if(k==0)JJClient.text[i]=COLORS[j];if(k==1)JJClient.bg[i]=COLORS[j];if(k==2)JJClient.border[i]=COLORS[j];JJClient.save();return true;}int ts=(w-26)/3+3;for(int j=0;j<3;j++)if(hit(x,y,l+8+j*ts,t+188,ts-3,19)){if(j==0)JJClient.background[i]=!JJClient.background[i];if(j==1)JJClient.shadow[i]=!JJClient.shadow[i];if(j==2)JJClient.rounded[i]=!JJClient.rounded[i];JJClient.save();return true;}if(hit(x,y,l,t+210,w/2,20)){JJClient.resetStyle(i);JJClient.save();return true;}if(hit(x,y,l+w/2,t+210,w/2,20)){onClose();return true;}return false;}
 @Override public boolean mouseDragged(MouseButtonEvent e,double dx,double dy){return adjust(e.x(),e.y());}
 @Override public boolean mouseReleased(MouseButtonEvent e){JJClient.save();return true;}
 @Override public void onClose(){JJClient.save();minecraft.setScreen(new ModsScreen());}
 @Override public boolean isPauseScreen(){return false;}
}
