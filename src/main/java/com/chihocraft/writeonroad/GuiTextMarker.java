package com.chihocraft.writeonroad;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.io.IOException;
public class GuiTextMarker extends GuiScreen {
 private final EntityPlayer player; private final World world; private final BlockPos pos; private TileEntityTextMarker te; private GuiTextField text,color,size,ox,oy,oz,sx,sy,sz,align; private int left,top;
 public GuiTextMarker(EntityPlayer p,World w,int x,int y,int z){player=p;world=w;pos=new BlockPos(x,y,z);}
 public void initGui(){left=(width-320)/2;top=(height-210)/2;te=(TileEntityTextMarker)world.getTileEntity(pos); if(te==null){mc.displayGuiScreen(null);return;} text=f(0,te.text,300);color=f(1,Integer.toHexString(te.color),80);size=f(2,""+te.fontSize,80);ox=f(3,""+te.offsetX,80);oy=f(4,""+te.offsetY,80);oz=f(5,""+te.offsetZ,80);sx=f(6,""+te.scaleX,80);sy=f(7,""+te.scaleY,80);sz=f(8,""+te.scaleZ,80);align=f(9,""+te.alignment,80);buttonList.add(new GuiButton(0,left+220,top+180,90,20,"应用并关闭"));}
 private GuiTextField f(int id,String s,int w){GuiTextField g=new GuiTextField(id,fontRenderer,left+(id==0?10:120),top+10+(id==0?0:(id-1)*18),w,id==0?18:16);g.setText(s);return g;}
 public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRenderer,"道路文本标识",width/2,top-18,0xFFFFFF);label("文本（\\n换行）",left+10,top+2); label("颜色 RRGGBB",left+10,top+28);label("字号",left+10,top+46);label("偏移 X/Y/Z",left+10,top+64);label("缩放 X/Y/Z",left+10,top+118);label("排版 0左 1中 2右",left+10,top+172);for(GuiTextField g:new GuiTextField[]{text,color,size,ox,oy,oz,sx,sy,sz,align})g.drawTextBox();super.drawScreen(mx,my,pt);}
 private void label(String s,int x,int y){fontRenderer.drawString(s,x,y,0xAAAAAA);}
 public void updateScreen(){for(GuiTextField g:new GuiTextField[]{text,color,size,ox,oy,oz,sx,sy,sz,align})g.updateCursorCounter();}
 protected void mouseClicked(int x,int y,int b)throws IOException{super.mouseClicked(x,y,b);for(GuiTextField g:new GuiTextField[]{text,color,size,ox,oy,oz,sx,sy,sz,align})g.mouseClicked(x,y,b);}
 protected void keyTyped(char c,int k)throws IOException{for(GuiTextField g:new GuiTextField[]{text,color,size,ox,oy,oz,sx,sy,sz,align})if(g.textboxKeyTyped(c,k))return;super.keyTyped(c,k);}
 protected void actionPerformed(GuiButton b)throws IOException{if(b.id==0){send();mc.displayGuiScreen(null);}}
 private float num(GuiTextField g,float d){try{return Float.parseFloat(g.getText());}catch(Exception e){return d;}}
 private int color(){try{return Integer.parseInt(color.getText().replace("#",""),16);}catch(Exception e){return 0xFFFFFF;}}
 private void send(){if(ModNetwork.CHANNEL!=null)ModNetwork.CHANNEL.sendToServer(new PacketTextMarker(pos,text.getText().replace("\\n","\n"),color(),num(size,1),num(ox,0),num(oy,.02f),num(oz,0),num(sx,1),num(sy,1),num(sz,1),(int)num(align,1)));}
}



