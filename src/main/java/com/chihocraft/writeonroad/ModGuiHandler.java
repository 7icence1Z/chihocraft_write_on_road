package com.chihocraft.writeonroad;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
public class ModGuiHandler implements IGuiHandler {
 public Object getServerGuiElement(int id, EntityPlayer p, World w, int x, int y, int z) { return null; }
 public Object getClientGuiElement(int id, EntityPlayer p, World w, int x, int y, int z) { return new GuiTextMarker(p,w,x,y,z); }
}


