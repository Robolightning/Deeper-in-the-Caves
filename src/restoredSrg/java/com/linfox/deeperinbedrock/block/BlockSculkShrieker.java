package com.linfox.deeperinbedrock.block;

import com.google.common.base.Predicate;
import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockSculkBush;
import com.linfox.deeperinbedrock.block.BlockSculkFlower;
import com.linfox.deeperinbedrock.block.BlockSculkMossGrowths;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import com.linfox.deeperinbedrock.world.WorldDeeperLayer1;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BlockSculkShrieker
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:sculk_shrieker")
    public static final Block block = null;

    public BlockSculkShrieker(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 49);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> (Block)new BlockCustom().setRegistryName("sculk_shrieker"));
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:sculk_shrieker", "inventory"));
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
        if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome)).equals((Object)new ResourceLocation("stacked_dimensions_warden:deeper_dark"))) {
            biomeCriteria = true;
        }
        if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome)).equals((Object)new ResourceLocation("stacked_dimensions_warden:sculk_crystal_cave"))) {
            biomeCriteria = true;
        }
        if (!biomeCriteria) {
            return;
        }
        for (int i = 0; i < 15; ++i) {
            int x = chunkX + random.nextInt(16);
            int y = random.nextInt(125) + 0;
            int z = chunkZ + random.nextInt(16);
            new WorldGenMinable(block.func_176223_P(), 1, (Predicate)new Predicate<IBlockState>(){

                public boolean apply(IBlockState blockAt) {
                    boolean blockCriteria = false;
                    if (blockAt.func_177230_c() == BlockSculkBush.block.func_176223_P().func_177230_c()) {
                        blockCriteria = true;
                    }
                    if (blockAt.func_177230_c() == BlockSculkMossGrowths.block.func_176223_P().func_177230_c()) {
                        blockCriteria = true;
                    }
                    if (blockAt.func_177230_c() == BlockSculkFlower.block.func_176223_P().func_177230_c()) {
                        blockCriteria = true;
                    }
                    return blockCriteria;
                }
            }).func_180709_b(world, random, new BlockPos(x, y, z));
        }
    }

    public static class BlockCustom
    extends Block {
        public BlockCustom() {
            super(Material.field_151576_e);
            this.func_149663_c("sculk_shrieker");
            this.func_149672_a(SoundType.field_185851_d);
            this.setHarvestLevel("pickaxe", 1);
            this.func_149711_c(2.0f);
            this.func_149752_b(6.0f);
            this.func_149715_a(0.0f);
            this.func_149713_g(15);
            this.func_149647_a(TabDeeperInBedrockCreativeTab.tab);
        }
    }
}

