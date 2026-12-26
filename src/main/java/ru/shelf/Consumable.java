package ru.shelf;

import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

final class Consumable extends Item {
    private final boolean drink;
    Consumable(boolean drink) {
        super(drink ? new Properties().stacksTo(1) : new Properties().durability(30).setNoRepair());
        this.drink=drink;
    }
    @Override public InteractionResultHolder<ItemStack> use(Level world, Player player,InteractionHand hand) {
        return ItemUtils.startUsingInstantly(world,player,hand);
    }
    @Override public UseAnim getUseAnimation(ItemStack stack) {
        return drink?UseAnim.DRINK:UseAnim.TOOT_HORN;
    }
    @Override public int getUseDuration(ItemStack stack,LivingEntity entity) {
        return drink?32:20;
    }
    @Override public ItemStack finishUsingItem(ItemStack stack,Level world,LivingEntity user) {
        if(!(world instanceof ServerLevel server)) return stack;
        if(drink) {
            user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,600,0));
            user.addEffect(new MobEffectInstance(MobEffects.JUMP,600,0));
        } else {
            user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,400,0));
            var point=user.getEyePosition().add(user.getLookAngle().scale(0.65));
            server.sendParticles(ParticleTypes.CLOUD,point.x,point.y-0.1,point.z,4,0.07,0.04,0.07,0.015);
        }
        if(user instanceof Player player && player.getAbilities().instabuild) return stack;
        if(drink) return new ItemStack(Items.GLASS_BOTTLE);
        // Separate one device from a stack saved by a previous version.
        if(stack.getCount()>1 && user instanceof Player player) {
            var extras=stack.split(stack.getCount()-1);
            while(!extras.isEmpty()) player.getInventory().placeItemBackInInventory(extras.split(1));
        }
        int used=stack.getDamageValue()+1;
        if(used>=stack.getMaxDamage()) return ItemStack.EMPTY;
        stack.setDamageValue(used);
        return stack;
    }
    @Override public void appendHoverText(ItemStack stack,TooltipContext ctx,List<Component> lines,TooltipFlag flags) {
        lines.add(Component.translatable(getDescriptionId()+".hint"));
        if(!drink) lines.add(Component.translatable("shelfdecor.puffs",
            stack.getMaxDamage()-stack.getDamageValue(),stack.getMaxDamage()));
    }
}
