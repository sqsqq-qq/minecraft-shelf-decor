package ru.shelf;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.neoforged.neoforge.registries.*;

final class Drinks extends MobEffect {
    static final DeferredRegister<MobEffect> TYPES=DeferredRegister.create(Registries.MOB_EFFECT,"shelfdecor");
    static final DeferredHolder<MobEffect,MobEffect> STAG=TYPES.register("stag",()->new Drinks(MobEffectCategory.BENEFICIAL,0x55ab77)
        .addAttributeModifier(Attributes.MOVEMENT_SPEED,ResourceLocation.fromNamespaceAndPath("shelfdecor","stride"),
            0.20,AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
        .addAttributeModifier(Attributes.JUMP_STRENGTH,ResourceLocation.fromNamespaceAndPath("shelfdecor","leap"),
            0.1,AttributeModifier.Operation.ADD_VALUE));
    static final DeferredHolder<MobEffect,Drinks> TIPSY=TYPES.register("tipsy",()->new Drinks(MobEffectCategory.HARMFUL,0xd78b40));
    private Drinks(MobEffectCategory category,int color) { super(category,color); }
}
