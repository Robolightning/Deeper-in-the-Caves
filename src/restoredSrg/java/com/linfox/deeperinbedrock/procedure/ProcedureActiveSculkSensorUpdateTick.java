package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockSculkSensorInactive;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureActiveSculkSensorUpdateTick
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureActiveSculkSensorUpdateTick(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 96);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure ActiveSculkSensorUpdateTick!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure ActiveSculkSensorUpdateTick!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure ActiveSculkSensorUpdateTick!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure ActiveSculkSensorUpdateTick!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        if (Math.random() < 0.1) {
            BlockPos _bp = new BlockPos(x, y, z);
            IBlockState _bs = BlockSculkSensorInactive.block.func_176223_P();
            IBlockState _bso = world.func_180495_p(_bp);
            for (Map.Entry entry : _bso.func_177228_b().entrySet()) {
                IProperty _property = (IProperty)entry.getKey();
                if (!_bs.func_177227_a().contains(_property)) continue;
                _bs = _bs.func_177226_a(_property, (Comparable)entry.getValue());
            }
            world.func_180501_a(_bp, _bs, 3);
            world.func_184148_a((EntityPlayer)null, (double)x, (double)y, (double)z, (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:block.sculk_sensor")), SoundCategory.NEUTRAL, 1.0f, 1.0f);
        }
    }
}

