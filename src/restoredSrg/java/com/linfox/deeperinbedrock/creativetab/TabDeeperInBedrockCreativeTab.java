package com.linfox.deeperinbedrock.creativetab;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.item.ItemPog;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class TabDeeperInBedrockCreativeTab
extends ElementsStackedDimensionsWardenMod.ModElement {
    public static CreativeTabs tab;

    public TabDeeperInBedrockCreativeTab(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 78);
    }

    @Override
    public void initElements() {
        tab = new CreativeTabs("tabvanilla_stacked_dimensions_warden_creative_tab"){

            @SideOnly(value=Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack(ItemPog.block, 1);
            }

            @SideOnly(value=Side.CLIENT)
            public boolean hasSearchBar() {
                return false;
            }
        };
    }
}

