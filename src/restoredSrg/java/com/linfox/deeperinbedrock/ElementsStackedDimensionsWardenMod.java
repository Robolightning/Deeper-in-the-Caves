package com.linfox.deeperinbedrock;

import com.linfox.deeperinbedrock.StackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.StackedDimensionsWardenModVariables;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.IFuelHandler;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.relauncher.Side;

public class ElementsStackedDimensionsWardenMod
implements IFuelHandler,
IWorldGenerator {
    public final List<ModElement> elements = new ArrayList<ModElement>();
    public final List<Supplier<Block>> blocks = new ArrayList<Supplier<Block>>();
    public final List<Supplier<Item>> items = new ArrayList<Supplier<Item>>();
    public final List<Supplier<Biome>> biomes = new ArrayList<Supplier<Biome>>();
    public final List<Supplier<EntityEntry>> entities = new ArrayList<Supplier<EntityEntry>>();
    public final List<Supplier<Potion>> potions = new ArrayList<Supplier<Potion>>();
    public static Map<ResourceLocation, SoundEvent> sounds = new HashMap<ResourceLocation, SoundEvent>();
    private int messageID = 0;

    public ElementsStackedDimensionsWardenMod() {
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.warden.hurt"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.warden.hurt")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.sculk_zombie.idle"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.sculk_zombie.idle")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.sculk_zombie.hurt"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.sculk_zombie.hurt")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "music_disc.warden_apparition"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "music_disc.warden_apparition")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "block.sculk_sensor"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "block.sculk_sensor")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "block.sculk_sensor.stop"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "block.sculk_sensor.stop")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "block.sculk_trap"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "block.sculk_trap")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.warden.heart_beat"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.warden.heart_beat")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.warden.idle"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.warden.idle")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "entity.warden.breath"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "entity.warden.breath")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "disc5.yeahhhhhhh"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "disc5.yeahhhhhhh")));
        sounds.put(new ResourceLocation("stacked_dimensions_warden", "music.deep_dark"), new SoundEvent(new ResourceLocation("stacked_dimensions_warden", "music.deep_dark")));
    }

    public void preInit(FMLPreInitializationEvent event) {
        try {
            for (ASMDataTable.ASMData asmData : event.getAsmData().getAll(ModElement.Tag.class.getName())) {
                Class<?> clazz = Class.forName(asmData.getClassName());
                if (clazz.getSuperclass() != ModElement.class) continue;
                this.elements.add((ModElement)clazz.getConstructor(this.getClass()).newInstance(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Collections.sort(this.elements);
        this.elements.forEach(ModElement::initElements);
        this.addNetworkMessage(StackedDimensionsWardenModVariables.WorldSavedDataSyncMessageHandler.class, StackedDimensionsWardenModVariables.WorldSavedDataSyncMessage.class, Side.SERVER, Side.CLIENT);
    }

    public void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        for (Map.Entry<ResourceLocation, SoundEvent> sound : sounds.entrySet()) {
            event.getRegistry().register(sound.getValue().setRegistryName(sound.getKey()));
        }
    }

    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator cg, IChunkProvider cp) {
        this.elements.forEach(element -> element.generateWorld(random, chunkX * 16, chunkZ * 16, world, world.field_73011_w.getDimension(), cg, cp));
    }

    public int getBurnTime(ItemStack fuel) {
        for (ModElement element : this.elements) {
            int ret = element.addFuel(fuel);
            if (ret == 0) continue;
            return ret;
        }
        return 0;
    }

    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.player.field_70170_p.field_72995_K) {
            StackedDimensionsWardenModVariables.MapVariables mapdata = StackedDimensionsWardenModVariables.MapVariables.get(event.player.field_70170_p);
            StackedDimensionsWardenModVariables.WorldVariables worlddata = StackedDimensionsWardenModVariables.WorldVariables.get(event.player.field_70170_p);
            if (mapdata != null) {
                StackedDimensionsWardenMod.PACKET_HANDLER.sendTo((IMessage)new StackedDimensionsWardenModVariables.WorldSavedDataSyncMessage(0, mapdata), (EntityPlayerMP)event.player);
            }
            if (worlddata != null) {
                StackedDimensionsWardenMod.PACKET_HANDLER.sendTo((IMessage)new StackedDimensionsWardenModVariables.WorldSavedDataSyncMessage(1, worlddata), (EntityPlayerMP)event.player);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        StackedDimensionsWardenModVariables.WorldVariables worlddata;
        if (!event.player.field_70170_p.field_72995_K && (worlddata = StackedDimensionsWardenModVariables.WorldVariables.get(event.player.field_70170_p)) != null) {
            StackedDimensionsWardenMod.PACKET_HANDLER.sendTo((IMessage)new StackedDimensionsWardenModVariables.WorldSavedDataSyncMessage(1, worlddata), (EntityPlayerMP)event.player);
        }
    }

    public <T extends IMessage, V extends IMessage> void addNetworkMessage(Class<? extends IMessageHandler<T, V>> handler, Class<T> messageClass, Side ... sides) {
        for (Side side : sides) {
            StackedDimensionsWardenMod.PACKET_HANDLER.registerMessage(handler, messageClass, this.messageID, side);
        }
        ++this.messageID;
    }

    public List<ModElement> getElements() {
        return this.elements;
    }

    public List<Supplier<Block>> getBlocks() {
        return this.blocks;
    }

    public List<Supplier<Item>> getItems() {
        return this.items;
    }

    public List<Supplier<Biome>> getBiomes() {
        return this.biomes;
    }

    public List<Supplier<EntityEntry>> getEntities() {
        return this.entities;
    }

    public List<Supplier<Potion>> getPotions() {
        return this.potions;
    }

    public static class ModElement
    implements Comparable<ModElement> {
        protected final ElementsStackedDimensionsWardenMod elements;
        protected final int sortid;

        public ModElement(ElementsStackedDimensionsWardenMod elements, int sortid) {
            this.elements = elements;
            this.sortid = sortid;
        }

        public void initElements() {
        }

        public void init(FMLInitializationEvent event) {
        }

        public void preInit(FMLPreInitializationEvent event) {
        }

        public void generateWorld(Random random, int posX, int posZ, World world, int dimID, IChunkGenerator cg, IChunkProvider cp) {
        }

        public void serverLoad(FMLServerStartingEvent event) {
        }

        public void registerModels(ModelRegistryEvent event) {
        }

        public int addFuel(ItemStack fuel) {
            return 0;
        }

        @Override
        public int compareTo(ModElement other) {
            return this.sortid - other.sortid;
        }

        @Retention(value=RetentionPolicy.RUNTIME)
        public static @interface Tag {
        }
    }

    public static class GuiHandler
    implements IGuiHandler {
        public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
            return null;
        }

        public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
            return null;
        }
    }
}

