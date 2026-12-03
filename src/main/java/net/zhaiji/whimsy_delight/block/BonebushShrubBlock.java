package net.zhaiji.whimsy_delight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * 筒骨灌木：树苗长成后的常态形态（大概率）。整格大小的矮灌木，模型见
 * models/block/bonebush_shrub.json（透明区域较多，故关闭遮挡剔除）。
 * 穿行时会像甜浆果丛一样被减速，但不造成伤害。
 */
public class BonebushShrubBlock extends Block {
    private static final VoxelShape SHAPE = box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);
    /** 与甜浆果丛一致的移动速度倍率。 */
    private static final Vec3 STUCK_SPEED = new Vec3(0.8D, 0.75D, 0.8D);

    public BonebushShrubBlock() {
        super(
            Properties.of()
                .mapColor(MapColor.PLANT)
                .strength(0.4F)
                .noCollission()
                .sound(SoundType.GRASS)
                .noOcclusion()
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    public void entityInside(BlockState pState, Level pLevel, BlockPos pPos, Entity pEntity) {
        // 与甜浆果丛同样的减速；狐狸和蜜蜂不受影响，且不造成任何伤害
        if (pEntity instanceof LivingEntity
            && pEntity.getType() != EntityType.FOX
            && pEntity.getType() != EntityType.BEE) {
            pEntity.makeStuckInBlock(pState, STUCK_SPEED);
        }
    }
}
