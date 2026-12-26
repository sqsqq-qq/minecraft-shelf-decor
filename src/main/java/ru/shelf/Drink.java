package ru.shelf;

import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

final class Drink extends BlockItem {
    Drink(Bottle block) { super(block,new Item.Properties().stacksTo(1)); }
    static int left(ItemStack stack) {
        Integer left=stack.getOrDefault(DataComponents.BLOCK_STATE,BlockItemStateProperties.EMPTY).get(Bottle.LEFT);
        return left==null?5:left;
    }
    static void setLeft(ItemStack stack,int left) {
        stack.set(DataComponents.BLOCK_STATE,BlockItemStateProperties.EMPTY.with(Bottle.LEFT,left));
    }
    @Override public InteractionResult useOn(UseOnContext ctx) {
        return ctx.isSecondaryUseActive()?super.useOn(ctx):InteractionResult.PASS;
    }
    @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand) {
        if(player.isShiftKeyDown()) return InteractionResultHolder.pass(player.getItemInHand(hand));
        if(!level.isClientSide && left(player.getItemInHand(hand))==5)
            level.playSound(null,player.blockPosition(),SoundEvents.BOTTLE_EMPTY,SoundSource.PLAYERS,0.4f,1.35f);
        return ItemUtils.startUsingInstantly(level,player,hand);
    }
    @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; }
    @Override public int getUseDuration(ItemStack stack,LivingEntity entity) { return 32; }
    @Override public ItemStack finishUsingItem(ItemStack stack,Level level,LivingEntity user) {
        if(level.isClientSide) return stack;
        user.addEffect(new MobEffectInstance(Drinks.STAG,1200,0,false,false,true));
        user.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,1200,0,false,false,false));
        user.addEffect(new MobEffectInstance(Drinks.TIPSY,400,0,false,false,true));
        if(user instanceof Player p && p.getAbilities().instabuild) return stack;
        int remaining=left(stack)-1;
        if(remaining==0) return new ItemStack(Items.GLASS_BOTTLE);
        setLeft(stack,remaining);
        return stack;
    }
    @Override public void appendHoverText(ItemStack s,TooltipContext ctx,List<Component> lines,TooltipFlag flags) {
        super.appendHoverText(s,ctx,lines,flags);
        lines.add(Component.translatable("shelfdecor.sips",left(s)));
        lines.add(Component.translatable("shelfdecor.controls"));
    }
}
