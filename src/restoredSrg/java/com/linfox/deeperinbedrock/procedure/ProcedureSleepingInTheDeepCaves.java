package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.entity.EntitySculkZombie;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSleepingInTheDeepCaves
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSleepingInTheDeepCaves(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 106);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure SleepingInTheDeepCaves!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure SleepingInTheDeepCaves!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure SleepingInTheDeepCaves!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure SleepingInTheDeepCaves!");
            return;
        }
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)world.func_180494_b(new BlockPos(x, y, z)))).equals((Object)new ResourceLocation("stacked_dimensions_warden:deeper_dark"))) {
            EntitySculkZombie.EntityCustom entityToSpawn;
            if (Math.random() < 0.8 && !world.field_72995_K && (entityToSpawn = new EntitySculkZombie.EntityCustom(world)) != null) {
                entityToSpawn.func_70012_b(x, y, z, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.5 && !world.field_72995_K && (entityToSpawn = new EntitySculkZombie.EntityCustom(world)) != null) {
                entityToSpawn.func_70012_b(x, y, z, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                world.func_72838_d((Entity)entityToSpawn);
            }
            if (Math.random() < 0.2 && !world.field_72995_K && (entityToSpawn = new EntitySculkZombie.EntityCustom(world)) != null) {
                entityToSpawn.func_70012_b(x, y, z, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                world.func_72838_d((Entity)entityToSpawn);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerInBed(PlayerSleepInBedEvent event) {
        EntityPlayer entity = event.getEntityPlayer();
        int i = event.getPos().func_177958_n();
        int j = event.getPos().func_177956_o();
        int k = event.getPos().func_177952_p();
        World world = entity.field_70170_p;
        HashMap<String, Object> dependencies = new HashMap<String, Object>();
        dependencies.put("x", i);
        dependencies.put("y", j);
        dependencies.put("z", k);
        dependencies.put("world", world);
        dependencies.put("entity", entity);
        dependencies.put("event", event);
        ProcedureSleepingInTheDeepCaves.executeProcedure(dependencies);
    }

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
}

