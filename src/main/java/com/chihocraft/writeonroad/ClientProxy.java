package com.chihocraft.writeonroad;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraftforge.common.MinecraftForge;
public class ClientProxy extends CommonProxy {
 @Override public void preInit() {
  TextMarkerRenderer renderer=new TextMarkerRenderer();
  ClientRegistry.bindTileEntitySpecialRenderer(TileEntityTextMarker.class,renderer);
  MinecraftForge.EVENT_BUS.register(renderer);
  ((IReloadableResourceManager)Minecraft.getMinecraft().getResourceManager()).registerReloadListener(renderer);
 }
 @Override public void openGui(EntityPlayer p, World w, int x, int y, int z) { Minecraft.getMinecraft().displayGuiScreen(new GuiTextMarker(p, w, x, y, z)); }
}



