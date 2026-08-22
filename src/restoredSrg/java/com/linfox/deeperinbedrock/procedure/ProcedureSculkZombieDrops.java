package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.item.ItemDiscFragment5;
import com.linfox.deeperinbedrock.item.ItemSculkInfestedFlesh;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSculkZombieDrops
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSculkZombieDrops(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 115);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        EntityItem entityToSpawn;
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure SculkZombieDrops!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure SculkZombieDrops!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure SculkZombieDrops!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure SculkZombieDrops!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        if (Math.random() < 0.8 && !world.field_72995_K) {
            entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemSculkInfestedFlesh.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
        if (Math.random() < 0.5 && !world.field_72995_K) {
            entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemSculkInfestedFlesh.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
        if (Math.random() < 0.05 && !world.field_72995_K) {
            entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemDiscFragment5.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
    }
}

