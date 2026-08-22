package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemPog
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:pog")
    public static final Item block = null;

    public ItemPog(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 130);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> new ItemCustom());
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:pog", "inventory"));
    }

    public static class ItemCustom
    extends Item {
        public ItemCustom() {
            this.func_77656_e(0);
            this.field_77777_bU = 64;
            this.func_77655_b("pog");
            this.setRegistryName("pog");
            this.func_77637_a(null);
        }

        public int func_77619_b() {
            return 0;
        }

        public int func_77626_a(ItemStack itemstack) {
            return 0;
        }

        public float func_150893_a(ItemStack par1ItemStack, IBlockState par2Block) {
            return 1.0f;
        }
    }
}

