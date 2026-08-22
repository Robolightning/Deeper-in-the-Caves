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
public class ItemEchoPickaxe
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:echo_pickaxe")
    public static final Item block = null;

    public ItemEchoPickaxe(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 18);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> ((Item)new ItemPickaxe(EnumHelper.addToolMaterial((String)"ECHO_PICKAXE", (int)4, (int)1561, (float)10.0f, (float)-1.0f, (int)22)){
            {
                this.field_185065_c = -2.2f;
            }

            public Set<String> getToolClasses(ItemStack stack) {
                HashMap<String, Integer> ret = new HashMap<String, Integer>();
                ret.put("pickaxe", 4);
                return ret.keySet();
            }
        }.func_77655_b("echo_pickaxe").setRegistryName("echo_pickaxe")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:echo_pickaxe", "inventory"));
    }
}

