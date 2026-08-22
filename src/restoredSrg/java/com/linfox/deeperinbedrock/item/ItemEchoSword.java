package com.linfox.deeperinbedrock.item;

import com.google.common.collect.Multimap;
import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import java.util.HashMap;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemEchoSword
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:echo_sword")
    public static final Item block = null;

    public ItemEchoSword(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 15);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> ((Item)new ItemSword(EnumHelper.addToolMaterial((String)"ECHO_SWORD", (int)1, (int)1561, (float)4.0f, (float)5.0f, (int)22)){

            public Multimap<String, AttributeModifier> func_111205_h(EntityEquipmentSlot slot) {
                Multimap multimap = super.func_111205_h(slot);
                if (slot == EntityEquipmentSlot.MAINHAND) {
                    multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(field_111210_e, "Weapon modifier", (double)this.func_150931_i(), 0));
                    multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(field_185050_h, "Weapon modifier", -2.2, 0));
                }
                return multimap;
            }

            public Set<String> getToolClasses(ItemStack stack) {
                HashMap<String, Integer> ret = new HashMap<String, Integer>();
                ret.put("sword", 1);
                return ret.keySet();
            }
        }.func_77655_b("echo_sword").setRegistryName("echo_sword")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:echo_sword", "inventory"));
    }
}

