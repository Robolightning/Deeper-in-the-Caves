package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemAmethyst
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethysthelmet")
    public static final Item helmet = null;
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethystbody")
    public static final Item body = null;
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethystlegs")
    public static final Item legs = null;
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:amethystboots")
    public static final Item boots = null;

    public ItemAmethyst(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 12);
    }

    @Override
    public void initElements() {
        ItemArmor.ArmorMaterial enuma = EnumHelper.addArmorMaterial((String)"AMETHYST", (String)"stacked_dimensions_warden:amethyst", (int)25, (int[])new int[]{2, 6, 8, 3}, (int)20, (SoundEvent)((SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("item.armor.equip_iron"))), (float)0.0f);
        this.elements.items.add(() -> ((Item)new ItemArmor(enuma, 0, EntityEquipmentSlot.HEAD).func_77655_b("amethysthelmet").setRegistryName("amethysthelmet")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
        this.elements.items.add(() -> ((Item)new ItemArmor(enuma, 0, EntityEquipmentSlot.CHEST).func_77655_b("amethystbody").setRegistryName("amethystbody")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
        this.elements.items.add(() -> ((Item)new ItemArmor(enuma, 0, EntityEquipmentSlot.LEGS).func_77655_b("amethystlegs").setRegistryName("amethystlegs")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
        this.elements.items.add(() -> ((Item)new ItemArmor(enuma, 0, EntityEquipmentSlot.FEET).func_77655_b("amethystboots").setRegistryName("amethystboots")).func_77637_a(TabDeeperInBedrockCreativeTab.tab));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)helmet, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethysthelmet", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)body, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethystbody", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)legs, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethystlegs", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)boots, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:amethystboots", "inventory"));
    }
}

