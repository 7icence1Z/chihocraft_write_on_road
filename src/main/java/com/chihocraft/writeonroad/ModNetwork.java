package com.chihocraft.writeonroad;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.NetworkRegistry;
public class ModNetwork { public static SimpleNetworkWrapper CHANNEL; public static void init(){CHANNEL=NetworkRegistry.INSTANCE.newSimpleChannel(ChihoCraftWriteOnRoadMod.MODID); CHANNEL.registerMessage(PacketTextMarker.Handler.class,PacketTextMarker.class,0,Side.SERVER);}}


