package com.linfox.deeperinbedrock.item;

import com.google.common.collect.Sets;
import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemAmethystAxe
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethyst_axe")
    public static final Item block = null;

    public ItemAmethystAxe(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 8);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> ((Item)new ItemToolCustom(){}.func_77655_b("amethyst_axe").setRegistryName("amethyst_axe")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethyst_axe", "inventory"));
    }

    private static class ItemToolCustom
    extends ItemTool {
        private static final Set<Block> effective_items_set = Sets.newHashSet((Object[])new Block[]{Blocks.field_150344_f, Blocks.field_150342_X, Blocks.field_150364_r, Blocks.field_150363_s, Blocks.field_150486_ae, Blocks.field_150423_aK, Blocks.field_150428_aP, Blocks.field_150440_ba, Blocks.field_150468_ap, Blocks.field_150471_bO, Blocks.field_150452_aw});

        protected ItemToolCustom() {
            super(EnumHelper.addToolMaterial((String)"AMETHYST_AXE", (int)2, (int)250, (float)6.0f, (float)5.0f, (int)14), effective_items_set);
            this.field_77865_bY = 5.0f;
            this.field_185065_c = -3.0f;
        }

        public float func_150893_a(ItemStack stack, IBlockState state) {
            Material material = state.func_185904_a();
            return material != Material.field_151575_d && material != Material.field_151585_k && material != Material.field_151582_l ? super.func_150893_a(stack, state) : this.field_77864_a;
        }
    }
}

