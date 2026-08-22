package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSculkZombieEntityIsHurt
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSculkZombieEntityIsHurt(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 90);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure SculkZombieEntityIsHurt!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        if (Math.random() < 0.2) {
            if (entity instanceof EntityLivingBase) {
                ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76421_d, 30, 100, false, false));
            }
            if (entity instanceof EntityLivingBase) {
                ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76430_j, 80, 6, false, false));
            }
        }
    }
}

