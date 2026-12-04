package com.chihocraft.writeonroad;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.opengl.GL11;
public class TextMarkerRenderer extends TileEntitySpecialRenderer<TileEntityTextMarker> implements IResourceManagerReloadListener {
 private final Map<TileEntityTextMarker,RenderedText> cache=new HashMap<TileEntityTextMarker,RenderedText>();
 private final Map<Integer,Font> fonts=new HashMap<Integer,Font>();
 private int cleanupTicks;
 private MinecraftTextRasterizer minecraftFont;

 @Override public boolean isGlobalRenderer(TileEntityTextMarker te){return true;}

 @Override public void render(TileEntityTextMarker te,double x,double y,double z,float partial,int destroy,float alpha){
  // Global render entries can outlive a chunk briefly while its rebuild is queued.
  if(te==null)return;
  if(te.isInvalid()||te.getWorld()==null||!te.getWorld().isBlockLoaded(te.getPos())){release(te);return;}
  if(te.text==null||te.text.isEmpty()){release(te);return;}
  float opacity=1f-te.transparency/100f;
  if(opacity<=0)return;
  GlStateManager.pushMatrix();
  GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
  boolean alphaEnabled=GL11.glIsEnabled(GL11.GL_ALPHA_TEST);
  // Use the world's lightmap without adding fixed-function entity lighting.
  GlStateManager.disableLighting();GlStateManager.enableTexture2D();
  GlStateManager.enableBlend();GlStateManager.tryBlendFuncSeparate(770,771,1,0);
  GlStateManager.disableCull();GlStateManager.enableDepth();GlStateManager.depthMask(false);
  try {
   RenderedText rt=getText(te);
   GlStateManager.disableAlpha();
   GlStateManager.doPolygonOffset(-1f,-1f);GlStateManager.enablePolygonOffset();
   GlStateManager.translate(x,y,z);
   drawModel(rt,te.getWorld().getBlockState(te.getPos()),te.getWorld(),te.getPos());
  } finally {
   GlStateManager.disablePolygonOffset();GlStateManager.depthMask(true);GlStateManager.enableCull();
   GlStateManager.disableBlend();GlStateManager.enableLighting();
   if(alphaEnabled)GlStateManager.enableAlpha();else GlStateManager.disableAlpha();
   GlStateManager.color(1,1,1,1);GlStateManager.popMatrix();
  }
 }

 private RenderedText getText(TileEntityTextMarker te){
  RenderedText old=cache.get(te);
  EnumFacing facing=te.getWorld().getBlockState(te.getPos()).getValue(BlockTextMarker.FACING);
  if(old!=null&&old.revision==te.renderRevision&&old.facing==facing&&old.vertexSize==DefaultVertexFormats.BLOCK.getNextOffset())return old;
  release(te);
  RenderedText result=te.fontMode==0?getMinecraftText(te):getCustomText(te);
  if(result!=null)cache.put(te,result);
  return result;
 }

 private RenderedText getMinecraftText(TileEntityTextMarker te){
  Minecraft mc=Minecraft.getMinecraft();
  FontRenderer nativeFont=mc.fontRenderer;
  if(minecraftFont==null)minecraftFont=new MinecraftTextRasterizer(mc.gameSettings,nativeFont.getUnicodeFlag());
  minecraftFont.setUnicodeFlag(nativeFont.getUnicodeFlag());
  minecraftFont.setBidiFlag(nativeFont.getBidiFlag());
  int width=1;
  for(String line:te.text.split("\\n",-1))width=Math.max(width,minecraftFont.getStringWidth(line));
  width+=4;
  int height=te.text.split("\\n",-1).length*10+4;
  BufferedImage image=minecraftFont.render(te,width,height,Math.min(2048,Minecraft.getGLMaximumTextureSize()));
  return upload(te,image,width,height,GL11.GL_NEAREST);
 }

 private RenderedText upload(TileEntityTextMarker te,BufferedImage image,float width,float height,int filter){
  TextureManager tm=Minecraft.getMinecraft().getTextureManager();
  ResourceLocation loc=tm.getDynamicTextureLocation("chihocraft_write_on_road_text",new DynamicTexture(image));
  tm.bindTexture(loc);
  GL11.glTexParameteri(GL11.GL_TEXTURE_2D,GL11.GL_TEXTURE_MIN_FILTER,filter);
  GL11.glTexParameteri(GL11.GL_TEXTURE_2D,GL11.GL_TEXTURE_MAG_FILTER,filter);
  EnumFacing facing=te.getWorld().getBlockState(te.getPos()).getValue(BlockTextMarker.FACING);
  return new RenderedText(loc,new TextMarkerModel(te,width,height,facing),te.renderRevision,facing);
 }

 private void release(TileEntityTextMarker te){
  RenderedText old=cache.remove(te);
  if(old!=null)Minecraft.getMinecraft().getTextureManager().deleteTexture(old.texture);
 }

 @SubscribeEvent public void onChunkUnload(ChunkEvent.Unload event){
  if(!event.getWorld().isRemote)return;
  Iterator<Map.Entry<TileEntityTextMarker,RenderedText>> it=cache.entrySet().iterator();
  while(it.hasNext()){
   Map.Entry<TileEntityTextMarker,RenderedText> entry=it.next();
   TileEntityTextMarker te=entry.getKey();
   if(te.getWorld()==event.getWorld()&&(te.getPos().getX()>>4)==event.getChunk().x&&(te.getPos().getZ()>>4)==event.getChunk().z){
    Minecraft.getMinecraft().getTextureManager().deleteTexture(entry.getValue().texture);it.remove();
   }
  }
 }

 @SubscribeEvent public void onWorldUnload(WorldEvent.Unload event){if(event.getWorld().isRemote)clearCache();}
 @SubscribeEvent public void onClientTick(TickEvent.ClientTickEvent event){
  if(event.phase!=TickEvent.Phase.END||++cleanupTicks<20)return;
  cleanupTicks=0;
  Iterator<Map.Entry<TileEntityTextMarker,RenderedText>> it=cache.entrySet().iterator();
  while(it.hasNext()){
   Map.Entry<TileEntityTextMarker,RenderedText> entry=it.next();
   TileEntityTextMarker te=entry.getKey();
   if(te.isInvalid()||te.getWorld()!=Minecraft.getMinecraft().world){
    Minecraft.getMinecraft().getTextureManager().deleteTexture(entry.getValue().texture);it.remove();
   }
  }
 }
 @Override public void onResourceManagerReload(IResourceManager manager){clearCache();fonts.clear();minecraftFont=null;}
 private void clearCache(){
  for(RenderedText text:cache.values())Minecraft.getMinecraft().getTextureManager().deleteTexture(text.texture);
  cache.clear();
 }
 private RenderedText getCustomText(TileEntityTextMarker te){
  float renderScale=Math.max(1f,Math.max(te.scaleX,Math.max(te.scaleY,te.scaleZ)))*4f;
  int px=Math.max(32,Math.min(2048,Math.round(16*te.fontSize*renderScale)));
  Font base=loadFont(te.fontMode);
  if(base==null)base=new Font("SimHei",Font.PLAIN,px);
  Font font=base.deriveFont(te.bold?Font.BOLD:Font.PLAIN,(float)px);
  String[] lines=te.text.split("\\n",-1);
  BufferedImage probe=new BufferedImage(1,1,BufferedImage.TYPE_INT_ARGB);
  Graphics2D pg=probe.createGraphics();pg.setFont(font);
  int width=1;int[] widths=new int[lines.length];
  for(int i=0;i<lines.length;i++){widths[i]=pg.getFontMetrics().stringWidth(lines[i]);width=Math.max(width,widths[i]);}
  int lineHeight=pg.getFontMetrics().getHeight();pg.dispose();
  int height=lineHeight*lines.length+4;
  int limit=Math.min(2048,Minecraft.getGLMaximumTextureSize());
  float sample=Math.min(1f,Math.min((float)limit/(width+4),(float)limit/height));
  BufferedImage image=new BufferedImage(Math.max(1,(int)Math.ceil((width+4)*sample)),Math.max(1,(int)Math.ceil(height*sample)),BufferedImage.TYPE_INT_ARGB);
  Graphics2D g=image.createGraphics();g.scale(sample,sample);
  g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
  g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS,RenderingHints.VALUE_FRACTIONALMETRICS_ON);
  g.setFont(font);g.setColor(new java.awt.Color(te.color|0xFF000000,true));
  int baseLine=g.getFontMetrics().getAscent()+1;
  for(int i=0;i<lines.length;i++){
   int lineX=2+(te.alignment==0?0:te.alignment==2?width-widths[i]:(width-widths[i])/2);
   g.drawString(lines[i],lineX,baseLine+i*lineHeight);
  }
  g.dispose();
  return upload(te,image,(width+4)/renderScale,height/renderScale,GL11.GL_LINEAR);
 }
 private Font loadFont(int mode){Font cached=fonts.get(mode);if(cached!=null)return cached;String name;switch(mode){case 1:name="simhei.ttf";break;case 2:name="alte_din_1451_mittelschrift_regular.ttf";break;case 3:name="terminus_regular.ttf";break;case 4:name="sarasa_gothic_cl_regular.ttf";break;case 5:name="sarasa_gothic_hc_regular.ttf";break;case 6:name="sarasa_gothic_j_regular.ttf";break;default:return null;}try{InputStream in=Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation(ChihoCraftWriteOnRoadMod.MODID,"fonts/"+name)).getInputStream();Font loaded=Font.createFont(Font.TRUETYPE_FONT,in);in.close();fonts.put(mode,loaded);return loaded;}catch(Exception e){return null;}}
 private void drawModel(RenderedText rt,IBlockState state,IBlockAccess world,BlockPos pos){
  Minecraft mc=Minecraft.getMinecraft();
  GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
  boolean lightmapEnabled=GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
  GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
  mc.entityRenderer.enableLightmap();
  BufferBuilder buffer=Tessellator.getInstance().getBuffer();
  try {
   mc.getTextureManager().bindTexture(rt.texture);
   GlStateManager.color(1,1,1,1);
   buffer.begin(GL11.GL_QUADS,DefaultVertexFormats.BLOCK);
   buffer.setTranslation(-pos.getX(),-pos.getY(),-pos.getZ());
   mc.getBlockRendererDispatcher().getBlockModelRenderer().renderModel(world,rt.model,state,pos,buffer,false);
   Tessellator.getInstance().draw();
  } finally {
   buffer.setTranslation(0,0,0);
   if(!lightmapEnabled)mc.entityRenderer.disableLightmap();
  }
 }
 private static class RenderedText{
  final ResourceLocation texture;final IBakedModel model;final int revision;final EnumFacing facing;
  final int vertexSize=DefaultVertexFormats.BLOCK.getNextOffset();
  RenderedText(ResourceLocation texture,IBakedModel model,int revision,EnumFacing facing){this.texture=texture;this.model=model;this.revision=revision;this.facing=facing;}
 }
}
