package com.linfox.deeperinbedrock.item.crafting;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockCobbledDeepslate;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class RecipeDeepslate
extends ElementsStackedDimensionsWardenMod.ModElement {
    public RecipeDeepslate(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 132);
    }

    @Override
    public void init(FMLInitializationEvent event) {
        GameRegistry.addSmelting((ItemStack)new ItemStack(BlockHardstone.block, 1), (ItemStack)new ItemStack(BlockCobbledDeepslate.block, 1), (float)1.0f);
    }
}

