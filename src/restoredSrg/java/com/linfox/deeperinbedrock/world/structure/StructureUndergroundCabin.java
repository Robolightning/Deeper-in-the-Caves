package com.linfox.deeperinbedrock.world.structure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import com.linfox.deeperinbedrock.world.WorldDeeperLayer1;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class StructureUndergroundCabin
extends ElementsStackedDimensionsWardenMod.ModElement {
    public StructureUndergroundCabin(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 87);
    }

    @Override
    public void generateWorld(Random random, int i2, int k2, World world, int dimID, IChunkGenerator cg, IChunkProvider cp) {
        boolean dimensionCriteria = false;
        boolean isNetherType = false;
        if (dimID == WorldDeeperLayer1.DIMID) {
            dimensionCriteria = true;
            isNetherType = true;
        }
        if (!dimensionCriteria) {
            return;
        }
        if (random.nextInt(1000000) + 1 <= 10000) {
            int count = random.nextInt(2) + 1;
            for (int a = 0; a < count; ++a) {
                int height;
                int i = i2 + random.nextInt(16) + 8;
                int k = k2 + random.nextInt(16) + 8;
                if (isNetherType) {
                    boolean notpassed = true;
                    for (height = 255; height > 0; --height) {
                        if (notpassed && (world.func_175623_d(new BlockPos(i, height, k)) || !world.func_180495_p(new BlockPos(i, height, k)).func_177230_c().func_149688_o(world.func_180495_p(new BlockPos(i, height, k))).func_76230_c())) {
                            notpassed = false;
                            continue;
                        }
                        if (notpassed || world.func_175623_d(new BlockPos(i, height, k)) || !world.func_180495_p(new BlockPos(i, height, k)).func_177230_c().func_149688_o(world.func_180495_p(new BlockPos(i, height, k))).func_76230_c()) {
                            continue;
                        }
                        break;
                    }
                } else {
                    while (height > 0 && (world.func_175623_d(new BlockPos(i, height, k)) || !world.func_180495_p(new BlockPos(i, height, k)).func_177230_c().func_149688_o(world.func_180495_p(new BlockPos(i, height, k))).func_76230_c())) {
                        --height;
                    }
                }
                int j = Math.abs(random.nextInt(Math.max(1, height)) - 24);
                IBlockState blockAt = world.func_180495_p(new BlockPos(i, j + 1, k));
                boolean blockCriteria = false;
                IBlockState require = BlockHardstone.block.func_176223_P();
                if (blockAt.func_177230_c() == require.func_177230_c()) {
                    blockCriteria = true;
                }
                if (!blockCriteria) continue;
                boolean biomeCriteria = false;
                Biome biome = world.func_180494_b(new BlockPos(i, j, k));
                if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome)).equals((Object)new ResourceLocation("stacked_dimensions_warden:deeper_dark"))) {
                    biomeCriteria = true;
                }
                if (((ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome)).equals((Object)new ResourceLocation("stacked_dimensions_warden:abandoned_civilization"))) {
                    biomeCriteria = true;
                }
                if (!biomeCriteria) continue;
                if (world.field_72995_K) {
                    return;
                }
                Template template = ((WorldServer)world).func_184163_y().func_186237_a(world.func_73046_m(), new ResourceLocation("stacked_dimensions_warden", "underground_cabin"));
                if (template == null) {
                    return;
                }
                Rotation rotation = Rotation.values()[random.nextInt(3)];
                Mirror mirror = Mirror.values()[random.nextInt(2)];
                BlockPos spawnTo = new BlockPos(i, j + 0, k);
                IBlockState iblockstate = world.func_180495_p(spawnTo);
                world.func_184138_a(spawnTo, iblockstate, iblockstate, 3);
                template.func_186260_a(world, spawnTo, new PlacementSettings().func_186220_a(rotation).func_186214_a(mirror).func_186218_a((ChunkPos)null).func_186225_a((Block)null).func_186226_b(false).func_186222_a(false));
            }
        }
    }
}

