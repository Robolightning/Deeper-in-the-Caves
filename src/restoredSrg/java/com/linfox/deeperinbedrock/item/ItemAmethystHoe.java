package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import java.util.HashMap;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemAmethystHoe
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethyst_hoe")
    public static final Item block = null;

    public ItemAmethystHoe(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 11);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> ((Item)new ItemHoe(EnumHelper.addToolMaterial((String)"AMETHYST_HOE", (int)2, (int)250, (float)6.0f, (float)0.0f, (int)14)){

            public Set<String> getToolClasses(ItemStack stack) {
                HashMap<String, Integer> ret = new HashMap<String, Integer>();
                ret.put("hoe", 2);
                return ret.keySet();
            }
        }.func_77655_b("amethyst_hoe").setRegistryName("amethyst_hoe")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethyst_hoe", "inventory"));
    }
}

