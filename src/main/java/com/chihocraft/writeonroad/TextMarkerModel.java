package com.chihocraft.writeonroad;

import java.util.Collections;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;

/** A cached, upward-facing block-model quad using the generated text texture. */
public class TextMarkerModel implements IBakedModel {
 private final List<BakedQuad> quads;
 private final TextureAtlasSprite sprite=new TextureAtlasSprite(ChihoCraftWriteOnRoadMod.MODID+":text"){};

 public TextMarkerModel(TileEntityTextMarker marker,float width,float height,EnumFacing facing){
  sprite.setIconWidth(16);sprite.setIconHeight(16);sprite.initSprite(16,16,0,0,false);
  VertexFormat format=DefaultVertexFormats.BLOCK;
  UnpackedBakedQuad.Builder builder=new UnpackedBakedQuad.Builder(format);
  builder.setTexture(sprite);builder.setQuadOrientation(EnumFacing.UP);
  builder.setApplyDiffuseLighting(true);builder.setContractUVs(false);
  float fontScale=marker.fontMode==0?marker.fontSize:1;
  double angle=Math.toRadians(marker.rotation),direction=Math.toRadians(-facing.getHorizontalAngle());
  float[][] uv={{0,0},{0,1},{1,1},{1,0}};
  for(float[] corner:uv){
   double px=(corner[0]-.5)*width*marker.scaleX*fontScale/40;
   double py=((corner[1]-.5)*height+(marker.fontMode==0?5:0))*marker.scaleY*fontScale/40;
   double rx=px*Math.cos(angle)-py*Math.sin(angle),rz=px*Math.sin(angle)+py*Math.cos(angle);
   float x=(float)(.5+marker.offsetX+rx*Math.cos(direction)+rz*Math.sin(direction));
   float y=.012f+marker.offsetY;
   float z=(float)(.5+marker.offsetZ-rx*Math.sin(direction)+rz*Math.cos(direction));
   for(int element=0;element<format.getElementCount();element++){
    VertexFormatElement part=format.getElement(element);
    switch(part.getUsage()){
     case POSITION:builder.put(element,x,y,z,1);break;
     case COLOR:builder.put(element,1,1,1,1-marker.transparency/100f);break;
     case UV:if(part.getIndex()==0)builder.put(element,corner[0],corner[1],0,1);else builder.put(element,0,0,0,1);break;
     case NORMAL:builder.put(element,0,1,0,0);break;
     default:builder.put(element);break;
    }
   }
  }
  quads=Collections.<BakedQuad>singletonList(builder.build());
 }

 @Override public List<BakedQuad> getQuads(IBlockState state,EnumFacing side,long seed){return side==null?quads:Collections.<BakedQuad>emptyList();}
 @Override public boolean isAmbientOcclusion(){return true;}
 @Override public boolean isGui3d(){return false;}
 @Override public boolean isBuiltInRenderer(){return false;}
 @Override public TextureAtlasSprite getParticleTexture(){return sprite;}
 @Override public ItemOverrideList getOverrides(){return ItemOverrideList.NONE;}
}
