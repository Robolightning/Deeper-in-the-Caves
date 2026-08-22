package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureWardenThisEntityKillsAnotherOne
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureWardenThisEntityKillsAnotherOne(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 101);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure WardenThisEntityKillsAnotherOne!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure WardenThisEntityKillsAnotherOne!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure WardenThisEntityKillsAnotherOne!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure WardenThisEntityKillsAnotherOne!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        world.func_184148_a((EntityPlayer)null, (double)x, (double)y, (double)z, (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:entity.warden.breath")), SoundCategory.NEUTRAL, 1.0f, 1.0f);
    }
}

