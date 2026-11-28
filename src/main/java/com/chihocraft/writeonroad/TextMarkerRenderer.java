package com.chihocraft.writeonroad;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
public class TextMarkerRenderer extends TileEntitySpecialRenderer<TileEntityTextMarker> {
 private final Map<TileEntityTextMarker,RenderedText> cache=new WeakHashMap<TileEntityTextMarker,RenderedText>(); private final Map<Integer,Font> fonts=new HashMap<Integer,Font>();
 @Override public void render(TileEntityTextMarker te,double x,double y,double z,float partial,int destroy,float alpha){if(te==null||te.text==null||te.text.isEmpty())return;float opacity=1f-te.transparency/100f;int textColor=(te.color&0xFFFFFF)|((int)(opacity*255f)<<24);GlStateManager.pushMatrix();GlStateManager.disableLighting();GlStateManager.disableFog();GlStateManager.enableTexture2D();GlStateManager.enableBlend();GlStateManager.tryBlendFuncSeparate(770,771,1,0);GlStateManager.disableCull();GlStateManager.enableDepth();GlStateManager.depthMask(false);GlStateManager.doPolygonOffset(-1f,-1f);GlStateManager.enablePolygonOffset();GlStateManager.color(1,1,1,opacity);int light=te.getWorld().getCombinedLight(te.getPos().up(),0);int lightX=light&65535,lightY=light>>>16;OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit,lightX,lightY);GL11.glColor4f(1f,1f,1f,opacity);GlStateManager.translate(x+.5+te.offsetX,y+.012+te.offsetY,z+.5+te.offsetZ);EnumFacing f=te.getWorld().getBlockState(te.getPos()).getValue(BlockTextMarker.FACING);GlStateManager.rotate(-f.getHorizontalAngle(),0,1,0);GlStateManager.rotate(90,1,0,0);GlStateManager.rotate(te.rotation,0,0,1);if(te.fontMode>0){RenderedText rt=getCustomText(te);GlStateManager.scale(te.scaleX/40f,te.scaleY/40f,te.scaleZ/40f);drawTexture(rt,lightX,lightY);}else{GlStateManager.scale(te.scaleX*te.fontSize/40f,te.scaleY*te.fontSize/40f,te.scaleZ*te.fontSize/40f);FontRenderer fr=Minecraft.getMinecraft().fontRenderer;String[] lines=te.text.split("\\n",-1);int max=0;for(String line:lines)max=Math.max(max,fr.getStringWidth(line));float startY=-((lines.length-1)*10f)/2f;for(int i=0;i<lines.length;i++){String line=lines[i];int width=fr.getStringWidth(line);float lineX=-max/2f+(te.alignment==0?0:te.alignment==2?max-width:(max-width)/2f);float lineY=startY+i*10f;fr.drawString(line,lineX,lineY,textColor,false);if(te.bold)fr.drawString(line,lineX+.5f,lineY,textColor,false);}}GlStateManager.disablePolygonOffset();GlStateManager.depthMask(true);GlStateManager.enableCull();GlStateManager.disableBlend();GlStateManager.enableLighting();GlStateManager.enableFog();GlStateManager.color(1,1,1,1);GlStateManager.popMatrix();}
 private RenderedText getCustomText(TileEntityTextMarker te){RenderedText cached=cache.get(te);if(cached!=null&&cached.revision==te.renderRevision)return cached;float renderScale=Math.max(1f,Math.max(te.scaleX,Math.max(te.scaleY,te.scaleZ)))*4f;int px=Math.max(32,Math.min(2048,Math.round(16*te.fontSize*renderScale)));Font base=loadFont(te.fontMode);if(base==null)base=new Font("SimHei",Font.PLAIN,px);Font font=base.deriveFont(te.bold?Font.BOLD:Font.PLAIN,(float)px);String[] lines=te.text.split("\\n",-1);BufferedImage probe=new BufferedImage(1,1,BufferedImage.TYPE_INT_ARGB);Graphics2D pg=probe.createGraphics();pg.setFont(font);int width=1;int[] widths=new int[lines.length];for(int i=0;i<lines.length;i++){widths[i]=pg.getFontMetrics().stringWidth(lines[i]);width=Math.max(width,widths[i]);}int lineHeight=pg.getFontMetrics().getHeight();pg.dispose();BufferedImage image=new BufferedImage(width+4,lineHeight*lines.length+4,BufferedImage.TYPE_INT_ARGB);Graphics2D g=image.createGraphics();g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS,RenderingHints.VALUE_FRACTIONALMETRICS_ON);g.setFont(font);g.setColor(new java.awt.Color(te.color|0xFF000000,true));int baseLine=g.getFontMetrics().getAscent()+1;for(int i=0;i<lines.length;i++){int lineX=2+(te.alignment==0?0:te.alignment==2?width-widths[i]:(width-widths[i])/2);g.drawString(lines[i],lineX,baseLine+i*lineHeight);}g.dispose();TextureManager tm=Minecraft.getMinecraft().getTextureManager();ResourceLocation loc=tm.getDynamicTextureLocation("chihocraft_write_on_road_text_"+System.identityHashCode(te),new DynamicTexture(image));tm.bindTexture(loc);GL11.glTexParameteri(GL11.GL_TEXTURE_2D,GL11.GL_TEXTURE_MIN_FILTER,GL11.GL_LINEAR);GL11.glTexParameteri(GL11.GL_TEXTURE_2D,GL11.GL_TEXTURE_MAG_FILTER,GL11.GL_LINEAR);RenderedText result=new RenderedText(loc,image.getWidth()/renderScale,image.getHeight()/renderScale,te.renderRevision);cache.put(te,result);return result;}
 private Font loadFont(int mode){Font cached=fonts.get(mode);if(cached!=null)return cached;String name;switch(mode){case 1:name="simhei.ttf";break;case 2:name="alte_din_1451_mittelschrift_regular.ttf";break;case 3:name="terminus_regular.ttf";break;case 4:name="sarasa_gothic_cl_regular.ttf";break;case 5:name="sarasa_gothic_hc_regular.ttf";break;case 6:name="sarasa_gothic_j_regular.ttf";break;default:return null;}try{InputStream in=Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation(ChihoCraftWriteOnRoadMod.MODID,"fonts/"+name)).getInputStream();Font loaded=Font.createFont(Font.TRUETYPE_FONT,in);in.close();fonts.put(mode,loaded);return loaded;}catch(Exception e){return null;}}
 private void drawTexture(RenderedText rt,int lightX,int lightY){Minecraft.getMinecraft().getTextureManager().bindTexture(rt.texture);Tessellator t=Tessellator.getInstance();BufferBuilder b=t.getBuffer();float hw=rt.width/2f,hh=rt.height/2f;b.begin(7,DefaultVertexFormats.POSITION_TEX_LMAP_COLOR);b.pos(-hw,-hh,0).tex(0,0).lightmap(lightX,lightY).color(255,255,255,255).endVertex();b.pos(hw,-hh,0).tex(1,0).lightmap(lightX,lightY).color(255,255,255,255).endVertex();b.pos(hw,hh,0).tex(1,1).lightmap(lightX,lightY).color(255,255,255,255).endVertex();b.pos(-hw,hh,0).tex(0,1).lightmap(lightX,lightY).color(255,255,255,255).endVertex();t.draw();}
 private static class RenderedText{final ResourceLocation texture;final float width,height;final int revision;RenderedText(ResourceLocation t,float w,float h,int r){texture=t;width=w;height=h;revision=r;}}
}






