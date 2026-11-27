package com.chihocraft.writeonroad;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = ChihoCraftWriteOnRoadMod.MODID, name = ChihoCraftWriteOnRoadMod.NAME, version = ChihoCraftWriteOnRoadMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class ChihoCraftWriteOnRoadMod {
    public static final String MODID = "chihocraft_write_on_road";
    public static final String NAME = "ChihoCraft Write On Road";
    public static final String VERSION = "1.0.0";
    @Mod.Instance(MODID) public static ChihoCraftWriteOnRoadMod INSTANCE;
    @SidedProxy(clientSide = "com.chihocraft.writeonroad.ClientProxy", serverSide = "com.chihocraft.writeonroad.CommonProxy")
    public static CommonProxy proxy;
    public static final CreativeTabs ROAD_TAB = new CreativeTabs("chihocraftWriteOnRoad") {
        @Override public ItemStack getTabIconItem() { return new ItemStack(ModBlocks.TEXT_MARKER); }
    };
    @Mod.EventHandler public void preInit(FMLPreInitializationEvent e) { ModBlocks.init(); ModNetwork.init(); proxy.preInit(); }
    @Mod.EventHandler public void init(FMLInitializationEvent e) { NetworkRegistry.INSTANCE.registerGuiHandler(this, new ModGuiHandler()); proxy.init(); }
}



