package com.linfox.deeperinbedrock.block;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import com.linfox.deeperinbedrock.procedure.ProcedureSculkTrapBlockIsPlacedBy;
import com.linfox.deeperinbedrock.procedure.ProcedureSculkTrapUpdateTick;
import java.util.HashMap;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BlockSculkTrap
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:sculk_trap")
    public static final Block block = null;

    public BlockSculkTrap(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 50);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> (Block)new BlockCustom().setRegistryName("sculk_trap"));
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:sculk_trap", "inventory"));
    }

    public static class BlockCustom
    extends Block {
        public BlockCustom() {
            super(Material.field_151576_e);
            this.func_149663_c("sculk_trap");
            this.func_149672_a(SoundType.field_185851_d);
            this.setHarvestLevel("pickaxe", 1);
            this.func_149711_c(1.0f);
            this.func_149752_b(10.0f);
            this.func_149715_a(0.46666667f);
            this.func_149713_g(15);
            this.func_149647_a(TabDeeperInBedrockCreativeTab.tab);
        }

        public void func_176213_c(World world, BlockPos pos, IBlockState state) {
            super.func_176213_c(world, pos, state);
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            world.func_175684_a(new BlockPos(x, y, z), (Block)this, this.func_149738_a(world));
        }

        public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
            super.func_180650_b(world, pos, state, random);
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("x", x);
            $_dependencies.put("y", y);
            $_dependencies.put("z", z);
            $_dependencies.put("world", world);
            ProcedureSculkTrapUpdateTick.executeProcedure($_dependencies);
            world.func_175684_a(new BlockPos(x, y, z), (Block)this, this.func_149738_a(world));
        }

        public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase entity, ItemStack itemstack) {
            super.func_180633_a(world, pos, state, entity, itemstack);
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("x", x);
            $_dependencies.put("y", y);
            $_dependencies.put("z", z);
            $_dependencies.put("world", world);
            ProcedureSculkTrapBlockIsPlacedBy.executeProcedure($_dependencies);
        }
    }
}

