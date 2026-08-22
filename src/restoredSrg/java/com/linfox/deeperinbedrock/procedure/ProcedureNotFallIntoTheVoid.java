package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureNotFallIntoTheVoid
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureNotFallIntoTheVoid(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 121);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure NotFallIntoTheVoid!");
            return;
        }
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure NotFallIntoTheVoid!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure NotFallIntoTheVoid!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure NotFallIntoTheVoid!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure NotFallIntoTheVoid!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        if (world.func_180495_p(new BlockPos(x, y - 1, z)).func_177230_c() == Blocks.field_150350_a.func_176223_P().func_177230_c() && world.func_180495_p(new BlockPos(x, y - 2, z)).func_177230_c() == Blocks.field_150350_a.func_176223_P().func_177230_c()) {
            entity.func_70634_a((double)x, (double)(y + 10), (double)z);
        }
    }
}

