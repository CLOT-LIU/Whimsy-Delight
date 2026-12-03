package net.zhaiji.whimsy_delight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * 小筒骨：破坏筒骨灌木掉落的小截骨块，可再次放置装饰。
 * 模型为 6×8×6 的短柱，故碰撞箱只占下半部分。
 */
public class BonebushSmallBoneBlock extends Block {
    private static final VoxelShape SHAPE = box(5.0D, 0.0D, 5.0D, 11.0D, 8.0D, 11.0D);

    public BonebushSmallBoneBlock() {
        super(
            Properties.of()
                .mapColor(MapColor.QUARTZ)
                .strength(0.5F)
                .sound(SoundType.BONE_BLOCK)
                .noOcclusion()
        );
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }
}
