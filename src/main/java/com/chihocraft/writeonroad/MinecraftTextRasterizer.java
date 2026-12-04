package com.chihocraft.writeonroad;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

/** Uses Minecraft's text layout, but copies glyph pixels without any OpenGL drawing. */
public class MinecraftTextRasterizer extends FontRenderer {
 private static final Field UNDERLINE=ReflectionHelper.findField(FontRenderer.class,"underlineStyle","field_78300_v");
 private static final Field STRIKE=ReflectionHelper.findField(FontRenderer.class,"strikethroughStyle","field_78299_w");
 private final Map<ResourceLocation,BufferedImage> pages=new HashMap<ResourceLocation,BufferedImage>();
 private Graphics2D graphics;
 private int textColor;

 public MinecraftTextRasterizer(GameSettings settings,boolean unicode){
  super(settings,new ResourceLocation("textures/font/ascii.png"),null,unicode);
  BufferedImage ascii=image(locationFontTexture);
  int cellWidth=ascii.getWidth()/16,cellHeight=ascii.getHeight()/16;
  for(int ch=0;ch<256;ch++){
   int last=cellWidth-1;
   while(last>=0){
    boolean empty=true;
    for(int y=0;y<cellHeight;y++)if((ascii.getRGB(ch%16*cellWidth+last,ch/16*cellHeight+y)>>>24)!=0){empty=false;break;}
    if(!empty)break;
    last--;
   }
   charWidth[ch]=(int)(.5f+(last+1)*8f/cellWidth)+1;
  }
 }

 public BufferedImage render(TileEntityTextMarker marker,int width,int height,int limit){
  float sample=Math.min(4f,Math.min((float)limit/width,(float)limit/height));
  BufferedImage result=new BufferedImage(Math.max(1,(int)Math.ceil(width*sample)),Math.max(1,(int)Math.ceil(height*sample)),BufferedImage.TYPE_INT_ARGB);
  graphics=result.createGraphics();
  graphics.scale(sample,sample);
  graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
  try {
   String[] lines=marker.text.split("\\n",-1);
   int max=width-4;
   for(int i=0;i<lines.length;i++){
    int lineWidth=getStringWidth(lines[i]);
    float x=2+(marker.alignment==0?0:marker.alignment==2?max-lineWidth:(max-lineWidth)/2f);
    drawString(lines[i],x,2+i*10,marker.color|0xFF000000,false);
    if(marker.bold)drawString(lines[i],x+.5f,2+i*10,marker.color|0xFF000000,false);
   }
  } finally {graphics.dispose();graphics=null;}
  return result;
 }

 private BufferedImage image(ResourceLocation location){
  BufferedImage result=pages.get(location);
  if(result==null){
   try(IResource resource=getResource(location)){
    result=ImageIO.read(resource.getInputStream());
    if(result==null)throw new IOException("Invalid font image: "+location);
   }catch(IOException e){throw new IllegalStateException("Cannot read Minecraft font "+location,e);}
   pages.put(location,result);
  }
  return result;
 }

 @Override protected float renderDefaultChar(int ch,boolean italic){
  float width=charWidth[ch]-1.01f;
  if(width>0)glyph(image(locationFontTexture),ch%16*8,ch/16*8,width,7.99f,128,width,italic);
  return charWidth[ch];
 }

 @Override protected float renderUnicodeChar(char ch,boolean italic){
  int bounds=glyphWidth[ch]&255;
  if(bounds==0)return 0;
  int left=bounds>>>4,right=(bounds&15)+1;
  float width=right-left-.02f;
  ResourceLocation page=new ResourceLocation(String.format("textures/font/unicode_page_%02x.png",(int)ch/256));
  glyph(image(page),ch%16*16+left,(ch&255)/16*16,width,15.98f,256,width/2f,italic);
  return (right-left)/2f+1;
 }

 private void glyph(BufferedImage page,int x,int y,float width,float height,int atlasSize,float drawnWidth,boolean italic){
  int sx=Math.round(x*(float)page.getWidth()/atlasSize),sy=Math.round(y*(float)page.getHeight()/atlasSize);
  int sw=Math.max(1,Math.round(width*page.getWidth()/atlasSize)),sh=Math.max(1,Math.round(height*page.getHeight()/atlasSize));
  BufferedImage tinted=new BufferedImage(sw,sh,BufferedImage.TYPE_INT_ARGB);
  for(int row=0;row<sh;row++)for(int col=0;col<sw;col++){
   int pixel=page.getRGB(sx+col,sy+row);
   int a=(pixel>>>24)*(textColor>>>24)/255;
   int r=((pixel>>16)&255)*((textColor>>16)&255)/255;
   int g=((pixel>>8)&255)*((textColor>>8)&255)/255;
   int b=(pixel&255)*(textColor&255)/255;
   tinted.setRGB(col,row,(a<<24)|(r<<16)|(g<<8)|b);
  }
  AffineTransform transform=new AffineTransform();
  transform.translate(posX+(italic?1:0),posY);
  if(italic)transform.shear(-2/7.99,0);
  transform.scale(drawnWidth/sw,7.99/sh);
  graphics.drawImage(tinted,transform,null);
 }

 @Override protected void doDraw(float advance){
  try {
   graphics.setColor(new Color(textColor,true));
   if(STRIKE.getBoolean(this))graphics.fill(new Rectangle2D.Float(posX,posY+FONT_HEIGHT/2-1,advance,1));
   if(UNDERLINE.getBoolean(this))graphics.fill(new Rectangle2D.Float(posX-1,posY+FONT_HEIGHT-1,advance+1,1));
  }catch(IllegalAccessException e){throw new IllegalStateException(e);}
  posX+=(int)advance;
 }

 @Override protected void setColor(float r,float g,float b,float a){textColor=new Color(r,g,b,a).getRGB();}
 @Override protected void enableAlpha(){}
 @Override protected void bindTexture(ResourceLocation location){}
}
