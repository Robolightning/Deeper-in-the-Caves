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
public class ItemMusicDiscWardenApparition
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:music_disc_warden_apparition")
    public static final Item block = null;

    public ItemMusicDiscWardenApparition(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 69);
    }

    @Override
    public void initElements() {
        this.elements.items.add(() -> new MusicDiscItemCustom());
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:music_disc_warden_apparition", "inventory"));
    }

    public static class MusicDiscItemCustom
    extends ItemRecord {
        public MusicDiscItemCustom() {
            super("music_disc_warden_apparition", ElementsStackedDimensionsWardenMod.sounds.get(new ResourceLocation("stacked_dimensions_warden:music_disc.warden_apparition")));
            this.func_77655_b("music_disc_warden_apparition");
            this.setRegistryName("music_disc_warden_apparition");
            this.func_77637_a(TabDeeperInBedrockCreativeTab.tab);
        }
    }
}

