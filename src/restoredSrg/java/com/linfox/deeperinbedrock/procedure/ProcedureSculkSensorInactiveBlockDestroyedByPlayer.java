package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSculkSensorInactiveBlockDestroyedByPlayer
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSculkSensorInactiveBlockDestroyedByPlayer(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 97);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure SculkSensorInactiveBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure SculkSensorInactiveBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure SculkSensorInactiveBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure SculkSensorInactiveBlockDestroyedByPlayer!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        world.func_184148_a((EntityPlayer)null, (double)x, (double)y, (double)z, (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:block.sculk_sensor.stop")), SoundCategory.NEUTRAL, 1.0f, 1.0f);
    }
}

