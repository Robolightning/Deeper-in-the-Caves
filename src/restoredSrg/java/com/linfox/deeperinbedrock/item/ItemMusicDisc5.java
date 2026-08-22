package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemRecord;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ItemMusicDisc5
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:music_disc_5")
    public static final Item block = null;

    public ItemMusicDisc5(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 70);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> new MusicDiscItemCustom());
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:music_disc_5", "inventory"));
    }

    public static class MusicDiscItemCustom
    extends ItemRecord {
        public MusicDiscItemCustom() {
            super("music_disc_5", ElementsStackedDimensionsWardenMod.sounds.get(new ResourceLocation("stacked_dimensions_warden:disc5.yeahhhhhhh")));
            this.func_77655_b("music_disc_5");
            this.setRegistryName("music_disc_5");
            this.func_77637_a(TabDeeperInBedrockCreativeTab.tab);
        }
    }
}

