package com.linfox.deeperinbedrock.entity;

import com.linfox.deeperinbedrock.ElementsStackedDimensionsWardenMod;
import com.linfox.deeperinbedrock.procedure.ProcedureWardenEntityDies;
import com.linfox.deeperinbedrock.procedure.ProcedureWardenEntityIsHurt;
import java.util.HashMap;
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
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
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
public class EntityWarden
extends ElementsStackedDimensionsWardenMod.ModElement {
    public static final int ENTITYID = 3;
    public static final int ENTITYID_RANGED = 4;

    public EntityWarden(ElementsStackedDimensionsWardenMod instance) {
        super(instance, 74);
    }

    @Override
    public void initElements() {
        this.elements.entities.add(() -> EntityEntryBuilder.create().entity(EntityCustom.class).id(new ResourceLocation("stacked_dimensions_warden", "warden"), 3).name("warden").tracker(64, 3, true).egg(-16764058, -3355648).build());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        Biome[] spawnBiomes = new Biome[]{(Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:deeper_dark")), (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:deepslate_barren"))};
        EntityRegistry.addSpawn(EntityCustom.class, (int)5, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.MONSTER, (Biome[])spawnBiomes);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityCustom.class, renderManager -> new RenderLiving(renderManager, new Modelwardenold(), 0.5f){

            protected ResourceLocation func_110775_a(Entity entity) {
                return new ResourceLocation("stacked_dimensions_warden:textures/warden2.png");
            }
        });
    }

    public static class Modelwardenold
    extends ModelBase {
        private final ModelRenderer head;
        private final ModelRenderer left_tendril;
        private final ModelRenderer right_tendril;
        private final ModelRenderer torso;
        private final ModelRenderer left_arm;
        private final ModelRenderer right_arm;
        private final ModelRenderer left_leg;
        private final ModelRenderer right_leg;

        public Modelwardenold() {
            this.field_78090_t = 128;
            this.field_78089_u = 128;
            this.head = new ModelRenderer((ModelBase)this);
            this.head.func_78793_a(0.0f, -10.0f, -1.0f);
            this.head.field_78804_l.add(new ModelBox(this.head, 0, 33, -8.0f, -16.0f, -5.0f, 16, 16, 10, 0.0f, false));
            this.left_tendril = new ModelRenderer((ModelBase)this);
            this.left_tendril.func_78793_a(8.0f, -12.0f, 1.0f);
            this.head.func_78792_a(this.left_tendril);
            this.left_tendril.field_78804_l.add(new ModelBox(this.left_tendril, 78, 56, 0.0f, -7.0f, 0.0f, 10, 11, 0, 0.0f, false));
            this.right_tendril = new ModelRenderer((ModelBase)this);
            this.right_tendril.func_78793_a(-8.0f, -12.0f, 1.0f);
            this.head.func_78792_a(this.right_tendril);
            this.right_tendril.field_78804_l.add(new ModelBox(this.right_tendril, 78, 78, -10.0f, -6.0f, 0.0f, 10, 10, 0, 0.0f, false));
            this.torso = new ModelRenderer((ModelBase)this);
            this.torso.func_78793_a(0.0f, 3.0f, -1.0f);
            this.torso.field_78804_l.add(new ModelBox(this.torso, 0, 0, -9.0f, -13.0f, -4.0f, 18, 21, 11, 0.0f, false));
            this.left_arm = new ModelRenderer((ModelBase)this);
            this.left_arm.func_78793_a(13.0f, -10.0f, 0.0f);
            this.left_arm.field_78804_l.add(new ModelBox(this.left_arm, 45, 52, -4.0f, 0.0f, -4.0f, 8, 28, 8, 0.0f, false));
            this.right_arm = new ModelRenderer((ModelBase)this);
            this.right_arm.func_78793_a(-13.0f, -10.0f, 0.0f);
            this.right_arm.field_78804_l.add(new ModelBox(this.right_arm, 59, 0, -4.0f, 0.0f, -4.0f, 8, 28, 8, 0.0f, false));
            this.left_leg = new ModelRenderer((ModelBase)this);
            this.left_leg.func_78793_a(6.0f, 11.0f, -1.0f);
            this.left_leg.field_78804_l.add(new ModelBox(this.left_leg, 0, 60, -2.9f, 0.0f, -3.0f, 6, 13, 6, 0.0f, false));
            this.right_leg = new ModelRenderer((ModelBase)this);
            this.right_leg.func_78793_a(-6.0f, 11.0f, -1.0f);
            this.right_leg.field_78804_l.add(new ModelBox(this.right_leg, 70, 37, -3.1f, 0.0f, -3.0f, 6, 13, 6, 0.0f, false));
        }

        public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
            this.head.func_78785_a(f5);
            this.torso.func_78785_a(f5);
            this.left_arm.func_78785_a(f5);
            this.right_arm.func_78785_a(f5);
            this.left_leg.func_78785_a(f5);
            this.right_leg.func_78785_a(f5);
        }

        public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
            modelRenderer.field_78795_f = x;
            modelRenderer.field_78796_g = y;
            modelRenderer.field_78808_h = z;
        }

        public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
            super.func_78087_a(f, f1, f2, f3, f4, f5, e);
            this.head.field_78796_g = f3 / 57.295776f;
            this.head.field_78795_f = f4 / 57.295776f;
            this.right_arm.field_78795_f = MathHelper.func_76134_b((float)(f * 0.6662f + (float)Math.PI)) * f1;
            this.left_leg.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * -1.0f * f1;
            this.left_arm.field_78795_f = MathHelper.func_76134_b((float)(f * 0.6662f)) * f1;
            this.right_leg.field_78795_f = MathHelper.func_76134_b((float)(f * 1.0f)) * 1.0f * f1;
        }
    }

    public static class EntityCustom
    extends EntityMob {
        public EntityCustom(World world) {
            super(world);
            this.func_70105_a(0.6f, 1.8f);
            this.field_70728_aV = 40;
            this.field_70178_ae = false;
            this.func_94061_f(false);
        }

        protected void func_184651_r() {
            super.func_184651_r();
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.2, false));
            this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
            this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8));
            this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
            this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
            this.field_70715_bh.func_75776_a(6, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityPlayer.class, false, false));
            this.field_70715_bh.func_75776_a(7, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityAnimal.class, false, false));
            this.field_70715_bh.func_75776_a(8, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityIronGolem.class, false, false));
        }

        public EnumCreatureAttribute func_70668_bt() {
            return EnumCreatureAttribute.UNDEAD;
        }

        protected Item func_146068_u() {
            return null;
        }

        public SoundEvent func_184639_G() {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:entity.warden.idle"));
        }

        public SoundEvent func_184601_bQ(DamageSource ds) {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:entity.warden.hurt"));
        }

        public SoundEvent func_184615_bR() {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("stacked_dimensions_warden:entity.warden.hurt"));
        }

        protected float func_70599_aP() {
            return 1.0f;
        }

        public boolean func_70097_a(DamageSource source, float amount) {
            int x = (int)this.field_70165_t;
            int y = (int)this.field_70163_u;
            int z = (int)this.field_70161_v;
            EntityCustom entity = this;
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("entity", (Object)entity);
            ProcedureWardenEntityIsHurt.executeProcedure($_dependencies);
            return super.func_70097_a(source, amount);
        }

        public void func_70645_a(DamageSource source) {
            super.func_70645_a(source);
            int x = (int)this.field_70165_t;
            int y = (int)this.field_70163_u;
            int z = (int)this.field_70161_v;
            EntityCustom entity = this;
            HashMap<String, Object> $_dependencies = new HashMap<String, Object>();
            $_dependencies.put("x", x);
            $_dependencies.put("y", y);
            $_dependencies.put("z", z);
            $_dependencies.put("world", this.field_70170_p);
            ProcedureWardenEntityDies.executeProcedure($_dependencies);
        }

        protected void func_110147_ax() {
            super.func_110147_ax();
            if (this.func_110148_a(SharedMonsterAttributes.field_188791_g) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(3.0);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111263_d) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.2);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111267_a) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(250.0);
            }
            if (this.func_110148_a(SharedMonsterAttributes.field_111264_e) != null) {
                this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(16.0);
            }
        }
    }
}

