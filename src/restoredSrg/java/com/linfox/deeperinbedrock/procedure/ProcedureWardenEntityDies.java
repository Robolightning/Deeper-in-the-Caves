package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockSculkBlock;
import com.linfox.deeperinbedrock.block.BlockSculkChute;
import com.linfox.deeperinbedrock.block.BlockSculkGrowth;
import com.linfox.deeperinbedrock.item.ItemEchoShard;
import com.linfox.deeperinbedrock.item.ItemMusicDiscWardenApparition;
import com.linfox.deeperinbedrock.item.ItemWardenHeart;
import com.linfox.deeperinbedrock.item.ItemWardenHorn;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureWardenEntityDies
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureWardenEntityDies(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 85);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        EntityItem entityToSpawn;
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure WardenEntityDies!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure WardenEntityDies!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure WardenEntityDies!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure WardenEntityDies!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        if (!world.field_72995_K) {
            entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemMusicDiscWardenApparition.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
        if (Math.random() < 0.9) {
            if (!world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemEchoShard.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (!world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemEchoShard.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
        if (Math.random() < 0.7) {
            if (!world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkBlock.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.8 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkBlock.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.6 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkBlock.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.4 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkBlock.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
        if (Math.random() < 0.7) {
            if (!world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkChute.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.7 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkChute.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkChute.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
        if (Math.random() < 0.8) {
            if (Math.random() < 0.9 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkGrowth.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.7 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkGrowth.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkGrowth.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.3 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(BlockSculkGrowth.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
        if (Math.random() < 0.1 && !world.field_72995_K) {
            entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemWardenHeart.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
        if (Math.random() < 0.8) {
            if (!world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemWardenHorn.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.8 && !world.field_72995_K) {
                entityToSpawn = new EntityItem(world, (double)x, (double)y, (double)z, new ItemStack(ItemWardenHorn.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
    }
}

