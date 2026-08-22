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
public class BlockBuddingAmethyst
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:budding_amethyst")
    public static final Block block = null;

    public BlockBuddingAmethyst(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 4);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> (Block)new BlockCustom().setRegistryName("budding_amethyst"));
        this.elements.items.add(() -> (Item)new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)Item.func_150898_a((Block)block), (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:budding_amethyst", "inventory"));
    }

    public static class BlockCustom
    extends Block {
        public BlockCustom() {
            super(Material.field_151573_f);
            this.func_149663_c("budding_amethyst");
            this.func_149672_a(SoundType.field_185852_e);
            this.setHarvestLevel("pickaxe", 1);
            this.func_149711_c(2.0f);
            this.func_149752_b(6.0f);
            this.func_149715_a(0.0f);
            this.func_149713_g(255);
            this.func_149647_a(TabDeeperInBedrockCreativeTab.tab);
        }
    }
}

