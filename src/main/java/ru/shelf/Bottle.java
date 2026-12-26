package ru.shelf;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

final class Bottle extends Ornament {
    static final IntegerProperty LEFT=IntegerProperty.create("sips",1,5);
    Bottle() {
        super(SoundType.GLASS,new double[]{5,0,6,11,8,10},new double[]{6.5,8,6.5,9.5,12,9.5});
        registerDefaultState(defaultBlockState().setValue(LEFT,5));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> b) {
        super.createBlockStateDefinition(b);
        b.add(LEFT);
    }
    @Override protected InteractionResult useWithoutItem(BlockState s,Level level,BlockPos pos,Player player,BlockHitResult hit) {
        if(!player.getMainHandItem().isEmpty() || player.isSpectator() || !player.mayBuild()
                || !level.mayInteract(player,pos)) return InteractionResult.PASS;
        if(!level.isClientSide && level.removeBlock(pos,false)) {
            var stack=new ItemStack(this);
            Drink.setLeft(stack,s.getValue(LEFT));
            player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND,stack);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
