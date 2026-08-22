package com.linfox.deeperinbedrock;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public interface IProxyStackedDimensionsWardenMod {
    public void preInit(FMLPreInitializationEvent var1);

    public void init(FMLInitializationEvent var1);

    public void postInit(FMLPostInitializationEvent var1);

    public void serverLoad(FMLServerStartingEvent var1);
}

