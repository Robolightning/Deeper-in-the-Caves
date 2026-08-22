package com.linfox.deeperinbedrock.world.biome;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import com.linfox.deeperinbedrock.block.BlockSculkBlock;
import com.linfox.deeperinbedrock.block.BlockSculkChute;
import com.linfox.deeperinbedrock.block.BlockSculkInfestedSpruceWood;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BiomeDeeperThanBedrockLayer1
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:deeper_dark")
    public static final BiomeGenCustom biome = null;

    public BiomeDeeperThanBedrockLayer1(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 76);
    }

    @Override
    public void initElements() {
        this.elements.biomes.add(() -> new BiomeGenCustom());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        BiomeDictionary.addTypes((Biome)biome, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MAGICAL});
    }

    static class CustomTree
    extends WorldGenAbstractTree {
        CustomTree() {
            super(false);
        }

        public boolean func_180709_b(World world, Random rand, BlockPos position) {
            int height = rand.nextInt(5) + 7;
            boolean spawnTree = true;
            if (position.func_177956_o() >= 1 && position.func_177956_o() + height + 1 <= world.func_72800_K()) {
                for (int j = position.func_177956_o(); j <= position.func_177956_o() + 1 + height; ++j) {
                    int k = 1;
                    if (j == position.func_177956_o()) {
                        k = 0;
                    }
                    if (j >= position.func_177956_o() + height - 1) {
                        k = 2;
                    }
                    for (int px = position.func_177958_n() - k; px <= position.func_177958_n() + k && spawnTree; ++px) {
                        for (int pz = position.func_177952_p() - k; pz <= position.func_177952_p() + k && spawnTree; ++pz) {
                            if (j >= 0 && j < world.func_72800_K()) {
                                if (this.isReplaceable(world, new BlockPos(px, j, pz))) continue;
                                spawnTree = false;
                                continue;
                            }
                            spawnTree = false;
                        }
                    }
                }
                if (!spawnTree) {
                    return false;
                }
                Block ground = world.func_180495_p(position.func_177982_a(0, -1, 0)).func_177230_c();
                Block ground2 = world.func_180495_p(position.func_177982_a(0, -2, 0)).func_177230_c();
                if (ground != BlockSculkChute.block.func_176223_P().func_177230_c() && ground != BlockHardstone.block.func_176223_P().func_177230_c() || ground2 != BlockSculkChute.block.func_176223_P().func_177230_c() && ground2 != BlockHardstone.block.func_176223_P().func_177230_c()) {
                    return false;
                }
                IBlockState state = world.func_180495_p(position.func_177977_b());
                if (position.func_177956_o() < world.func_72800_K() - height - 1) {
                    int genh;
                    world.func_180501_a(position.func_177977_b(), BlockHardstone.block.func_176223_P(), 2);
                    for (genh = position.func_177956_o() - 3 + height; genh <= position.func_177956_o() + height; ++genh) {
                        int i4 = genh - (position.func_177956_o() + height);
                        int j1 = (int)(1.0 - (double)i4 * 0.5);
                        for (int k1 = position.func_177958_n() - j1; k1 <= position.func_177958_n() + j1; ++k1) {
                            for (int i2 = position.func_177952_p() - j1; i2 <= position.func_177952_p() + j1; ++i2) {
                                BlockPos blockpos;
                                int j2 = i2 - position.func_177952_p();
                                if (Math.abs(position.func_177958_n()) == j1 && Math.abs(j2) == j1 && (rand.nextInt(2) == 0 || i4 == 0) || !(state = world.func_180495_p(blockpos = new BlockPos(k1, genh, i2))).func_177230_c().isAir(state, (IBlockAccess)world, blockpos) && !state.func_177230_c().isLeaves(state, (IBlockAccess)world, blockpos) && state.func_177230_c() != BlockSculkBlock.block.func_176223_P().func_177230_c() && state.func_177230_c() != BlockSculkBlock.block.func_176223_P().func_177230_c()) continue;
                                this.func_175903_a(world, blockpos, BlockSculkBlock.block.func_176223_P());
                            }
                        }
                    }
                    for (genh = 0; genh < height; ++genh) {
                        BlockPos genhPos = position.func_177981_b(genh);
                        state = world.func_180495_p(genhPos);
                        if (!state.func_177230_c().isAir(state, (IBlockAccess)world, genhPos) && state.func_177230_c() != BlockSculkBlock.block.func_176223_P().func_177230_c() && state.func_177230_c() != BlockSculkBlock.block.func_176223_P().func_177230_c()) continue;
                        this.func_175903_a(world, position.func_177981_b(genh), BlockSculkInfestedSpruceWood.block.func_176223_P());
                        if (genh <= 0) continue;
                        if (rand.nextInt(3) > 0 && world.func_175623_d(position.func_177982_a(-1, genh, 0))) {
                            this.func_175903_a(world, position.func_177982_a(-1, genh, 0), BlockSculkBlock.block.func_176223_P());
                        }
                        if (rand.nextInt(3) > 0 && world.func_175623_d(position.func_177982_a(1, genh, 0))) {
                            this.func_175903_a(world, position.func_177982_a(1, genh, 0), BlockSculkBlock.block.func_176223_P());
                        }
                        if (rand.nextInt(3) > 0 && world.func_175623_d(position.func_177982_a(0, genh, -1))) {
                            this.func_175903_a(world, position.func_177982_a(0, genh, -1), BlockSculkBlock.block.func_176223_P());
                        }
                        if (rand.nextInt(3) <= 0 || !world.func_175623_d(position.func_177982_a(0, genh, 1))) continue;
                        this.func_175903_a(world, position.func_177982_a(0, genh, 1), BlockSculkBlock.block.func_176223_P());
                    }
                    for (genh = position.func_177956_o() - 3 + height; genh <= position.func_177956_o() + height; ++genh) {
                        int k4 = (int)(1.0 - (double)(genh - (position.func_177956_o() + height)) * 0.5);
                        for (int genx = position.func_177958_n() - k4; genx <= position.func_177958_n() + k4; ++genx) {
                            for (int genz = position.func_177952_p() - k4; genz <= position.func_177952_p() + k4; ++genz) {
                                BlockPos bpos = new BlockPos(genx, genh, genz);
                                state = world.func_180495_p(bpos);
                                if (!state.func_177230_c().isLeaves(state, (IBlockAccess)world, bpos) && state.func_177230_c() != BlockSculkBlock.block.func_176223_P().func_177230_c()) continue;
                                BlockPos blockpos1 = bpos.func_177968_d();
                                BlockPos blockpos2 = bpos.func_177976_e();
                                BlockPos blockpos3 = bpos.func_177974_f();
                                BlockPos blockpos4 = bpos.func_177978_c();
                                if (rand.nextInt(4) == 0 && world.func_175623_d(blockpos2)) {
                                    this.addVines(world, blockpos2);
                                }
                                if (rand.nextInt(4) == 0 && world.func_175623_d(blockpos3)) {
                                    this.addVines(world, blockpos3);
                                }
                                if (rand.nextInt(4) == 0 && world.func_175623_d(blockpos4)) {
                                    this.addVines(world, blockpos4);
                                }
                                if (rand.nextInt(4) != 0 || !world.func_175623_d(blockpos1)) continue;
                                this.addVines(world, blockpos1);
                            }
                        }
                    }
                    if (rand.nextInt(4) == 0 && height > 5) {
                        for (int hlevel = 0; hlevel < 2; ++hlevel) {
                            for (EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                                if (rand.nextInt(4 - hlevel) != 0) continue;
                                EnumFacing enumfacing1 = enumfacing.func_176734_d();
                                this.func_175903_a(world, position.func_177982_a(enumfacing1.func_82601_c(), height - 5 + hlevel, enumfacing1.func_82599_e()), BlockSculkBlock.block.func_176223_P());
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }

        private void addVines(World world, BlockPos pos) {
            this.func_175903_a(world, pos, BlockSculkBlock.block.func_176223_P());
            BlockPos blockpos = pos.func_177977_b();
            for (int i = 5; world.func_175623_d(blockpos) && i > 0; --i) {
                this.func_175903_a(world, blockpos, BlockSculkBlock.block.func_176223_P());
                blockpos = blockpos.func_177977_b();
            }
        }

        protected boolean func_150523_a(Block blockType) {
            return blockType.func_176223_P().func_185904_a() == Material.field_151579_a || blockType == BlockSculkInfestedSpruceWood.block.func_176223_P().func_177230_c() || blockType == BlockSculkBlock.block.func_176223_P().func_177230_c() || blockType == BlockSculkChute.block.func_176223_P().func_177230_c() || blockType == BlockHardstone.block.func_176223_P().func_177230_c();
        }

        protected void func_175921_a(World world, BlockPos pos) {
            if (world.func_180495_p(pos).func_177230_c() != BlockHardstone.block.func_176223_P().func_177230_c()) {
                this.func_175903_a(world, pos, BlockHardstone.block.func_176223_P());
            }
        }

        public boolean isReplaceable(World world, BlockPos pos) {
            IBlockState state = world.func_180495_p(pos);
            return state.func_177230_c().isAir(state, (IBlockAccess)world, pos) || this.func_150523_a(state.func_177230_c()) || state.func_177230_c().func_176200_f((IBlockAccess)world, pos);
        }
    }

    static class BiomeGenCustom
    extends Biome {
        public BiomeGenCustom() {
            super(new Biome.BiomeProperties("Sculk Infested Deep Dark").func_185395_b(0.5f).func_185398_c(1.6f).func_185402_a(-16776961).func_185400_d(1.5f).func_185410_a(0.5f));
            this.setRegistryName("deeper_dark");
            this.field_76752_A = BlockSculkChute.block.func_176223_P();
            this.field_76753_B = BlockHardstone.block.func_176223_P();
            this.field_76760_I.field_76832_z = 2;
            this.field_76760_I.field_76802_A = 0;
            this.field_76760_I.field_76803_B = 0;
            this.field_76760_I.field_76798_D = 0;
            this.field_76760_I.field_76807_J = 0;
            this.field_76760_I.field_76799_E = 0;
            this.field_76760_I.field_76800_F = 0;
            this.field_76760_I.field_76805_H = 0;
            this.field_76760_I.field_76801_G = 0;
            this.field_76761_J.clear();
            this.field_76762_K.clear();
            this.field_76755_L.clear();
            this.field_82914_M.clear();
        }

        @SideOnly(value=Side.CLIENT)
        public int func_76731_a(float currentTemperature) {
            return -16777216;
        }

        public WorldGenAbstractTree func_150567_a(Random rand) {
            return new CustomTree();
        }
    }
}

