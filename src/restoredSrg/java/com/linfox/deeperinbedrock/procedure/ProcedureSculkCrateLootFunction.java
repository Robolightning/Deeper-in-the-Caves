package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockChiseledWardenDeepslate;
import com.linfox.deeperinbedrock.block.BlockSculkCrystal;
import com.linfox.deeperinbedrock.item.ItemAmethystShard;
import com.linfox.deeperinbedrock.item.ItemDeeperLayer1;
import com.linfox.deeperinbedrock.item.ItemDiscFragment5;
import com.linfox.deeperinbedrock.item.ItemEchoIngot;
import com.linfox.deeperinbedrock.item.ItemEggvicule;
import com.linfox.deeperinbedrock.item.ItemMusicDiscDeepDarkAmbient;
import com.linfox.deeperinbedrock.item.ItemSculkInfestedFlesh;
import com.linfox.deeperinbedrock.item.ItemSculkTendril;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSculkCrateLootFunction
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSculkCrateLootFunction(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 137);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure SculkCrateLootFunction!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure SculkCrateLootFunction!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure SculkCrateLootFunction!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure SculkCrateLootFunction!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        world.func_184148_a((EntityPlayer)null, (double)x, (double)y, (double)z, (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("block.chest.open")), SoundCategory.NEUTRAL, 1.0f, 1.0f);
        world.func_175655_b(new BlockPos(x, y, z), false);
        if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemSculkTendril.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(BlockChiseledWardenDeepslate.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemDeeperLayer1.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemEchoIngot.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemSculkInfestedFlesh.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemAmethystShard.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemMusicDiscDeepDarkAmbient.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemDiscFragment5.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (Math.random() < 0.1) {
            if (!world.field_72995_K) {
                EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(ItemEggvicule.block, 1));
                entityToSpawn.func_174867_a(10);
                world.func_72838_d((Entity)entityToSpawn);
            }
        } else if (!world.field_72995_K) {
            EntityItem entityToSpawn = new EntityItem(world, (double)x, (double)(y + 1), (double)z, new ItemStack(BlockSculkCrystal.block, 1));
            entityToSpawn.func_174867_a(10);
            world.func_72838_d((Entity)entityToSpawn);
        }
    }
}

