package com.chihocraft.writeonroad;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
public class TextMarkerRenderer extends TileEntitySpecialRenderer<TileEntityTextMarker> {
 @Override public void render(TileEntityTextMarker te,double x,double y,double z,float partial,int destroy,float alpha){if(te==null||te.text==null||te.text.isEmpty())return; GlStateManager.pushMatrix(); GlStateManager.translate(x+.5+te.offsetX,y+.001+te.offsetY,z+.5+te.offsetZ); EnumFacing f=te.getWorld().getBlockState(te.getPos()).getValue(BlockTextMarker.FACING); GlStateManager.rotate(180-f.getHorizontalAngle(),0,1,0); GlStateManager.rotate(90,1,0,0); GlStateManager.scale(te.scaleX*te.fontSize/40f,te.scaleY*te.fontSize/40f,te.scaleZ*te.fontSize/40f); FontRenderer fr=Minecraft.getMinecraft().fontRenderer; String[] lines=te.text.split("\\n",-1); int lineH=10; for(int i=0;i<lines.length;i++){String line=lines[i]; int w=fr.getStringWidth(line); float dx=te.alignment==0?0:te.alignment==1?-w/2f:-w; fr.drawString(line,dx,-i*lineH,te.color,false);} GlStateManager.popMatrix(); }
}



