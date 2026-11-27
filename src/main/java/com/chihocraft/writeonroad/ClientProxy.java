package com.chihocraft.writeonroad;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.client.registry.ClientRegistry;
public class ClientProxy extends CommonProxy {
 @Override public void preInit() { ClientRegistry.bindTileEntitySpecialRenderer(TileEntityTextMarker.class, new TextMarkerRenderer()); ModBlocks.registerModels(); }
 @Override public void openGui(EntityPlayer p, World w, int x, int y, int z) { Minecraft.getMinecraft().displayGuiScreen(new GuiTextMarker(p, w, x, y, z)); }
}


