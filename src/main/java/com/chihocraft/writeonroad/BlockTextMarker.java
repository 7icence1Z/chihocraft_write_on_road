package com.chihocraft.writeonroad;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import com.chihocraft.chihocraftcustomized.ChihoCraftCustomized;
import net.minecraft.world.IBlockAccess;
public class BlockTextMarker extends BlockContainer {
 public static final PropertyDirection FACING = BlockHorizontal.FACING;
 public BlockTextMarker() { super(Material.WOOD); setRegistryName(ChihoCraftWriteOnRoadMod.MODID,"text_marker"); setUnlocalizedName(ChihoCraftWriteOnRoadMod.MODID+".text_marker"); setCreativeTab(ChihoCraftCustomized.ROADOTHERS_TAB); setHardness(0.5F); setLightOpacity(0); setLightLevel(0); }
 @Override public TileEntity createNewTileEntity(World w,int meta) { return new TileEntityTextMarker(); }
 @Override public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(FACING, EnumFacing.getHorizontal(meta & 3)); }
 @Override public int getMetaFromState(IBlockState s) { return s.getValue(FACING).getHorizontalIndex(); }
 @Override protected net.minecraft.block.state.BlockStateContainer createBlockState() { return new net.minecraft.block.state.BlockStateContainer(this,FACING); }
 @Override public IBlockState getStateForPlacement(World w, BlockPos p, EnumFacing side, float hx,float hy,float hz,int meta,EntityLivingBase placer) { return getDefaultState().withProperty(FACING, placer.getHorizontalFacing().getOpposite()); }
 @Override public boolean onBlockActivated(World w, BlockPos p, IBlockState s, EntityPlayer player, EnumHand hand, EnumFacing side,float hx,float hy,float hz) { if (!w.isRemote) return true; ChihoCraftWriteOnRoadMod.proxy.openGui(player,w,p.getX(),p.getY(),p.getZ()); return true; }
 @Override public void breakBlock(World w, BlockPos p, IBlockState s) { super.breakBlock(w,p,s); }
 private static final AxisAlignedBB SELECT_BOX = new AxisAlignedBB(-0.5, 0, -0.5, 1.5, 0.008, 1.5);
 @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return SELECT_BOX; }
 @Override public AxisAlignedBB getCollisionBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return Block.NULL_AABB; }
 @Override public boolean isOpaqueCube(IBlockState s) { return false; }
 @Override public boolean isFullCube(IBlockState s) { return false; }
 @Override public BlockFaceShape getBlockFaceShape(IBlockAccess w,IBlockState s,BlockPos p,EnumFacing f) { return f == EnumFacing.DOWN ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED; }
}







