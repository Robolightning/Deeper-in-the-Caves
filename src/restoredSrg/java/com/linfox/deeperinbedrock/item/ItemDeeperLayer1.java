package com.linfox.deeperinbedrock.item;

import com.linfox.deeperinbedrock.creativetab.TabDeeperInBedrockCreativeTab;
import com.linfox.deeperinbedrock.world.WorldDeeperLayer1;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ItemDeeperLayer1
extends Item {
    @GameRegistry.ObjectHolder(value="stacked_dimensions_warden:deeper_dark")
    public static final Item block = null;

    public ItemDeeperLayer1() {
        this.field_77777_bU = 1;
        this.func_77656_e(64);
        this.func_77637_a(TabDeeperInBedrockCreativeTab.tab);
    }

    public EnumActionResult func_180614_a(EntityPlayer entity, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack itemstack;
        if (!entity.func_175151_a(pos = pos.func_177972_a(facing), facing, itemstack = entity.func_184586_b(hand))) {
            return EnumActionResult.FAIL;
        }
        if (world.func_175623_d(pos)) {
            WorldDeeperLayer1.portal.portalSpawn(world, pos);
        }
        itemstack.func_77972_a(1, (EntityLivingBase)entity);
        return EnumActionResult.SUCCESS;
    }
}

