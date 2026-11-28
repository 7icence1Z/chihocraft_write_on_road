package com.chihocraft.writeonroad;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.io.IOException;
import org.lwjgl.input.Mouse;
public class GuiTextMarker extends GuiScreen {
 private final EntityPlayer player; private final World world; private final BlockPos pos; private TileEntityTextMarker te; private GuiTextArea text; private GuiTextField color,size,ox,oy,oz,rotation,sx,sy,sz; private int left,top; private int fontMode,alignment,transparency; private boolean bold; private TransparencyButton transparencyButton;
 public GuiTextMarker(EntityPlayer p,World w,int x,int y,int z){player=p;world=w;pos=new BlockPos(x,y,z);}
 public void initGui(){left=(width-440)/2;top=(height-270)/2;te=(TileEntityTextMarker)world.getTileEntity(pos);if(te==null){mc.displayGuiScreen(null);return;}text=new GuiTextArea(fontRenderer,left+15,top+42,410,34);text.setText(te.text);color=f(1,String.format("%06X",te.color),left+145,top+81,100);size=f(2,""+te.fontSize,left+145,top+108,70);ox=f(3,""+te.offsetX,left+145,top+137,70);oy=f(4,""+te.offsetY,left+225,top+137,70);oz=f(5,""+te.offsetZ,left+305,top+137,70);rotation=f(9,""+te.rotation,left+385,top+137,40);sx=f(6,""+te.scaleX,left+145,top+164,70);sy=f(7,""+te.scaleY,left+225,top+164,70);sz=f(8,""+te.scaleZ,left+305,top+164,70);fontMode=te.fontMode;bold=te.bold;alignment=te.alignment;transparency=te.transparency;buttonList.add(new GuiButton(1,left+15,top+194,105,20,fontModeText()));buttonList.add(new GuiButton(2,left+125,top+194,75,20,bold?"加粗：开":"加粗：关"));buttonList.add(new GuiButton(3,left+205,top+194,95,20,alignmentText()));transparencyButton=new TransparencyButton(4,left+15,top+220,285,20,transparency);buttonList.add(transparencyButton);buttonList.add(new GuiButton(0,left+305,top+194,120,20,"应用并关闭"));}
 private String alignmentText(){return alignment==0?"对齐：左":alignment==2?"对齐：右":"对齐：中";} private String fontModeText(){switch(fontMode){case 1:return "字体：黑体";case 2:return "字体：DIN 1451";case 3:return "字体：Terminus";case 4:return "字体：Sarasa CL";case 5:return "字体：Sarasa HC";case 6:return "字体：Sarasa J";default:return "字体：MC默认";}}
 private GuiTextField f(int id,String s,int x,int y,int w){GuiTextField g=new GuiTextField(id,fontRenderer,x,y,w,18);g.setText(s);return g;}
 public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRenderer,"道路文字工具",width/2,top+10,0xFFFFFF);fontRenderer.drawString("文本（回车换行）",left+15,top+23,0xCCCCCC);text.drawTextBox();label("颜色 RRGGBB",left+15,top+86);label("字号",left+15,top+113);label("偏移 X/Y/Z/旋转(°)",left+15,top+142);label("缩放 X/Y/Z",left+15,top+169);for(GuiTextField g:new GuiTextField[]{color,size,ox,oy,oz,rotation,sx,sy,sz})g.drawTextBox();int c=colorValue();drawRect(left+255,top+81,left+280,top+99,0xFF000000|c);super.drawScreen(mx,my,pt);}
 private void label(String s,int x,int y){fontRenderer.drawString(s,x,y,0xAAAAAA);}
 public void updateScreen(){for(GuiTextField g:new GuiTextField[]{color,size,ox,oy,oz,rotation,sx,sy,sz})g.updateCursorCounter();text.updateCursorCounter();}
 protected void mouseClicked(int x,int y,int b)throws IOException{super.mouseClicked(x,y,b);text.mouseClicked(x,y,b);for(GuiTextField g:new GuiTextField[]{color,size,ox,oy,oz,rotation,sx,sy,sz})g.mouseClicked(x,y,b);}
 protected void mouseClickMove(int x,int y,int b,long t){super.mouseClickMove(x,y,b,t);text.mouseDragged(x,y);}
 protected void mouseReleased(int x,int y,int b){super.mouseReleased(x,y,b);text.mouseReleased();}
 public void handleMouseInput()throws IOException{super.handleMouseInput();int wheel=Mouse.getEventDWheel();if(wheel!=0)text.mouseWheel(wheel);}
 protected void keyTyped(char c,int k)throws IOException{if(text.textboxKeyTyped(c,k))return;for(GuiTextField g:new GuiTextField[]{color,size,ox,oy,oz,rotation,sx,sy,sz})if(g.textboxKeyTyped(c,k))return;super.keyTyped(c,k);}
 protected void actionPerformed(GuiButton b)throws IOException{if(b.id==0){send();mc.displayGuiScreen(null);}else if(b.id==1){fontMode=(fontMode+1)%7;b.displayString=fontModeText();}else if(b.id==2){bold=!bold;b.displayString=bold?"加粗：开":"加粗：关";}else if(b.id==3){alignment=(alignment+1)%3;b.displayString=alignmentText();}else if(b.id==4&&b instanceof TransparencyButton){transparency=((TransparencyButton)b).value;}}
 private float num(GuiTextField g,float d){try{return Float.parseFloat(g.getText());}catch(Exception e){return d;}}
 private int colorValue(){try{return Integer.parseInt(color.getText().replace("#",""),16)&0xFFFFFF;}catch(Exception e){return 0xFFFFFF;}}
 private void send(){if(transparencyButton!=null)transparency=transparencyButton.value;if(ModNetwork.CHANNEL!=null)ModNetwork.CHANNEL.sendToServer(new PacketTextMarker(pos,text.getText(),colorValue(),num(size,1),num(ox,0),num(oy,.02f),num(oz,0),num(rotation,0),num(sx,1),num(sy,1),num(sz,1),fontMode,bold,alignment,transparency));}
 private static class TransparencyButton extends GuiButton { int value; boolean dragging; TransparencyButton(int id,int x,int y,int w,int h,int v){super(id,x,y,w,h,"透明度："+v+"%");value=Math.max(0,Math.min(100,v));} public boolean mousePressed(net.minecraft.client.Minecraft mc,int mx,int my){boolean hit=super.mousePressed(mc,mx,my);if(hit){dragging=true;setValue(mx);}return hit;} public void mouseReleased(int mx,int my){dragging=false;} protected void mouseDragged(net.minecraft.client.Minecraft mc,int mx,int my){if(visible&&dragging)setValue(mx);} public void drawButton(net.minecraft.client.Minecraft mc,int mx,int my,float pt){super.drawButton(mc,mx,my,pt);int trackY=y+height-4;Gui.drawRect(x+8,trackY-1,x+width-8,trackY+1,0xFF555555);int knob=x+8+(width-16)*value/100;Gui.drawRect(knob-2,trackY-5,knob+3,trackY+5,0xFFFFFFFF);} private void setValue(int mx){value=Math.max(0,Math.min(100,(mx-x)*100/Math.max(1,width)));displayString="透明度："+value+"%";}}
}








