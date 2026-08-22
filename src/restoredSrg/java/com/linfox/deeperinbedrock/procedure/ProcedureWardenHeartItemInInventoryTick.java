package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureWardenHeartItemInInventoryTick
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureWardenHeartItemInInventoryTick(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 103);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure WardenHeartItemInInventoryTick!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        if (entity instanceof EntityLivingBase) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76428_l, 10, 1, false, false));
        }
    }
}

