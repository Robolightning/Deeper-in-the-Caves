package com.linfox.deeperinbedrock.entity;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.entity.EntitySculkZombie;
import com.linfox.deeperinbedrock.entity.EntityWarden;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsStackedDimensionsWardenMod.ModElement.Tag
public class EntitySculker
extends ElementsStackedDimensionsWardenMod.ModElement {
    public static final int ENTITYID = 5;
    public static final int ENTITYID_RANGED = 6;

    public EntitySculker(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 75);
    }

    @Override
    public void initElements() {
        this.elements.entities.add(() -> EntityEntryBuilder.create().entity(EntityCustom.class).id(new ResourceLocation("stacked_dimensions_warden", "sculker"), 5).name("sculker").tracker(64, 3, true).egg(-16777165, -10053121).build());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        Biome[] spawnBiomes = new Biome[]{(Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:sculk_crystal_cave"))};
        EntityRegistry.addSpawn(EntityCustom.class, (int)15, (int)1, (int)4, (EnumCreatureType)EnumCreatureType.MONSTER, (Biome[])spawnBiomes);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityCustom.class, renderManager -> new RenderLiving(renderManager, new Modelsculker(), 0.5f){

            protected ResourceLocation func_110775_a(Entity entity) {
                return new ResourceLocation("stacked_dimensions_warden:textures/great_hunger.png");
            }
        });
    }

    public static class Modelsculker
    extends ModelBase {
        private final ModelRenderer head;
        private final ModelRenderer leg1;
        private final ModelRenderer leg2;
        private final ModelRenderer leg3;
        private final ModelRenderer leg4;

        public Modelsculker() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            this.head = new ModelRenderer((ModelBase)this);
            this.head.func_78793_a(0.5f, 18.5f, 0.5f);
            this.setRotationAngle(this.head, 0.0f, 3.1416f, 0.0f);
            this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -5.0f, -9.5f, -5.5f, 10, 9, 15, 0.0f, false));
            this.leg1 = new ModelRenderer((ModelBase)this);
            this.leg1.func_78793_a(4.0f, 18.0f, -3.0f);
            this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 0, -1.0f, 0.0f, -1.0f, 3, 6, 3, 0.0f, false));
            this.leg2 = new ModelRenderer((ModelBase)this);
            this.leg2.func_78793_a(-4.0f, 18.0f, -2.0f);
            this.leg2.field_78804_l.add(new ModelBox(this.leg2, 0, 0, -1.0f, 0.0f, -2.0f, 3, 6, 3, 0.0f, false));
            this.leg3 = new ModelRenderer((ModelBase)this);
            this.leg3.func_78793_a(-3.0f, 18.0f, 4.0f);
            this.leg3.field_78804_l.add(new ModelBox(this.leg3, 0, 0, -2.0f, 0.0f, -2.0f, 3, 6, 3, 0.0f, false));
            this.leg4 = new ModelRenderer((ModelBase)this);
            this.leg4.func_78793_a(4.0f, 18.0f, 3.0f);
            this.leg4.field_78804_l.add(new ModelBox(this.leg4, 0, 0, -1.0f, 0.0f, -1.0f, 3, 6, 3, 0.0f, false));
        }

        public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
            this.head.func_78785_a(f5);
            this.leg1.func_78785_a(f5);
            this.leg2.func_78785_a(f5);
            this.leg3.func_78785_a(f5);
            this.leg4.func_78785_a(f5);
        }

        public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
            modelRenderer.field_78795_f = x;
            modelRenderer.field_78796_g = y;
            modelRenderer.field_78808_h = z;
        }

        public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
            super.func_78087_a(f, f1, f2, f3, f4, f5, e);
            this.leg1.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * -1.0f * f1;
            this.leg4.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * 1.0f * f1;
            this.leg2.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * 1.0f * f1;
            this.leg3.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * -1.0f * f1;
        }
    }

    public static class EntityCustom
    extends EntityMob {
        public EntityCustom(World world) {
            super(world);
            this.func_70105_a(0.6f, 0.7f);
            this.field_70728_aV = 5;
            this.field_70178_ae = false;
            this.func_94061_f(false);
        }

        protected void func_184651_r() {
            super.func_184651_r();
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.2, false));
            this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
            this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8));
            this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
            this.field_70715_bh.func_75776_a(5, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityPlayer.class, false, false));
            this.field_70715_bh.func_75776_a(6, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntitySculkZombie.EntityCustom.class, false, false));
            this.field_70715_bh.func_75776_a(7, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityZombie.class, false, false));
            this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityWarden.EntityCustom.class, 12.0f, 1.0, 1.2));
            this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityCustom.class, 6.0f));
        }

        public EnumCreatureAttribute func_70668_bt() {
            return EnumCreatureAttribute.UNDEAD;
        }

        protected Item func_146068_u() {
            return null;
        }

        public SoundEvent func_184639_G() {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("entity.silverfish.ambient"));
        }

        public SoundEvent func_184601_bQ(DamageSource ds) {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("entity.endermite.hurt"));
        }

        public SoundEvent func_184615_bR() {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("block.glass.break"));
        }

        protected float func_70599_aP() {
            return 1.0f;
        }

        protected void func_110147_ax() {
            super.func_110147_ax();
            if (this.func_110148_a(SharedMonsterAttributes.field_188791_g) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(2.0);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111263_d) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111267_a) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(25.0);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111264_e) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(4.0);
            }
        }
    }
}

