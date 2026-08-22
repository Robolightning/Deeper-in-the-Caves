package com.linfox.deeperinbedrock.procedure;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.block.BlockSculkBlock;
import com.linfox.deeperinbedrock.block.BlockSculkCrystal;
import com.linfox.deeperinbedrock.item.ItemEchoShard;
import com.linfox.deeperinbedrock.item.ItemEchoSword;
import com.linfox.deeperinbedrock.item.ItemSculkInfestedFlesh;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class ProcedureSculkZombieRandomItem
extends ElementsStackedDimensionsWardenMod.ModElement {
    public ProcedureSculkZombieRandomItem(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 118);
    }

    public static void executeProcedure(Map<String, Object> dependencies) {
        if (dependencies.get("entity") == null) {
            System.err.println("Failed to load dependency entity for procedure SculkZombieRandomItem!");
            return;
        }
        Entity entity = (Entity)dependencies.get("entity");
        if (Math.random() < 0.1) {
            if (entity instanceof EntityLivingBase) {
                ItemStack _setstack = new ItemStack(BlockSculkCrystal.block, 1);
                _setstack.func_190920_e(1);
                ((EntityLivingBase)entity).func_184611_a(EnumHand.MAIN_HAND, _setstack);
                if (entity instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)entity).field_71071_by.func_70296_d();
                }
            }
        } else if (Math.random() < 0.1) {
            if (entity instanceof EntityLivingBase) {
                ItemStack _setstack = new ItemStack(BlockSculkBlock.block, 1);
                _setstack.func_190920_e(1);
                ((EntityLivingBase)entity).func_184611_a(EnumHand.MAIN_HAND, _setstack);
                if (entity instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)entity).field_71071_by.func_70296_d();
                }
            }
        } else if (Math.random() < 0.1) {
            if (entity instanceof EntityLivingBase) {
                ItemStack _setstack = new ItemStack(ItemSculkInfestedFlesh.block, 1);
                _setstack.func_190920_e(1);
                ((EntityLivingBase)entity).func_184611_a(EnumHand.MAIN_HAND, _setstack);
                if (entity instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)entity).field_71071_by.func_70296_d();
                }
            }
        } else if (Math.random() < 0.1) {
            if (entity instanceof EntityLivingBase) {
                ItemStack _setstack = new ItemStack(ItemEchoShard.block, 1);
                _setstack.func_190920_e(1);
                ((EntityLivingBase)entity).func_184611_a(EnumHand.MAIN_HAND, _setstack);
                if (entity instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)entity).field_71071_by.func_70296_d();
                }
            }
        } else if (Math.random() < 0.1 && entity instanceof EntityLivingBase) {
            ItemStack _setstack = new ItemStack(ItemEchoSword.block, 1);
            _setstack.func_190920_e(1);
            ((EntityLivingBase)entity).func_184611_a(EnumHand.MAIN_HAND, _setstack);
            if (entity instanceof EntityPlayerMP) {
                ((EntityPlayerMP)entity).field_71071_by.func_70296_d();
            }
        }
    }
}

