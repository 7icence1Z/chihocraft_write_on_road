package com.chihocraft.writeonroad;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
public class TileEntityTextMarker extends TileEntity {
 // Text can extend beyond its block and must remain visible anywhere in loaded chunks.
 @Override @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
 public net.minecraft.util.math.AxisAlignedBB getRenderBoundingBox(){return INFINITE_EXTENT_AABB;}
 @Override @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
 public double getMaxRenderDistanceSquared(){return Double.MAX_VALUE;}
 public String text="ROAD"; public int color=0xFFFFFF; public float fontSize=1.0f; public float offsetX=0,offsetY=0.02f,offsetZ=0; public float rotation; public float scaleX=1,scaleY=1,scaleZ=1; public int fontMode=0; public boolean bold=false; public int alignment=1; public int transparency=0; public transient int renderRevision;
 @Override public NBTTagCompound writeToNBT(NBTTagCompound n){super.writeToNBT(n); n.setString("Text",text); n.setInteger("Color",color); n.setFloat("FontSize",fontSize); n.setFloat("OffsetX",offsetX); n.setFloat("OffsetY",offsetY); n.setFloat("OffsetZ",offsetZ); n.setFloat("Rotation",rotation); n.setFloat("ScaleX",scaleX); n.setFloat("ScaleY",scaleY); n.setFloat("ScaleZ",scaleZ); n.setInteger("FontMode",fontMode); n.setBoolean("Bold",bold); n.setInteger("Alignment",alignment); n.setInteger("Transparency",transparency); return n;}
 @Override public void readFromNBT(NBTTagCompound n){super.readFromNBT(n); text=n.getString("Text"); color=n.hasKey("Color")?n.getInteger("Color"):0xFFFFFF; fontSize=n.hasKey("FontSize")?n.getFloat("FontSize"):1; offsetX=n.getFloat("OffsetX"); offsetY=n.hasKey("OffsetY")?n.getFloat("OffsetY"):0.02f; offsetZ=n.getFloat("OffsetZ"); rotation=n.hasKey("Rotation")?n.getFloat("Rotation"):0; scaleX=n.hasKey("ScaleX")?n.getFloat("ScaleX"):1; scaleY=n.hasKey("ScaleY")?n.getFloat("ScaleY"):1; scaleZ=n.hasKey("ScaleZ")?n.getFloat("ScaleZ"):1; fontMode=n.hasKey("FontMode")?Math.max(0,Math.min(6,n.getInteger("FontMode"))):0; bold=n.getBoolean("Bold"); alignment=n.hasKey("Alignment")?Math.max(0,Math.min(2,n.getInteger("Alignment"))):1; transparency=n.hasKey("Transparency")?Math.max(0,Math.min(100,n.getInteger("Transparency"))):0; renderRevision++; }
 public void apply(String t,int c,float fs,float ox,float oy,float oz,float r,float sx,float sy,float sz,int fm,boolean b,int a,int tr){text=t==null?"":t.substring(0,Math.min(256,t.length()));color=c&0xFFFFFF;fontSize=clamp(fs,.5f,15f);offsetX=clamp(ox,-2,2);offsetY=clamp(oy,-2,2);offsetZ=clamp(oz,-2,2);rotation=clamp(r,-360,360);scaleX=clamp(sx,.05f,8);scaleY=clamp(sy,.05f,8);scaleZ=clamp(sz,.05f,8);fontMode=Math.max(0,Math.min(6,fm));bold=b;alignment=Math.max(0,Math.min(2,a));transparency=Math.max(0,Math.min(100,tr));renderRevision++;markDirty();if(world!=null)world.notifyBlockUpdate(pos,world.getBlockState(pos),world.getBlockState(pos),3);}
 private float clamp(float v,float min,float max){return Math.max(min,Math.min(max,v));}
 @Override public NBTTagCompound getUpdateTag(){return writeToNBT(new NBTTagCompound());}
 @Override public SPacketUpdateTileEntity getUpdatePacket(){return new SPacketUpdateTileEntity(pos,1,getUpdateTag());}
 @Override public void onDataPacket(NetworkManager net,SPacketUpdateTileEntity p){readFromNBT(p.getNbtCompound());}
}


