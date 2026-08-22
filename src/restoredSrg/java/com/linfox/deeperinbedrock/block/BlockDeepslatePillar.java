package com.linfox.deeperinbedrock.block;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import com.linfox.deeperinbedrock.world.WorldDeeperLayer1;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockReed;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenReed;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BlockDeepslatePillar
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:deepslate_pillar")
    public static final Block block = null;

    public BlockDeepslatePillar(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 43);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> new BlockCustomFlower());
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:deepslate_pillar", "inventory"));
    }

    @Override
    public void generateWorld(Random random, int chunkX, int chunkZ, World world, int dimID, IChunkGenerator cg, IChunkProvider cp) {
        boolean dimensionCriteria = false;
        if (dimID == WorldDeeperLayer1.DIMID) {
            dimensionCriteria = true;
        }
        if (!dimensionCriteria) {
            return;
        }
        boolean biomeCriteria = false;
        Biome biome = world.func_180494_b(new BlockPos(chunkX, 128, chunkZ));
        if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome)).equals((Object)new ResourceLocation("stacked_dimensions_warden:abandoned_civilization"))) {
            biomeCriteria = true;
        }
        if (!biomeCriteria) {
            return;
        }
        for (int i = 0; i < 15; ++i) {
            int l6 = chunkX + random.nextInt(16) + 8;
            int i11 = random.nextInt(128);
            int l14 = chunkZ + random.nextInt(16) + 8;
            new WorldGenReed(){

                public boolean func_180709_b(World world, Random random, BlockPos pos) {
                    for (int i = 0; i < 20; ++i) {
                        BlockPos blockpos1 = pos.func_177982_a(random.nextInt(4) - random.nextInt(4), 0, random.nextInt(4) - random.nextInt(4));
                        if (!world.func_175623_d(blockpos1)) continue;
                        BlockPos blockpos2 = blockpos1.func_177977_b();
                        int j = 1 + random.nextInt(random.nextInt(11) + 1);
                        j = Math.min(11, j);
                        for (int k = 0; k < j; ++k) {
                            if (!((BlockReed)block).func_176354_d(world, blockpos1)) continue;
                            world.func_180501_a(blockpos1.func_177981_b(k), block.func_176223_P(), 2);
                        }
                    }
                    return true;
                }
            }.func_180709_b(world, random, new BlockPos(l6, i11, l14));
        }
    }

    public static class BlockCustomFlower
    extends BlockReed {
        public BlockCustomFlower() {
            this.func_149672_a(SoundType.field_185851_d);
            this.func_149647_a(TabDeeperInBedrockCreativeTab.tab);
            this.func_149711_c(2.0f);
            this.func_149752_b(6.0f);
            this.func_149715_a(0.0f);
            this.func_149663_c("deepslate_pillar");
            this.setRegistryName("deepslate_pillar");
        }

        public int getFlammability(IBlockAccess world, BlockPos pos, EnumFacing face) {
            return 100;
        }

        public int getFireSpreadSpeed(IBlockAccess world, BlockPos pos, EnumFacing face) {
            return 60;
        }

        public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
            drops.add((Object)new ItemStack((Block)this));
        }

        public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
            return new ItemStack(Item.func_150898_a((Block)this), 1, this.func_180651_a(state));
        }

        public EnumPlantType getPlantType(IBlockAccess world, BlockPos pos) {
            return EnumPlantType.Cave;
        }

        public boolean func_176196_c(World world, BlockPos pos) {
            Block block2 = world.func_180495_p(pos.func_177977_b()).func_177230_c();
            return block2.canSustainPlant(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this) || block2 == block;
        }

        @SideOnly(value=Side.CLIENT)
        public int colorMultiplier(IBlockAccess p_149720_1_, BlockPos pos, int pass) {
            return 0xFFFFFF;
        }

        public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
            if ((world.func_180495_p(pos.func_177977_b()).func_177230_c() == block || this.func_176353_e(world, pos, state)) && world.func_175623_d(pos.func_177984_a())) {
                int l = 1;
                while (world.func_180495_p(pos.func_177979_c(l)).func_177230_c() == this) {
                    ++l;
                }
                if (l < 11) {
                    int i1 = (Integer)state.func_177229_b((IProperty)field_176355_a);
                    if (i1 == 15) {
                        world.func_175656_a(pos.func_177984_a(), this.func_176223_P());
                        world.func_180501_a(pos, state.func_177226_a((IProperty)field_176355_a, (Comparable)Integer.valueOf(0)), 4);
                    } else {
                        world.func_180501_a(pos, state.func_177226_a((IProperty)field_176355_a, (Comparable)Integer.valueOf(i1 + 1)), 4);
                    }
                }
            }
        }
    }
}

