package ru.shelf;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.*;

class Ornament extends Block {
    private final VoxelShape north,east;

    Ornament(SoundType sound,double[]... pieces) {
        super(Properties.of().noOcclusion().strength(0.35f).sound(sound));
        registerDefaultState(defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING,Direction.NORTH));
        VoxelShape n=Shapes.empty(),e=Shapes.empty();
        for(double[] b:pieces) {
            n=Shapes.or(n,box(b[0],b[1],b[2],b[3],b[4],b[5]));
            e=Shapes.or(e,box(16-b[5],b[1],b[0],16-b[2],b[4],b[3]));
        }
        north=n;
        east=e;
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder) {
        builder.add(BlockStateProperties.HORIZONTAL_FACING);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING,context.getHorizontalDirection().getOpposite());
    }
    @Override protected VoxelShape getShape(BlockState state,BlockGetter world,BlockPos pos,CollisionContext ctx) {
        return state.getValue(BlockStateProperties.HORIZONTAL_FACING).getAxis()==Direction.Axis.Z ? north : east;
    }
    @Override protected BlockState rotate(BlockState state,Rotation rotation) {
        return state.setValue(BlockStateProperties.HORIZONTAL_FACING,rotation.rotate(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }
    @Override protected BlockState mirror(BlockState state,Mirror mirror) {
        return rotate(state,mirror.getRotation(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }
}
