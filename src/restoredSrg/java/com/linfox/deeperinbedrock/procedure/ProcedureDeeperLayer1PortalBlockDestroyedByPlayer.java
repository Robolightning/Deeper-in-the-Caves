package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.world.WorldDeeperLayer1;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureDeeperLayer1PortalBlockDestroyedByPlayer
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureDeeperLayer1PortalBlockDestroyedByPlayer(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 79);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure DeeperLayer1PortalBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure DeeperLayer1PortalBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure DeeperLayer1PortalBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure DeeperLayer1PortalBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure DeeperLayer1PortalBlockDestroyedByPlayer!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        Entity _ent = entity;
        if (!_ent.field_70170_p.field_72995_K && !_ent.func_184218_aH() && !_ent.func_184207_aI() && _ent instanceof EntityPlayerMP) {
            int dimensionID = WorldDeeperLayer1.DIMID;
            EntityPlayerMP _player = (EntityPlayerMP)_ent;
            class TeleporterDirect
            extends Teleporter {
                public TeleporterDirect(WorldServer worldserver) {
                    super(worldserver);
                }

                public void func_180266_a(Entity entity, float yawrotation) {
                }

                public boolean func_180620_b(Entity entity, float yawrotation) {
                    return true;
                }

                public boolean func_85188_a(Entity entity) {
                    return true;
                }
            }
            WorldServer targetWorld = DimensionManager.getWorld((int)dimensionID);
            if (targetWorld == null) {
                DimensionManager.initDimension((int)dimensionID);
                targetWorld = DimensionManager.getWorld((int)dimensionID);
            }
            if (targetWorld != null) {
                _player.field_71133_b.func_184103_al().transferPlayerToDimension(_player, dimensionID, (Teleporter)new TeleporterDirect(targetWorld));
                BlockPos spawn = targetWorld.func_175694_M();
                _player.field_71135_a.func_147364_a((double)spawn.func_177958_n(), (double)(spawn.func_177956_o() + 1), (double)spawn.func_177952_p(), _player.field_70177_z, _player.field_70125_A);
            } else {
                System.err.println("Failed to load target dimension " + dimensionID + " for portal transfer");
            }
        }
        BlockPos _bp = new BlockPos(x, y, z);
        IBlockState _bs = Blocks.field_150357_h.func_176223_P();
        IBlockState _bso = world.func_180495_p(_bp);
        for (Map.Entry entry : _bso.func_177228_b().entrySet()) {
            IProperty _property = (IProperty)entry.getKey();
            if (!_bs.func_177227_a().contains(_property)) continue;
            _bs = _bs.func_177226_a(_property, (Comparable)entry.getValue());
        }
        world.func_180501_a(_bp, _bs, 3);
    }
}

