package com.linfox.deeperinbedrock.block;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import com.linfox.deeperinbedrock.procedure.ProcedureDeeperLayer1PortalBlockDestroyedByPlayer;
import java.util.HashMap;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BlockDeeperLayer2Portal
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:deeper_layer_2_portal")
    public static final Block block = null;

    public BlockDeeperLayer2Portal(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 83);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> (Block)new BlockCustom().setRegistryName("deeper_layer_2_portal"));
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:deeper_layer_2_portal", "inventory"));
    }

    public static class BlockCustom
    extends Block {
        public BlockCustom() {
            super(Material.field_151576_e);
            this.func_149663_c("deeper_layer_2_portal");
            this.func_149672_a(SoundType.field_185851_d);
            this.setHarvestLevel("pickaxe", 1);
            this.func_149711_c(1.0f);
            this.func_149752_b(1000.0f);
            this.func_149715_a(0.0f);
            this.func_149713_g(15);
            this.func_149647_a(null);
        }

        public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
            drops.add((Object)new ItemStack(BlockHardstone.block, 1));
        }

        public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer entity, boolean willHarvest) {
            boolean retval = super.removedByPlayer(state, world, pos, entity, willHarvest);
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("entity", entity);
            $_dependencies.put("x", x);
            $_dependencies.put("y", y);
            $_dependencies.put("z", z);
            $_dependencies.put("world", world);
            ProcedureDeeperLayer1PortalBlockDestroyedByPlayer.executeProcedure($_dependencies);
            return retval;
        }
    }
}

