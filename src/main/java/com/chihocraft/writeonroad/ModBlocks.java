package com.chihocraft.writeonroad;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
public class ModBlocks {
 public static BlockTextMarker TEXT_MARKER;
 public static void init() { TEXT_MARKER = new BlockTextMarker(); GameRegistry.registerTileEntity(TileEntityTextMarker.class, ChihoCraftWriteOnRoadMod.MODID+":text_marker"); }
 @Mod.EventBusSubscriber(modid=ChihoCraftWriteOnRoadMod.MODID)
 public static class Registration { @SubscribeEvent public static void blocks(RegistryEvent.Register<Block> e) { e.getRegistry().register(TEXT_MARKER); } @SubscribeEvent public static void items(RegistryEvent.Register<Item> e) { e.getRegistry().register(new ItemBlock(TEXT_MARKER).setRegistryName(TEXT_MARKER.getRegistryName()).setUnlocalizedName(TEXT_MARKER.getUnlocalizedName())); } }
 @SideOnly(Side.CLIENT) public static void registerModels() { ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(TEXT_MARKER),0,new ModelResourceLocation(TEXT_MARKER.getRegistryName(),"inventory")); }
}


