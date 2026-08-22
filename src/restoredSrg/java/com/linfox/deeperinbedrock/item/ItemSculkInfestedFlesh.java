package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import com.linfox.deeperinbedrock.procedure.ProcedureSculkInfestedFleshPoison;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemSculkInfestedFlesh
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:sculk_infested_flesh")
    public static final Item block = null;

    public ItemSculkInfestedFlesh(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 67);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> new ItemFoodCustom());
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:sculk_infested_flesh", "inventory"));
    }

    public static class ItemFoodCustom
    extends ItemFood {
        public ItemFoodCustom() {
            super(3, 1.0f, false);
            this.func_77655_b("sculk_infested_flesh");
            this.setRegistryName("sculk_infested_flesh");
            this.func_77637_a(TabDeeperInBedrockCreativeTab.tab);
            this.func_77625_d(64);
        }

        public EnumAction func_77661_b(ItemStack par1ItemStack) {
            return EnumAction.EAT;
        }

        protected void func_77849_c(ItemStack itemStack, World world, EntityPlayer entity) {
            super.func_77849_c(itemStack, world, entity);
            int x = (int)entity.field_70165_t;
            int y = (int)entity.field_70163_u;
            int z = (int)entity.field_70161_v;
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("entity", entity);
            ProcedureSculkInfestedFleshPoison.executeProcedure($_dependencies);
        }
    }
}

