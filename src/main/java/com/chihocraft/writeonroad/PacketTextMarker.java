package com.chihocraft.writeonroad;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
public class PacketTextMarker implements IMessage {
 public int x,y,z,color,fontMode,alignment,transparency; public boolean bold; public String text; public float fontSize,ox,oy,oz,rotation,sx,sy,sz;
 public PacketTextMarker(){}
 public PacketTextMarker(BlockPos p,String t,int c,float fs,float a,float b,float d,float r,float e,float f,float g,int fm,boolean bo,int al,int tr){x=p.getX();y=p.getY();z=p.getZ();text=t;color=c;fontSize=fs;ox=a;oy=b;oz=d;rotation=r;sx=e;sy=f;sz=g;fontMode=fm;bold=bo;alignment=al;transparency=tr;}
 public void toBytes(ByteBuf b){PacketBuffer p=new PacketBuffer(b);p.writeInt(x);p.writeInt(y);p.writeInt(z);p.writeString(text==null?"":text);p.writeInt(color);p.writeFloat(fontSize);p.writeFloat(ox);p.writeFloat(oy);p.writeFloat(oz);p.writeFloat(rotation);p.writeFloat(sx);p.writeFloat(sy);p.writeFloat(sz);p.writeInt(fontMode);p.writeBoolean(bold);p.writeInt(alignment);p.writeInt(transparency);}
 public void fromBytes(ByteBuf b){PacketBuffer p=new PacketBuffer(b);x=p.readInt();y=p.readInt();z=p.readInt();text=p.readString(256);color=p.readInt();fontSize=p.readFloat();ox=p.readFloat();oy=p.readFloat();oz=p.readFloat();rotation=p.readFloat();sx=p.readFloat();sy=p.readFloat();sz=p.readFloat();fontMode=p.readInt();bold=p.readBoolean();alignment=p.readInt();transparency=p.readInt();}
 public static class Handler implements IMessageHandler<PacketTextMarker,IMessage>{public IMessage onMessage(PacketTextMarker m,MessageContext c){EntityPlayerMP p=c.getServerHandler().player;p.getServerWorld().addScheduledTask(()->{if(p.getDistanceSq(m.x+.5,m.y+.5,m.z+.5)<64){net.minecraft.tileentity.TileEntity t=p.world.getTileEntity(new BlockPos(m.x,m.y,m.z));if(t instanceof TileEntityTextMarker)((TileEntityTextMarker)t).apply(m.text,m.color,m.fontSize,m.ox,m.oy,m.oz,m.rotation,m.sx,m.sy,m.sz,m.fontMode,m.bold,m.alignment,m.transparency);}});return null;}}
}
