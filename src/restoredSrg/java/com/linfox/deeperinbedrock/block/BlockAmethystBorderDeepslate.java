package com.linfox.deeperinbedrock.block;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BlockAmethystBorderDeepslate
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethyst_border_deepslate")
    public static final Block block = null;

    public BlockAmethystBorderDeepslate(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 2);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> (Block)new BlockCustom().setRegistryName("amethyst_border_deepslate"));
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethyst_border_deepslate", "inventory"));
    }

    public static class BlockCustom
    extends Block {
        public BlockCustom() {
            super(Material.field_151573_f);
            this.func_149663_c("amethyst_border_deepslate");
            this.func_149672_a(SoundType.field_185852_e);
            this.setHarvestLevel("pickaxe", 1);
            this.func_149711_c(2.0f);
            this.func_149752_b(12.0f);
            this.func_149715_a(0.0f);
            this.func_149713_g(255);
            this.func_149647_a(TabDeeperInBedrockCreativeTab.tab);
        }
    }
}

