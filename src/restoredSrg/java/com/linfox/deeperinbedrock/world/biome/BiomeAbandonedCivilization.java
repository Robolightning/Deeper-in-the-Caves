package com.linfox.deeperinbedrock.world.biome;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockCobbledDeepslate;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import java.util.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class BiomeAbandonedCivilization
extends ElementsStackedDimensionsWardenMod.ModElement {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:abandoned_civilization")
    public static final BiomeGenCustom biome = null;

    public BiomeAbandonedCivilization(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 135);
    }

    @Override
    public void initElements() {
        this.elements.biomes.add(() -> new BiomeGenCustom());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        BiomeDictionary.addTypes((Biome)biome, (BiomeDictionary.Type[])new BiomeDictionary.Type[]{BiomeDictionary.Type.MAGICAL});
    }

    static class BiomeGenCustom
    extends Biome {
        public BiomeGenCustom() {
            super(new Biome.BiomeProperties("Abandoned Civilization").func_185395_b(0.5f).func_185398_c(1.6f).func_185402_a(-16776961).func_185400_d(1.5f).func_185410_a(0.5f));
            this.setRegistryName("abandoned_civilization");
            this.field_76752_A = BlockCobbledDeepslate.block.func_176223_P();
            this.field_76753_B = BlockHardstone.block.func_176223_P();
            this.field_76760_I.field_76832_z = 0;
            this.field_76760_I.field_76802_A = 0;
            this.field_76760_I.field_76803_B = 0;
            this.field_76760_I.field_76798_D = 0;
            this.field_76760_I.field_76807_J = 0;
            this.field_76760_I.field_76799_E = 0;
            this.field_76760_I.field_76800_F = 0;
            this.field_76760_I.field_76805_H = 0;
            this.field_76760_I.field_76801_G = 0;
            this.field_76761_J.clear();
            this.field_76762_K.clear();
            this.field_76755_L.clear();
            this.field_82914_M.clear();
        }

        @SideOnly(value=Side.CLIENT)
        public int func_76731_a(float currentTemperature) {
            return -16777216;
        }

        public WorldGenAbstractTree func_150567_a(Random rand) {
            return super.func_150567_a(rand);
        }
    }
}

