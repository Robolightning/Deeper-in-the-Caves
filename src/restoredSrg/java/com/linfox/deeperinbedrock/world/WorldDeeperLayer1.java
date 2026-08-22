package com.linfox.deeperinbedrock.world;

import com.google.common.cache.LoadingCache;
import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockHardstone;
import com.linfox.deeperinbedrock.block.BlockReinforcedDeepslate;
import com.linfox.deeperinbedrock.block.BlockSculkBlock;
import com.linfox.deeperinbedrock.item.ItemDeeperLayer1;
import com.linfox.deeperinbedrock.procedure.ProcedureNotFallIntoTheVoid;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockPortal;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DimensionType;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeCache;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.MapGenCavesHell;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerVoronoiZoom;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class WorldDeeperLayer1
extends ElementsStackedDimensionsWardenMod.ModElement {
    public static int DIMID = 3;
    public static final boolean NETHER_TYPE = true;
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:deeper_dark_portal")
    public static final BlockCustomPortal portal = null;
    public static DimensionType dtype;

    public WorldDeeperLayer1(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 20);
    }

    @Override
    public void initElements() {
        this.elements.blocks.add(() -> new BlockCustomPortal());
        this.elements.items.add(() -> (Item)new ItemBlock((Block)portal).setRegistryName(portal.getRegistryName()));
        this.elements.items.add(() -> (Item)new ItemDeeperLayer1().func_77655_b("deeper_dark").setRegistryName("deeper_dark"));
    }

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        if (DimensionManager.isDimensionRegistered((int)DIMID)) {
            DIMID = DimensionManager.getNextFreeDimId();
            System.err.println("Dimension ID for dimension deeper_dark is already registered. Falling back to ID: " + DIMID);
        }
        dtype = DimensionType.register((String)"deeper_dark", (String)"_deeper_dark", (int)DIMID, WorldProviderMod.class, (boolean)true);
        DimensionManager.registerDimension((int)DIMID, (DimensionType)dtype);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)ItemDeeperLayer1.block, (int)0, (ModelResourceLocation)new ModelResourceLocation("stacked_dimensions_warden:deeper_dark", "inventory"));
    }

    public static class BiomeProviderCustom
    extends BiomeProvider {
        private GenLayer genBiomes;
        private GenLayer biomeIndexLayer;
        private BiomeCache biomeCache = new BiomeCache((BiomeProvider)this);

        public BiomeProviderCustom() {
        }

        public BiomeProviderCustom(long seed) {
            GenLayer[] agenlayer = this.makeTheWorld(seed);
            this.genBiomes = agenlayer[0];
            this.biomeIndexLayer = agenlayer[1];
        }

        private GenLayer[] makeTheWorld(long seed) {
            GenLayerBiomesCustom biomes = new GenLayerBiomesCustom(1L);
            biomes = new GenLayerZoom(1000L, (GenLayer)biomes);
            biomes = new GenLayerZoom(1001L, (GenLayer)biomes);
            biomes = new GenLayerZoom(1002L, (GenLayer)biomes);
            biomes = new GenLayerZoom(1003L, (GenLayer)biomes);
            biomes = new GenLayerZoom(1004L, (GenLayer)biomes);
            biomes = new GenLayerZoom(1005L, (GenLayer)biomes);
            GenLayerVoronoiZoom genlayervoronoizoom = new GenLayerVoronoiZoom(10L, (GenLayer)biomes);
            biomes.func_75905_a(seed);
            genlayervoronoizoom.func_75905_a(seed);
            return new GenLayer[]{biomes, genlayervoronoizoom};
        }

        public BiomeProviderCustom(World world) {
            this(world.func_72905_C());
        }

        public void func_76938_b() {
            this.biomeCache.func_76838_a();
        }

        public Biome func_180631_a(BlockPos pos) {
            return this.func_180300_a(pos, null);
        }

        public Biome func_180300_a(BlockPos pos, Biome defaultBiome) {
            return this.biomeCache.func_180284_a(pos.func_177958_n(), pos.func_177952_p(), defaultBiome);
        }

        public Biome[] func_76933_b(Biome[] oldBiomeList, int x, int z, int width, int depth) {
            return this.func_76931_a(oldBiomeList, x, z, width, depth, true);
        }

        public Biome[] func_76937_a(Biome[] biomes, int x, int z, int width, int height) {
            IntCache.func_76446_a();
            if (biomes == null || biomes.length < width * height) {
                biomes = new Biome[width * height];
            }
            int[] aint = this.genBiomes.func_75904_a(x, z, width, height);
            try {
                for (int i = 0; i < width * height; ++i) {
                    biomes[i] = Biome.func_180276_a((int)aint[i], (Biome)Biomes.field_180279_ad);
                }
                return biomes;
            } catch (Throwable throwable) {
                CrashReport crashreport = CrashReport.func_85055_a((Throwable)throwable, (String)"Invalid Biome id");
                CrashReportCategory crashreportcategory = crashreport.func_85058_a("RawBiomeBlock");
                crashreportcategory.func_71507_a("biomes[] size", (Object)biomes.length);
                crashreportcategory.func_71507_a("x", (Object)x);
                crashreportcategory.func_71507_a("z", (Object)z);
                crashreportcategory.func_71507_a("w", (Object)width);
                crashreportcategory.func_71507_a("h", (Object)height);
                throw new ReportedException(crashreport);
            }
        }

        public Biome[] func_76931_a(@Nullable Biome[] listToReuse, int x, int z, int width, int length, boolean cacheFlag) {
            IntCache.func_76446_a();
            if (listToReuse == null || listToReuse.length < width * length) {
                listToReuse = new Biome[width * length];
            }
            if (cacheFlag && width == 16 && length == 16 && (x & 0xF) == 0 && (z & 0xF) == 0) {
                Biome[] abiome = this.biomeCache.func_76839_e(x, z);
                System.arraycopy(abiome, 0, listToReuse, 0, width * length);
                return listToReuse;
            }
            int[] aint = this.biomeIndexLayer.func_75904_a(x, z, width, length);
            for (int i = 0; i < width * length; ++i) {
                listToReuse[i] = Biome.func_180276_a((int)aint[i], (Biome)Biomes.field_180279_ad);
            }
            return listToReuse;
        }

        public boolean func_76940_a(int x, int z, int radius, List<Biome> allowed) {
            IntCache.func_76446_a();
            int i = x - radius >> 2;
            int j = z - radius >> 2;
            int k = x + radius >> 2;
            int l = z + radius >> 2;
            int i1 = k - i + 1;
            int j1 = l - j + 1;
            int[] aint = this.genBiomes.func_75904_a(i, j, i1, j1);
            try {
                for (int k1 = 0; k1 < i1 * j1; ++k1) {
                    Biome biome = Biome.func_150568_d((int)aint[k1]);
                    if (allowed.contains(biome)) continue;
                    return false;
                }
                return true;
            } catch (Throwable throwable) {
                CrashReport crashreport = CrashReport.func_85055_a((Throwable)throwable, (String)"Invalid Biome id");
                CrashReportCategory crashreportcategory = crashreport.func_85058_a("Layer");
                crashreportcategory.func_71507_a("Layer", (Object)this.genBiomes.toString());
                crashreportcategory.func_71507_a("x", (Object)x);
                crashreportcategory.func_71507_a("z", (Object)z);
                crashreportcategory.func_71507_a("radius", (Object)radius);
                crashreportcategory.func_71507_a("allowed", allowed);
                throw new ReportedException(crashreport);
            }
        }

        @Nullable
        public BlockPos func_180630_a(int x, int z, int range, List<Biome> biomes, Random random) {
            IntCache.func_76446_a();
            int i = x - range >> 2;
            int j = z - range >> 2;
            int k = x + range >> 2;
            int l = z + range >> 2;
            int i1 = k - i + 1;
            int j1 = l - j + 1;
            int[] aint = this.genBiomes.func_75904_a(i, j, i1, j1);
            BlockPos blockpos = null;
            int k1 = 0;
            for (int l1 = 0; l1 < i1 * j1; ++l1) {
                int i2 = i + l1 % i1 << 2;
                int j2 = j + l1 / i1 << 2;
                Biome biome = Biome.func_150568_d((int)aint[l1]);
                if (!biomes.contains(biome) || blockpos != null && random.nextInt(k1 + 1) != 0) continue;
                blockpos = new BlockPos(i2, 0, j2);
                ++k1;
            }
            return blockpos;
        }
    }

    public static class GenLayerBiomesCustom
    extends GenLayer {
        private Biome[] allowedBiomes = new Biome[]{(Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:deeper_dark")), (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:deepslate_barren")), (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:sculk_crystal_cave")), (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:abandoned_civilization"))};

        public GenLayerBiomesCustom(long seed) {
            super(seed);
        }

        public int[] func_75904_a(int x, int z, int width, int depth) {
            int[] dest = IntCache.func_76445_a((int)(width * depth));
            for (int dz = 0; dz < depth; ++dz) {
                for (int dx = 0; dx < width; ++dx) {
                    this.func_75903_a(dx + x, dz + z);
                    dest[dx + dz * width] = Biome.func_185362_a((Biome)this.allowedBiomes[this.func_75902_a(this.allowedBiomes.length)]);
                }
            }
            return dest;
        }
    }

    public static class ChunkProviderModded
    implements IChunkGenerator {
        private static final IBlockState STONE = BlockHardstone.block.func_176223_P();
        private static final IBlockState STONE2 = BlockHardstone.block.func_176223_P();
        private static final IBlockState STONE3 = BlockHardstone.block.func_176223_P();
        private static final IBlockState FLUID = BlockSculkBlock.block.func_176223_P();
        private static final IBlockState AIR = Blocks.field_150350_a.func_176223_P();
        private static final IBlockState BEDROCK = Blocks.field_150357_h.func_176223_P();
        private static final int SEALEVEL = 63;
        private final World world;
        private final Random random;
        private final NoiseGeneratorOctaves lperlinNoise1;
        private final NoiseGeneratorOctaves lperlinNoise2;
        private final NoiseGeneratorOctaves perlinNoise1;
        private final NoiseGeneratorOctaves secondaryStoneNoiseGen;
        private final NoiseGeneratorOctaves depthNoiseGen;
        private final NoiseGeneratorOctaves depthNoise;
        private final MapGenBase genNetherCaves;
        private double[] stoneNoise3 = new double[256];
        private double[] stoneNoise2 = new double[256];
        private double[] depthBuffer = new double[256];
        private double[] buffer;
        private double[] pnr;
        private double[] ar;
        private double[] br;
        private double[] dr;
        double[] unused;

        public ChunkProviderModded(World worldIn, long seed) {
            worldIn.func_181544_b(63);
            this.world = worldIn;
            this.random = new Random(seed);
            this.lperlinNoise1 = new NoiseGeneratorOctaves(this.random, 16);
            this.lperlinNoise2 = new NoiseGeneratorOctaves(this.random, 16);
            this.perlinNoise1 = new NoiseGeneratorOctaves(this.random, 8);
            this.secondaryStoneNoiseGen = new NoiseGeneratorOctaves(this.random, 4);
            this.depthNoiseGen = new NoiseGeneratorOctaves(this.random, 4);
            this.depthNoise = new NoiseGeneratorOctaves(this.random, 16);
            this.genNetherCaves = new MapGenCavesHell();
        }

        public Chunk func_185932_a(int x, int z) {
            this.random.setSeed((long)x * 347539041L + (long)z * 535358712L);
            ChunkPrimer chunkprimer = new ChunkPrimer();
            this.prepareHeights(x, z, chunkprimer);
            this.buildSurfaces(x, z, chunkprimer);
            this.genNetherCaves.func_186125_a(this.world, x, z, chunkprimer);
            Chunk chunk = new Chunk(this.world, chunkprimer, x, z);
            Biome[] abiome = this.world.func_72959_q().func_76933_b((Biome[])null, x * 16, z * 16, 16, 16);
            byte[] abyte = chunk.func_76605_m();
            for (int i = 0; i < abyte.length; ++i) {
                abyte[i] = (byte)Biome.func_185362_a((Biome)abiome[i]);
            }
            chunk.func_76613_n();
            return chunk;
        }

        public void func_185931_b(int x, int z) {
            BlockFalling.field_149832_M = true;
            ForgeEventFactory.onChunkPopulate((boolean)true, (IChunkGenerator)this, (World)this.world, (Random)this.random, (int)x, (int)z, (boolean)false);
            int i = x * 16;
            int j = z * 16;
            BlockPos blockpos = new BlockPos(i, 0, j);
            Biome biome = this.world.func_180494_b(blockpos.func_177982_a(16, 0, 16));
            ChunkPos chunkpos = new ChunkPos(x, z);
            MinecraftForge.EVENT_BUS.post((Event)new DecorateBiomeEvent.Pre(this.world, this.random, blockpos));
            biome.func_180624_a(this.world, this.random, new BlockPos(i, 0, j));
            MinecraftForge.EVENT_BUS.post((Event)new DecorateBiomeEvent.Post(this.world, this.random, blockpos));
            if (TerrainGen.populate((IChunkGenerator)this, (World)this.world, (Random)this.random, (int)x, (int)z, (boolean)false, (PopulateChunkEvent.Populate.EventType)PopulateChunkEvent.Populate.EventType.ANIMALS)) {
                WorldEntitySpawner.func_77191_a((World)this.world, (Biome)biome, (int)(i + 8), (int)(j + 8), (int)16, (int)16, (Random)this.random);
            }
            ForgeEventFactory.onChunkPopulate((boolean)false, (IChunkGenerator)this, (World)this.world, (Random)this.random, (int)x, (int)z, (boolean)false);
            BlockFalling.field_149832_M = false;
        }

        public List<Biome.SpawnListEntry> func_177458_a(EnumCreatureType creatureType, BlockPos pos) {
            return this.world.func_180494_b(pos).func_76747_a(creatureType);
        }

        public void func_180514_a(Chunk chunkIn, int x, int z) {
        }

        public boolean func_193414_a(World worldIn, String structureName, BlockPos pos) {
            return false;
        }

        public BlockPos func_180513_a(World worldIn, String structureName, BlockPos position, boolean findUnexplored) {
            return null;
        }

        public boolean func_185933_a(Chunk chunkIn, int x, int z) {
            return false;
        }

        public void prepareHeights(int p_185936_1_, int p_185936_2_, ChunkPrimer primer) {
            int i = 4;
            int j = this.world.func_181545_F() / 2 + 1;
            int k = 5;
            int l = 17;
            int i1 = 5;
            this.buffer = this.getHeights(this.buffer, p_185936_1_ * 4, 0, p_185936_2_ * 4, 5, 17, 5);
            for (int j1 = 0; j1 < 4; ++j1) {
                for (int k1 = 0; k1 < 4; ++k1) {
                    for (int l1 = 0; l1 < 16; ++l1) {
                        double d0 = 0.125;
                        double d1 = this.buffer[((j1 + 0) * 5 + k1 + 0) * 17 + l1 + 0];
                        double d2 = this.buffer[((j1 + 0) * 5 + k1 + 1) * 17 + l1 + 0];
                        double d3 = this.buffer[((j1 + 1) * 5 + k1 + 0) * 17 + l1 + 0];
                        double d4 = this.buffer[((j1 + 1) * 5 + k1 + 1) * 17 + l1 + 0];
                        double d5 = (this.buffer[((j1 + 0) * 5 + k1 + 0) * 17 + l1 + 1] - d1) * 0.125;
                        double d6 = (this.buffer[((j1 + 0) * 5 + k1 + 1) * 17 + l1 + 1] - d2) * 0.125;
                        double d7 = (this.buffer[((j1 + 1) * 5 + k1 + 0) * 17 + l1 + 1] - d3) * 0.125;
                        double d8 = (this.buffer[((j1 + 1) * 5 + k1 + 1) * 17 + l1 + 1] - d4) * 0.125;
                        for (int i2 = 0; i2 < 8; ++i2) {
                            double d9 = 0.25;
                            double d10 = d1;
                            double d11 = d2;
                            double d12 = (d3 - d1) * 0.25;
                            double d13 = (d4 - d2) * 0.25;
                            for (int j2 = 0; j2 < 4; ++j2) {
                                double d14 = 0.25;
                                double d15 = d10;
                                double d16 = (d11 - d10) * 0.25;
                                for (int k2 = 0; k2 < 4; ++k2) {
                                    IBlockState iblockstate = null;
                                    if (l1 * 8 + i2 < j) {
                                        iblockstate = FLUID;
                                    }
                                    if (d15 > 0.0) {
                                        iblockstate = STONE;
                                    }
                                    int l2 = j2 + j1 * 4;
                                    int i3 = i2 + l1 * 8;
                                    int j3 = k2 + k1 * 4;
                                    primer.func_177855_a(l2, i3, j3, iblockstate);
                                    d15 += d16;
                                }
                                d10 += d12;
                                d11 += d13;
                            }
                            d1 += d5;
                            d2 += d6;
                            d3 += d7;
                            d4 += d8;
                        }
                    }
                }
            }
        }

        private double[] getHeights(double[] p_185938_1_, int p_185938_2_, int p_185938_3_, int p_185938_4_, int p_185938_5_, int p_185938_6_, int p_185938_7_) {
            if (p_185938_1_ == null) {
                p_185938_1_ = new double[p_185938_5_ * p_185938_6_ * p_185938_7_];
            }
            ChunkGeneratorEvent.InitNoiseField event = new ChunkGeneratorEvent.InitNoiseField((IChunkGenerator)this, p_185938_1_, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, p_185938_6_, p_185938_7_);
            MinecraftForge.EVENT_BUS.post((Event)event);
            if (event.getResult() == Event.Result.DENY) {
                return event.getNoisefield();
            }
            double d0 = 684.412;
            double d1 = 2053.236;
            this.unused = new NoiseGeneratorOctaves(this.random, 10).func_76304_a(this.unused, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, 1, p_185938_7_, 1.0, 0.0, 1.0);
            this.dr = this.depthNoise.func_76304_a(this.dr, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, 1, p_185938_7_, 100.0, 0.0, 100.0);
            this.pnr = this.perlinNoise1.func_76304_a(this.pnr, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, p_185938_6_, p_185938_7_, 8.555150000000001, 34.2206, 8.555150000000001);
            this.ar = this.lperlinNoise1.func_76304_a(this.ar, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, p_185938_6_, p_185938_7_, 684.412, 2053.236, 684.412);
            this.br = this.lperlinNoise2.func_76304_a(this.br, p_185938_2_, p_185938_3_, p_185938_4_, p_185938_5_, p_185938_6_, p_185938_7_, 684.412, 2053.236, 684.412);
            int i = 0;
            double[] adouble = new double[p_185938_6_];
            for (int j = 0; j < p_185938_6_; ++j) {
                adouble[j] = Math.cos((double)j * Math.PI * 6.0 / (double)p_185938_6_) * 2.0;
                double d2 = j;
                if (j > p_185938_6_ / 2) {
                    d2 = p_185938_6_ - 1 - j;
                }
                if (!(d2 < 4.0)) continue;
                d2 = 4.0 - d2;
                int n = j;
                adouble[n] = adouble[n] - d2 * d2 * d2 * 10.0;
            }
            for (int l = 0; l < p_185938_5_; ++l) {
                for (int i1 = 0; i1 < p_185938_7_; ++i1) {
                    double d3 = 0.0;
                    for (int k = 0; k < p_185938_6_; ++k) {
                        double d4 = adouble[k];
                        double d5 = this.ar[i] / 512.0;
                        double d6 = this.br[i] / 512.0;
                        double d7 = (this.pnr[i] / 10.0 + 1.0) / 2.0;
                        double d8 = d7 < 0.0 ? d5 : (d7 > 1.0 ? d6 : d5 + (d6 - d5) * d7);
                        d8 -= d4;
                        if (k > p_185938_6_ - 4) {
                            double d9 = (float)(k - (p_185938_6_ - 4)) / 3.0f;
                            d8 = d8 * (1.0 - d9) + -10.0 * d9;
                        }
                        if ((double)k < 0.0) {
                            double d10 = (0.0 - (double)k) / 4.0;
                            d10 = MathHelper.func_151237_a((double)d10, (double)0.0, (double)1.0);
                            d8 = d8 * (1.0 - d10) + -10.0 * d10;
                        }
                        p_185938_1_[i] = d8;
                        ++i;
                    }
                }
            }
            return p_185938_1_;
        }

        public void buildSurfaces(int p_185937_1_, int p_185937_2_, ChunkPrimer primer) {
            if (!ForgeEventFactory.onReplaceBiomeBlocks((IChunkGenerator)this, (int)p_185937_1_, (int)p_185937_2_, (ChunkPrimer)primer, (World)this.world)) {
                return;
            }
            int i = this.world.func_181545_F() + 1;
            double d0 = 0.03125;
            this.stoneNoise2 = this.secondaryStoneNoiseGen.func_76304_a(this.stoneNoise2, p_185937_1_ * 16, p_185937_2_ * 16, 0, 16, 16, 1, 0.03125, 0.03125, 1.0);
            this.stoneNoise3 = this.secondaryStoneNoiseGen.func_76304_a(this.stoneNoise3, p_185937_1_ * 16, 109, p_185937_2_ * 16, 16, 1, 16, 0.03125, 1.0, 0.03125);
            this.depthBuffer = this.depthNoiseGen.func_76304_a(this.depthBuffer, p_185937_1_ * 16, p_185937_2_ * 16, 0, 16, 16, 1, 0.0625, 0.0625, 0.0625);
            for (int j = 0; j < 16; ++j) {
                for (int k = 0; k < 16; ++k) {
                    boolean flag = this.stoneNoise2[j + k * 16] + this.random.nextDouble() * 0.2 > 0.0;
                    boolean flag1 = this.stoneNoise3[j + k * 16] + this.random.nextDouble() * 0.2 > 0.0;
                    int l = (int)(this.depthBuffer[j + k * 16] / 3.0 + 3.0 + this.random.nextDouble() * 0.25);
                    int i1 = -1;
                    IBlockState iblockstate = STONE;
                    IBlockState iblockstate1 = STONE;
                    for (int j1 = 127; j1 >= 0; --j1) {
                        if (j1 < 127 - this.random.nextInt(5) && j1 > this.random.nextInt(5)) {
                            IBlockState iblockstate2 = primer.func_177856_a(k, j1, j);
                            if (iblockstate2.func_177230_c() != null && iblockstate2.func_185904_a() != Material.field_151579_a) {
                                if (iblockstate2.func_177230_c() != STONE.func_177230_c()) continue;
                                if (i1 == -1) {
                                    if (l <= 0) {
                                        iblockstate = AIR;
                                        iblockstate1 = STONE;
                                    } else if (j1 >= i - 4 && j1 <= i + 1) {
                                        iblockstate = STONE;
                                        iblockstate1 = STONE;
                                        if (flag1) {
                                            iblockstate = STONE3;
                                            iblockstate1 = STONE;
                                        }
                                        if (flag) {
                                            iblockstate = STONE2;
                                            iblockstate1 = STONE2;
                                        }
                                    }
                                    if (j1 < i && (iblockstate == null || iblockstate.func_185904_a() == Material.field_151579_a)) {
                                        iblockstate = FLUID;
                                    }
                                    i1 = l;
                                    if (j1 >= i - 1) {
                                        primer.func_177855_a(k, j1, j, iblockstate);
                                        continue;
                                    }
                                    primer.func_177855_a(k, j1, j, iblockstate1);
                                    continue;
                                }
                                if (i1 <= 0) continue;
                                --i1;
                                primer.func_177855_a(k, j1, j, iblockstate1);
                                continue;
                            }
                            i1 = -1;
                            continue;
                        }
                        primer.func_177855_a(k, j1, j, BEDROCK);
                    }
                }
            }
        }
    }

    public static class BlockCustomPortal
    extends BlockPortal {
        public BlockCustomPortal() {
            this.func_149711_c(-1.0f);
            this.func_149663_c("deeper_dark_portal");
            this.setRegistryName("deeper_dark_portal");
            this.func_149715_a(1.0f);
        }

        public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        }

        public void portalSpawn(World worldIn, BlockPos pos) {
            Size portalsize = new Size(worldIn, pos, EnumFacing.Axis.X);
            if (portalsize.isValid() && portalsize.portalBlockCount == 0) {
                portalsize.placePortalBlocks();
            } else {
                portalsize = new Size(worldIn, pos, EnumFacing.Axis.Z);
                if (portalsize.isValid() && portalsize.portalBlockCount == 0) {
                    portalsize.placePortalBlocks();
                }
            }
        }

        public BlockPattern.PatternHelper func_181089_f(World worldIn, BlockPos p_181089_2_) {
            EnumFacing.Axis enumfacing$axis = EnumFacing.Axis.Z;
            Size blockportal$size = new Size(worldIn, p_181089_2_, EnumFacing.Axis.X);
            LoadingCache loadingcache = BlockPattern.func_181627_a((World)worldIn, (boolean)true);
            if (!blockportal$size.isValid()) {
                enumfacing$axis = EnumFacing.Axis.X;
                blockportal$size = new Size(worldIn, p_181089_2_, EnumFacing.Axis.Z);
            }
            if (!blockportal$size.isValid()) {
                return new BlockPattern.PatternHelper(p_181089_2_, EnumFacing.NORTH, EnumFacing.UP, loadingcache, 1, 1, 1);
            }
            int[] aint = new int[EnumFacing.AxisDirection.values().length];
            EnumFacing enumfacing = blockportal$size.rightDir.func_176735_f();
            BlockPos blockpos = blockportal$size.bottomLeft.func_177981_b(blockportal$size.getHeight() - 1);
            for (EnumFacing.AxisDirection enumfacing$axisdirection : EnumFacing.AxisDirection.values()) {
                BlockPattern.PatternHelper blockpattern$patternhelper = new BlockPattern.PatternHelper(enumfacing.func_176743_c() == enumfacing$axisdirection ? blockpos : blockpos.func_177967_a(blockportal$size.rightDir, blockportal$size.getWidth() - 1), EnumFacing.func_181076_a((EnumFacing.AxisDirection)enumfacing$axisdirection, (EnumFacing.Axis)enumfacing$axis), EnumFacing.UP, loadingcache, blockportal$size.getWidth(), blockportal$size.getHeight(), 1);
                for (int i = 0; i < blockportal$size.getWidth(); ++i) {
                    for (int j = 0; j < blockportal$size.getHeight(); ++j) {
                        BlockWorldState blockworldstate = blockpattern$patternhelper.func_177670_a(i, j, 1);
                        if (blockworldstate.func_177509_a() == null || blockworldstate.func_177509_a().func_185904_a() == Material.field_151579_a) continue;
                        int n = enumfacing$axisdirection.ordinal();
                        aint[n] = aint[n] + 1;
                    }
                }
            }
            EnumFacing.AxisDirection enumfacing$axisdirection1 = EnumFacing.AxisDirection.POSITIVE;
            for (EnumFacing.AxisDirection enumfacing$axisdirection2 : EnumFacing.AxisDirection.values()) {
                if (aint[enumfacing$axisdirection2.ordinal()] >= aint[enumfacing$axisdirection1.ordinal()]) continue;
                enumfacing$axisdirection1 = enumfacing$axisdirection2;
            }
            return new BlockPattern.PatternHelper(enumfacing.func_176743_c() == enumfacing$axisdirection1 ? blockpos : blockpos.func_177967_a(blockportal$size.rightDir, blockportal$size.getWidth() - 1), EnumFacing.func_181076_a((EnumFacing.AxisDirection)enumfacing$axisdirection1, (EnumFacing.Axis)enumfacing$axis), EnumFacing.UP, loadingcache, blockportal$size.getWidth(), blockportal$size.getHeight(), 1);
        }

        public void func_189540_a(IBlockState state, World worldIn, BlockPos pos, Block blockIn, BlockPos fromPos) {
            Size blockportal$size1;
            EnumFacing.Axis enumfacing$axis = (EnumFacing.Axis)state.func_177229_b((IProperty)field_176550_a);
            if (enumfacing$axis == EnumFacing.Axis.X) {
                Size blockportal$size = new Size(worldIn, pos, EnumFacing.Axis.X);
                if (!blockportal$size.isValid() || blockportal$size.portalBlockCount < blockportal$size.width * blockportal$size.height) {
                    worldIn.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
                }
            } else if (!(enumfacing$axis != EnumFacing.Axis.Z || (blockportal$size1 = new Size(worldIn, pos, EnumFacing.Axis.Z)).isValid() && blockportal$size1.portalBlockCount >= blockportal$size1.width * blockportal$size1.height)) {
                worldIn.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
            }
        }

        @SideOnly(value=Side.CLIENT)
        public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
            for (int i = 0; i < 4; ++i) {
                double px = (float)pos.func_177958_n() + random.nextFloat();
                double py = (float)pos.func_177956_o() + random.nextFloat();
                double pz = (float)pos.func_177952_p() + random.nextFloat();
                double vx = ((double)random.nextFloat() - 0.5) / 2.0;
                double vy = ((double)random.nextFloat() - 0.5) / 2.0;
                double vz = ((double)random.nextFloat() - 0.5) / 2.0;
                int j = random.nextInt(4) - 1;
                if (world.func_180495_p(pos.func_177976_e()).func_177230_c() != this && world.func_180495_p(pos.func_177974_f()).func_177230_c() != this) {
                    px = (double)pos.func_177958_n() + 0.5 + 0.25 * (double)j;
                    vx = random.nextFloat() * 2.0f * (float)j;
                } else {
                    pz = (double)pos.func_177952_p() + 0.5 + 0.25 * (double)j;
                    vz = random.nextFloat() * 2.0f * (float)j;
                }
                world.func_175688_a(EnumParticleTypes.WATER_BUBBLE, px, py, pz, vx, vy, vz, new int[0]);
            }
            if (random.nextInt(110) == 0) {
                world.func_184134_a((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("block.portal.ambient")), SoundCategory.BLOCKS, 0.5f, random.nextFloat() * 0.4f + 0.8f, false);
            }
        }

        public void func_180634_a(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
            if (!worldIn.field_72995_K && !entityIn.func_184218_aH() && !entityIn.func_184207_aI() && entityIn instanceof EntityPlayerMP) {
                EntityPlayerMP thePlayer = (EntityPlayerMP)entityIn;
                if (thePlayer.field_71088_bW > 0) {
                    thePlayer.field_71088_bW = 10;
                } else if (thePlayer.field_71093_bK != DIMID) {
                    thePlayer.field_71088_bW = 10;
                    ReflectionHelper.setPrivateValue(EntityPlayerMP.class, (Object)thePlayer, (Object)true, (String)"invulnerableDimensionChange", (String)"field_184851_cj");
                    thePlayer.field_71133_b.func_184103_al().transferPlayerToDimension(thePlayer, DIMID, (Teleporter)this.getTeleporterForDimension((Entity)thePlayer, pos, DIMID));
                } else {
                    thePlayer.field_71088_bW = 10;
                    ReflectionHelper.setPrivateValue(EntityPlayerMP.class, (Object)thePlayer, (Object)true, (String)"invulnerableDimensionChange", (String)"field_184851_cj");
                    thePlayer.field_71133_b.func_184103_al().transferPlayerToDimension(thePlayer, 0, (Teleporter)this.getTeleporterForDimension((Entity)thePlayer, pos, 0));
                }
            }
        }

        private TeleporterDimensionMod getTeleporterForDimension(Entity entity, BlockPos pos, int dimid) {
            BlockPattern.PatternHelper bph = portal.func_181089_f(entity.field_70170_p, new BlockPos((Vec3i)pos));
            double d0 = bph.func_177669_b().func_176740_k() == EnumFacing.Axis.X ? (double)bph.func_181117_a().func_177952_p() : (double)bph.func_181117_a().func_177958_n();
            double d1 = bph.func_177669_b().func_176740_k() == EnumFacing.Axis.X ? entity.field_70161_v : entity.field_70165_t;
            d1 = Math.abs(MathHelper.func_181160_c((double)(d1 - (double)(bph.func_177669_b().func_176746_e().func_176743_c() == EnumFacing.AxisDirection.NEGATIVE ? 1 : 0)), (double)d0, (double)(d0 - (double)bph.func_181118_d())));
            double d2 = MathHelper.func_181160_c((double)(entity.field_70163_u - 1.0), (double)bph.func_181117_a().func_177956_o(), (double)(bph.func_181117_a().func_177956_o() - bph.func_181119_e()));
            return new TeleporterDimensionMod(entity.func_184102_h().func_71218_a(dimid), new Vec3d(d1, d2, 0.0), bph.func_177669_b());
        }

        public static class Size {
            private final World world;
            private final EnumFacing.Axis axis;
            private final EnumFacing rightDir;
            private final EnumFacing leftDir;
            private int portalBlockCount;
            private BlockPos bottomLeft;
            private int height;
            private int width;

            public Size(World worldIn, BlockPos p_i45694_2_, EnumFacing.Axis p_i45694_3_) {
                this.world = worldIn;
                this.axis = p_i45694_3_;
                if (p_i45694_3_ == EnumFacing.Axis.X) {
                    this.leftDir = EnumFacing.EAST;
                    this.rightDir = EnumFacing.WEST;
                } else {
                    this.leftDir = EnumFacing.NORTH;
                    this.rightDir = EnumFacing.SOUTH;
                }
                BlockPos blockpos = p_i45694_2_;
                while (p_i45694_2_.func_177956_o() > blockpos.func_177956_o() - 21 && p_i45694_2_.func_177956_o() > 0 && this.isEmptyBlock(worldIn.func_180495_p(p_i45694_2_.func_177977_b()).func_177230_c())) {
                    p_i45694_2_ = p_i45694_2_.func_177977_b();
                }
                int i = this.getDistanceUntilEdge(p_i45694_2_, this.leftDir) - 1;
                if (i >= 0) {
                    this.bottomLeft = p_i45694_2_.func_177967_a(this.leftDir, i);
                    this.width = this.getDistanceUntilEdge(this.bottomLeft, this.rightDir);
                    if (this.width < 2 || this.width > 21) {
                        this.bottomLeft = null;
                        this.width = 0;
                    }
                }
                if (this.bottomLeft != null) {
                    this.height = this.calculatePortalHeight();
                }
            }

            protected int getDistanceUntilEdge(BlockPos p_180120_1_, EnumFacing p_180120_2_) {
                BlockPos blockpos;
                int i;
                for (i = 0; i < 22 && this.isEmptyBlock(this.world.func_180495_p(blockpos = p_180120_1_.func_177967_a(p_180120_2_, i)).func_177230_c()) && this.world.func_180495_p(blockpos.func_177977_b()).func_177230_c() == BlockReinforcedDeepslate.block.func_176223_P().func_177230_c(); ++i) {
                }
                Block block = this.world.func_180495_p(p_180120_1_.func_177967_a(p_180120_2_, i)).func_177230_c();
                return block == BlockReinforcedDeepslate.block.func_176223_P().func_177230_c() ? i : 0;
            }

            public int getHeight() {
                return this.height;
            }

            public int getWidth() {
                return this.width;
            }

            protected int calculatePortalHeight() {
                this.height = 0;
                block0: while (this.height < 21) {
                    for (int i = 0; i < this.width; ++i) {
                        BlockPos blockpos = this.bottomLeft.func_177967_a(this.rightDir, i).func_177981_b(this.height);
                        Block block = this.world.func_180495_p(blockpos).func_177230_c();
                        if (!this.isEmptyBlock(block)) break block0;
                        if (block == portal) {
                            ++this.portalBlockCount;
                        }
                        if (i == 0 ? (block = this.world.func_180495_p(blockpos.func_177972_a(this.leftDir)).func_177230_c()) != BlockReinforcedDeepslate.block.func_176223_P().func_177230_c() : i == this.width - 1 && (block = this.world.func_180495_p(blockpos.func_177972_a(this.rightDir)).func_177230_c()) != BlockReinforcedDeepslate.block.func_176223_P().func_177230_c()) break block0;
                    }
                    ++this.height;
                }
                for (int j = 0; j < this.width; ++j) {
                    if (this.world.func_180495_p(this.bottomLeft.func_177967_a(this.rightDir, j).func_177981_b(this.height)).func_177230_c() == BlockReinforcedDeepslate.block.func_176223_P().func_177230_c()) continue;
                    this.height = 0;
                    break;
                }
                if (this.height <= 21 && this.height >= 3) {
                    return this.height;
                }
                this.bottomLeft = null;
                this.width = 0;
                this.height = 0;
                return 0;
            }

            protected boolean isEmptyBlock(Block blockIn) {
                return blockIn.func_176223_P().func_185904_a() == Material.field_151579_a || blockIn == Blocks.field_150480_ab || blockIn == portal;
            }

            public boolean isValid() {
                return this.bottomLeft != null && this.width >= 2 && this.width <= 21 && this.height >= 3 && this.height <= 21;
            }

            public void placePortalBlocks() {
                for (int i = 0; i < this.width; ++i) {
                    BlockPos blockpos = this.bottomLeft.func_177967_a(this.rightDir, i);
                    for (int j = 0; j < this.height; ++j) {
                        this.world.func_180501_a(blockpos.func_177981_b(j), portal.func_176223_P().func_177226_a((IProperty)BlockPortal.field_176550_a, (Comparable)this.axis), 2);
                    }
                }
            }
        }
    }

    public static class TeleporterDimensionMod
    extends Teleporter {
        private Vec3d lastPortalVec;
        private EnumFacing teleportDirection;

        public TeleporterDimensionMod(WorldServer worldServer, Vec3d lastPortalVec, EnumFacing teleportDirection) {
            super(worldServer);
            this.lastPortalVec = lastPortalVec;
            this.teleportDirection = teleportDirection;
        }

        public boolean func_85188_a(Entity entityIn) {
            int i = 16;
            double d0 = -1.0;
            int j = MathHelper.func_76128_c((double)entityIn.field_70165_t);
            int k = MathHelper.func_76128_c((double)entityIn.field_70163_u);
            int l = MathHelper.func_76128_c((double)entityIn.field_70161_v);
            int i1 = j;
            int j1 = k;
            int k1 = l;
            int l1 = 0;
            int i2 = this.field_77187_a.nextInt(4);
            BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
            for (int j2 = j - 16; j2 <= j + 16; ++j2) {
                double d1 = (double)j2 + 0.5 - entityIn.field_70165_t;
                for (int l2 = l - 16; l2 <= l + 16; ++l2) {
                    double d2 = (double)l2 + 0.5 - entityIn.field_70161_v;
                    block2: for (int j3 = this.field_85192_a.func_72940_L() - 1; j3 >= 0; --j3) {
                        if (!this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos.func_181079_c(j2, j3, l2))) continue;
                        while (j3 > 0 && this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos.func_181079_c(j2, j3 - 1, l2))) {
                            --j3;
                        }
                        for (int k3 = i2; k3 < i2 + 4; ++k3) {
                            int l3 = k3 % 2;
                            int i4 = 1 - l3;
                            if (k3 % 4 >= 2) {
                                l3 = -l3;
                                i4 = -i4;
                            }
                            for (int j4 = 0; j4 < 3; ++j4) {
                                for (int k4 = 0; k4 < 4; ++k4) {
                                    for (int l4 = -1; l4 < 4; ++l4) {
                                        int i5 = j2 + (k4 - 1) * l3 + j4 * i4;
                                        int j5 = j3 + l4;
                                        int k5 = l2 + (k4 - 1) * i4 - j4 * l3;
                                        blockpos$mutableblockpos.func_181079_c(i5, j5, k5);
                                        if (l4 < 0 && !this.field_85192_a.func_180495_p((BlockPos)blockpos$mutableblockpos).func_185904_a().func_76220_a() || l4 >= 0 && !this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos)) continue block2;
                                    }
                                }
                            }
                            double d5 = (double)j3 + 0.5 - entityIn.field_70163_u;
                            double d7 = d1 * d1 + d5 * d5 + d2 * d2;
                            if (!(d0 < 0.0) && !(d7 < d0)) continue;
                            d0 = d7;
                            i1 = j2;
                            j1 = j3;
                            k1 = l2;
                            l1 = k3 % 4;
                        }
                    }
                }
            }
            if (d0 < 0.0) {
                for (int l5 = j - 16; l5 <= j + 16; ++l5) {
                    double d3 = (double)l5 + 0.5 - entityIn.field_70165_t;
                    for (int j6 = l - 16; j6 <= l + 16; ++j6) {
                        double d4 = (double)j6 + 0.5 - entityIn.field_70161_v;
                        block10: for (int i7 = this.field_85192_a.func_72940_L() - 1; i7 >= 0; --i7) {
                            if (!this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos.func_181079_c(l5, i7, j6))) continue;
                            while (i7 > 0 && this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos.func_181079_c(l5, i7 - 1, j6))) {
                                --i7;
                            }
                            for (int k7 = i2; k7 < i2 + 2; ++k7) {
                                int j8 = k7 % 2;
                                int j9 = 1 - j8;
                                for (int j10 = 0; j10 < 4; ++j10) {
                                    for (int j11 = -1; j11 < 4; ++j11) {
                                        int j12 = l5 + (j10 - 1) * j8;
                                        int i13 = i7 + j11;
                                        int j13 = j6 + (j10 - 1) * j9;
                                        blockpos$mutableblockpos.func_181079_c(j12, i13, j13);
                                        if (j11 < 0 && !this.field_85192_a.func_180495_p((BlockPos)blockpos$mutableblockpos).func_185904_a().func_76220_a() || j11 >= 0 && !this.field_85192_a.func_175623_d((BlockPos)blockpos$mutableblockpos)) continue block10;
                                    }
                                }
                                double d6 = (double)i7 + 0.5 - entityIn.field_70163_u;
                                double d8 = d3 * d3 + d6 * d6 + d4 * d4;
                                if (!(d0 < 0.0) && !(d8 < d0)) continue;
                                d0 = d8;
                                i1 = l5;
                                j1 = i7;
                                k1 = j6;
                                l1 = k7 % 2;
                            }
                        }
                    }
                }
            }
            int i6 = i1;
            int k2 = j1;
            int k6 = k1;
            int l6 = l1 % 2;
            int i3 = 1 - l6;
            if (l1 % 4 >= 2) {
                l6 = -l6;
                i3 = -i3;
            }
            if (d0 < 0.0) {
                k2 = j1 = MathHelper.func_76125_a((int)j1, (int)70, (int)(this.field_85192_a.func_72940_L() - 10));
                for (int j7 = -1; j7 <= 1; ++j7) {
                    for (int l7 = 1; l7 < 3; ++l7) {
                        for (int k8 = -1; k8 < 3; ++k8) {
                            int k9 = i6 + (l7 - 1) * l6 + j7 * i3;
                            int k10 = k2 + k8;
                            int k11 = k6 + (l7 - 1) * i3 - j7 * l6;
                            boolean flag = k8 < 0;
                            this.field_85192_a.func_175656_a(new BlockPos(k9, k10, k11), flag ? BlockReinforcedDeepslate.block.func_176223_P().func_177230_c().func_176223_P() : Blocks.field_150350_a.func_176223_P());
                        }
                    }
                }
            }
            IBlockState iblockstate = portal.func_176223_P().func_177226_a((IProperty)BlockPortal.field_176550_a, (Comparable)(l6 == 0 ? EnumFacing.Axis.Z : EnumFacing.Axis.X));
            for (int i8 = 0; i8 < 4; ++i8) {
                for (int l8 = 0; l8 < 4; ++l8) {
                    for (int l9 = -1; l9 < 4; ++l9) {
                        int l10 = i6 + (l8 - 1) * l6;
                        int l11 = k2 + l9;
                        int k12 = k6 + (l8 - 1) * i3;
                        boolean flag1 = l8 == 0 || l8 == 3 || l9 == -1 || l9 == 3;
                        this.field_85192_a.func_180501_a(new BlockPos(l10, l11, k12), flag1 ? BlockReinforcedDeepslate.block.func_176223_P().func_177230_c().func_176223_P() : iblockstate, 2);
                    }
                }
                for (int i9 = 0; i9 < 4; ++i9) {
                    for (int i10 = -1; i10 < 4; ++i10) {
                        int i11 = i6 + (i9 - 1) * l6;
                        int i12 = k2 + i10;
                        int l12 = k6 + (i9 - 1) * i3;
                        BlockPos blockpos = new BlockPos(i11, i12, l12);
                        this.field_85192_a.func_175685_c(blockpos, this.field_85192_a.func_180495_p(blockpos).func_177230_c(), false);
                    }
                }
            }
            return true;
        }

        public void func_180266_a(Entity entityIn, float rotationYaw) {
            if (this.field_85192_a.field_73011_w.func_186058_p().func_186068_a() != 1) {
                if (!this.func_180620_b(entityIn, rotationYaw)) {
                    this.func_85188_a(entityIn);
                    this.func_180620_b(entityIn, rotationYaw);
                }
            } else {
                int i = MathHelper.func_76128_c((double)entityIn.field_70165_t);
                int j = MathHelper.func_76128_c((double)entityIn.field_70163_u) - 1;
                int k = MathHelper.func_76128_c((double)entityIn.field_70161_v);
                boolean l = true;
                boolean i1 = false;
                for (int j1 = -2; j1 <= 2; ++j1) {
                    for (int k1 = -2; k1 <= 2; ++k1) {
                        for (int l1 = -1; l1 < 3; ++l1) {
                            int i2 = i + k1 * 1 + j1 * 0;
                            int j2 = j + l1;
                            int k2 = k + k1 * 0 - j1 * 1;
                            boolean flag = l1 < 0;
                            this.field_85192_a.func_175656_a(new BlockPos(i2, j2, k2), flag ? BlockReinforcedDeepslate.block.func_176223_P().func_177230_c().func_176223_P() : Blocks.field_150350_a.func_176223_P());
                        }
                    }
                }
                entityIn.func_70012_b((double)i, (double)j, (double)k, entityIn.field_70177_z, 0.0f);
                entityIn.field_70159_w = 0.0;
                entityIn.field_70181_x = 0.0;
                entityIn.field_70179_y = 0.0;
            }
        }

        public boolean func_180620_b(Entity entityIn, float rotationYaw) {
            int i = 128;
            double d0 = -1.0;
            int j = MathHelper.func_76128_c((double)entityIn.field_70165_t);
            int k = MathHelper.func_76128_c((double)entityIn.field_70161_v);
            boolean flag = true;
            BlockPos blockpos = BlockPos.field_177992_a;
            long l = ChunkPos.func_77272_a((int)j, (int)k);
            if (this.field_85191_c.containsKey(l)) {
                Teleporter.PortalPosition teleporter$portalposition = (Teleporter.PortalPosition)this.field_85191_c.get(l);
                d0 = 0.0;
                blockpos = teleporter$portalposition;
                teleporter$portalposition.field_85087_d = this.field_85192_a.func_82737_E();
                flag = false;
            } else {
                BlockPos blockpos3 = new BlockPos(entityIn);
                for (int i1 = -128; i1 <= 128; ++i1) {
                    for (int j1 = -128; j1 <= 128; ++j1) {
                        BlockPos blockpos1 = blockpos3.func_177982_a(i1, this.field_85192_a.func_72940_L() - 1 - blockpos3.func_177956_o(), j1);
                        while (blockpos1.func_177956_o() >= 0) {
                            BlockPos blockpos2 = blockpos1.func_177977_b();
                            if (this.field_85192_a.func_180495_p(blockpos1).func_177230_c() == portal) {
                                blockpos2 = blockpos1.func_177977_b();
                                while (this.field_85192_a.func_180495_p(blockpos2).func_177230_c() == portal) {
                                    blockpos1 = blockpos2;
                                    blockpos2 = blockpos2.func_177977_b();
                                }
                                double d1 = blockpos1.func_177951_i((Vec3i)blockpos3);
                                if (d0 < 0.0 || d1 < d0) {
                                    d0 = d1;
                                    blockpos = blockpos1;
                                }
                            }
                            blockpos1 = blockpos2;
                        }
                    }
                }
            }
            if (d0 >= 0.0) {
                if (flag) {
                    this.field_85191_c.put(l, (Object)new Teleporter.PortalPosition((Teleporter)this, blockpos, this.field_85192_a.func_82737_E()));
                }
                double d5 = (double)blockpos.func_177958_n() + 0.5;
                double d7 = (double)blockpos.func_177952_p() + 0.5;
                BlockPattern.PatternHelper blockpattern$patternhelper = portal.func_181089_f((World)this.field_85192_a, blockpos);
                boolean flag1 = blockpattern$patternhelper.func_177669_b().func_176746_e().func_176743_c() == EnumFacing.AxisDirection.NEGATIVE;
                double d2 = blockpattern$patternhelper.func_177669_b().func_176740_k() == EnumFacing.Axis.X ? (double)blockpattern$patternhelper.func_181117_a().func_177952_p() : (double)blockpattern$patternhelper.func_181117_a().func_177958_n();
                double d6 = (double)(blockpattern$patternhelper.func_181117_a().func_177956_o() + 1) - this.lastPortalVec.field_72448_b * (double)blockpattern$patternhelper.func_181119_e();
                if (flag1) {
                    d2 += 1.0;
                }
                if (blockpattern$patternhelper.func_177669_b().func_176740_k() == EnumFacing.Axis.X) {
                    d7 = d2 + (1.0 - this.lastPortalVec.field_72450_a) * (double)blockpattern$patternhelper.func_181118_d() * (double)blockpattern$patternhelper.func_177669_b().func_176746_e().func_176743_c().func_179524_a();
                } else {
                    d5 = d2 + (1.0 - this.lastPortalVec.field_72450_a) * (double)blockpattern$patternhelper.func_181118_d() * (double)blockpattern$patternhelper.func_177669_b().func_176746_e().func_176743_c().func_179524_a();
                }
                float f = 0.0f;
                float f1 = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                if (blockpattern$patternhelper.func_177669_b().func_176734_d() == this.teleportDirection) {
                    f = 1.0f;
                    f1 = 1.0f;
                } else if (blockpattern$patternhelper.func_177669_b().func_176734_d() == this.teleportDirection.func_176734_d()) {
                    f = -1.0f;
                    f1 = -1.0f;
                } else if (blockpattern$patternhelper.func_177669_b().func_176734_d() == this.teleportDirection.func_176746_e()) {
                    f2 = 1.0f;
                    f3 = -1.0f;
                } else {
                    f2 = -1.0f;
                    f3 = 1.0f;
                }
                double d3 = entityIn.field_70159_w;
                double d4 = entityIn.field_70179_y;
                entityIn.field_70159_w = d3 * (double)f + d4 * (double)f3;
                entityIn.field_70179_y = d3 * (double)f2 + d4 * (double)f1;
                entityIn.field_70177_z = rotationYaw - (float)(this.teleportDirection.func_176734_d().func_176736_b() * 90) + (float)(blockpattern$patternhelper.func_177669_b().func_176736_b() * 90);
                if (entityIn instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)entityIn).field_71135_a.func_147364_a(d5, d6, d7, entityIn.field_70177_z, entityIn.field_70125_A);
                } else {
                    entityIn.func_70012_b(d5, d6, d7, entityIn.field_70177_z, entityIn.field_70125_A);
                }
                return true;
            }
            return false;
        }
    }

    public static class WorldProviderMod
    extends WorldProvider {
        public void func_76572_b() {
            this.field_76578_c = new BiomeProviderCustom(this.field_76579_a.func_72905_C());
            this.field_76576_e = true;
        }

        public DimensionType func_186058_p() {
            return dtype;
        }

        @SideOnly(value=Side.CLIENT)
        public Vec3d func_76562_b(float par1, float par2) {
            return new Vec3d(0.0, 0.0, 0.0);
        }

        public IChunkGenerator func_186060_c() {
            return new ChunkProviderModded(this.field_76579_a, this.field_76579_a.func_72905_C() - (long)DIMID);
        }

        public boolean func_76569_d() {
            return true;
        }

        public boolean func_76567_e() {
            return false;
        }

        @SideOnly(value=Side.CLIENT)
        public boolean func_76568_b(int par1, int par2) {
            return true;
        }

        public WorldProvider.WorldSleepResult canSleepAt(EntityPlayer player, BlockPos pos) {
            return WorldProvider.WorldSleepResult.ALLOW;
        }

        public boolean func_177500_n() {
            return false;
        }

        public void func_186061_a(EntityPlayerMP entity) {
            int x = (int)entity.field_70165_t;
            int y = (int)entity.field_70163_u;
            int z = (int)entity.field_70161_v;
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("entity", entity);
            $_dependencies.put("x", x);
            $_dependencies.put("y", y);
            $_dependencies.put("z", z);
            $_dependencies.put("world", this.field_76579_a);
            ProcedureNotFallIntoTheVoid.executeProcedure($_dependencies);
        }
    }
}

