package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureNetherDimensionStackBlockDestroyedByPlayer
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureNetherDimensionStackBlockDestroyedByPlayer(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 82);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure NetherDimensionStackBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("x") == null) {
            System.err.println("Failed to load dependency x for procedure NetherDimensionStackBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("y") == null) {
            System.err.println("Failed to load dependency y for procedure NetherDimensionStackBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("z") == null) {
            System.err.println("Failed to load dependency z for procedure NetherDimensionStackBlockDestroyedByPlayer!");
            return;
        }
        if (dependencies.get("world") == null) {
            System.err.println("Failed to load dependency world for procedure NetherDimensionStackBlockDestroyedByPlayer!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        int x = (Integer)dependencies.get("x");
        int y = (Integer)dependencies.get("y");
        int z = (Integer)dependencies.get("z");
        World world = (World)dependencies.get("world");
        final Entity _ent = entity;
        if (!_ent.field_70170_p.field_72995_K && _ent.field_70170_p.func_73046_m() != null) {
            _ent.field_70170_p.func_73046_m().func_71187_D().func_71556_a(new ICommandSender(){

                public String func_70005_c_() {
                    return "";
                }

                public boolean func_70003_b(int permission, String command) {
                    return true;
                }

                public World func_130014_f_() {
                    return _ent.field_70170_p;
                }

                public MinecraftServer func_184102_h() {
                    return _ent.field_70170_p.func_73046_m();
                }

                public boolean func_174792_t_() {
                    return false;
                }

                public BlockPos func_180425_c() {
                    return _ent.func_180425_c();
                }

                public Vec3d func_174791_d() {
                    return new Vec3d(_ent.field_70165_t, _ent.field_70163_u, _ent.field_70161_v);
                }

                public Entity func_174793_f() {
                    return _ent;
                }
            }, "/execute in minecraft:the_nether run tp ~ 121 ~");
        }
        _ent = entity;
        if (!_ent.field_70170_p.field_72995_K && _ent.field_70170_p.func_73046_m() != null) {
            _ent.field_70170_p.func_73046_m().func_71187_D().func_71556_a(new ICommandSender(){

                public String func_70005_c_() {
                    return "";
                }

                public boolean func_70003_b(int permission, String command) {
                    return true;
                }

                public World func_130014_f_() {
                    return _ent.field_70170_p;
                }

                public MinecraftServer func_184102_h() {
                    return _ent.field_70170_p.func_73046_m();
                }

                public boolean func_174792_t_() {
                    return false;
                }

                public BlockPos func_180425_c() {
                    return _ent.func_180425_c();
                }

                public Vec3d func_174791_d() {
                    return new Vec3d(_ent.field_70165_t, _ent.field_70163_u, _ent.field_70161_v);
                }

                public Entity func_174793_f() {
                    return _ent;
                }
            }, "fill ~ 121 ~ ~ 127 ~ stacked_dimensions_warden:deeper_layer_1_portal replace bedrock");
        }
        _ent = entity;
        if (!_ent.field_70170_p.field_72995_K && _ent.field_70170_p.func_73046_m() != null) {
            _ent.field_70170_p.func_73046_m().func_71187_D().func_71556_a(new ICommandSender(){

                public String func_70005_c_() {
                    return "";
                }

                public boolean func_70003_b(int permission, String command) {
                    return true;
                }

                public World func_130014_f_() {
                    return _ent.field_70170_p;
                }

                public MinecraftServer func_184102_h() {
                    return _ent.field_70170_p.func_73046_m();
                }

                public boolean func_174792_t_() {
                    return false;
                }

                public BlockPos func_180425_c() {
                    return _ent.func_180425_c();
                }

                public Vec3d func_174791_d() {
                    return new Vec3d(_ent.field_70165_t, _ent.field_70163_u, _ent.field_70161_v);
                }

                public Entity func_174793_f() {
                    return _ent;
                }
            }, "fill ~1 119 ~1 ~-1 124 ~-1 air replace netherrack");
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

