package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import java.util.HashMap;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemAmethystPickaxe
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethyst_pickaxe")
    public static final Item block = null;

    public ItemAmethystPickaxe(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 7);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> ((Item)new ItemPickaxe(EnumHelper.addToolMaterial((String)"AMETHYST_PICKAXE", (int)2, (int)250, (float)6.0f, (float)-2.0f, (int)14)){
            {
                this.field_185065_c = -3.0f;
            }

            public Set<String> getToolClasses(ItemStack stack) {
                HashMap<String, Integer> ret = new HashMap<String, Integer>();
                ret.put("pickaxe", 2);
                return ret.keySet();
            }
        }.func_77655_b("amethyst_pickaxe").setRegistryName("amethyst_pickaxe")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethyst_pickaxe", "inventory"));
    }
}

