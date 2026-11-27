package com.chihocraft.writeonroad;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.Packet;
import net.minecraft.util.math.BlockPos;
public class TileEntityTextMarker extends TileEntity {
 public String text="ROAD"; public int color=0xFFFFFF; public float fontSize=1.0f; public float offsetX=0,offsetY=0.02f,offsetZ=0; public float scaleX=1,scaleY=1,scaleZ=1; public int alignment=1;
 @Override public NBTTagCompound writeToNBT(NBTTagCompound n){super.writeToNBT(n); n.setString("Text",text); n.setInteger("Color",color); n.setFloat("FontSize",fontSize); n.setFloat("OffsetX",offsetX); n.setFloat("OffsetY",offsetY); n.setFloat("OffsetZ",offsetZ); n.setFloat("ScaleX",scaleX); n.setFloat("ScaleY",scaleY); n.setFloat("ScaleZ",scaleZ); n.setInteger("Alignment",alignment); return n;}
 @Override public void readFromNBT(NBTTagCompound n){super.readFromNBT(n); text=n.getString("Text"); color=n.hasKey("Color")?n.getInteger("Color"):0xFFFFFF; fontSize=n.hasKey("FontSize")?n.getFloat("FontSize"):1; offsetX=n.getFloat("OffsetX"); offsetY=n.hasKey("OffsetY")?n.getFloat("OffsetY"):0.02f; offsetZ=n.getFloat("OffsetZ"); scaleX=n.hasKey("ScaleX")?n.getFloat("ScaleX"):1; scaleY=n.hasKey("ScaleY")?n.getFloat("ScaleY"):1; scaleZ=n.hasKey("ScaleZ")?n.getFloat("ScaleZ"):1; alignment=n.hasKey("Alignment")?n.getInteger("Alignment"):1; }
 public void apply(String t,int c,float fs,float ox,float oy,float oz,float sx,float sy,float sz,int a){text=t==null?"":t.substring(0,Math.min(256,t.length()));color=c&0xFFFFFF;fontSize=clamp(fs,.05f,8);offsetX=clamp(ox,-2,2);offsetY=clamp(oy,-2,2);offsetZ=clamp(oz,-2,2);scaleX=clamp(sx,.05f,8);scaleY=clamp(sy,.05f,8);scaleZ=clamp(sz,.05f,8);alignment=Math.max(0,Math.min(2,a)); markDirty(); if(world!=null){world.notifyBlockUpdate(pos,world.getBlockState(pos),world.getBlockState(pos),3);}}
 private float clamp(float v,float min,float max){return Math.max(min,Math.min(max,v));}
 @Override public NBTTagCompound getUpdateTag(){return writeToNBT(new NBTTagCompound());}
 @Override public SPacketUpdateTileEntity getUpdatePacket(){return new SPacketUpdateTileEntity(pos,1,getUpdateTag());}
 @Override public void onDataPacket(NetworkManager net,SPacketUpdateTileEntity p){readFromNBT(p.getNbtCompound());}
}


