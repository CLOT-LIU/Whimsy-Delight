package net.zhaiji.whimsy_delight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.zhaiji.whimsy_delight.init.WDItems;

/**
 * 玫鲑作物：7 个生长阶段（age 0~6），使用静态交叉模型（rose_salmon_stage_1~7）。
 * 模型高度逐阶段增长，碰撞箱按对应阶段高度截取。
 */
public class RoseSalmonCropBlock extends CropBlock {
    public static final int MAX_AGE = 6;
    // 1.20.1 原版没有 AGE_6，这里自定义 0~6 的属性
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);

    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 11.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 13.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D),
        Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D)
    };

    public RoseSalmonCropBlock() {
        super(
            Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollission()
                .randomTicks()
                .instabreak()
                .sound(SoundType.CROP)
                .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE_BY_AGE[this.getAge(pState)];
    }

    @Override
    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    // 骨粉每次只推进 1 个阶段，保证每个阶段形态都能看到
    @Override
    protected int getBonemealAgeIncrease(Level pLevel) {
        return 1;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return WDItems.ROSE_SALMON_ROE.get();
    }

    /**
     * 剪刀收获：阶段 6（age 5）剪下玫鲑，阶段 7（age 6）剪下玫鲑子房，
     * 两种情况下作物都回退到阶段 5（age 4），可再次长回来后反复收获。
     */
    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer,
                                 InteractionHand pHand, BlockHitResult pHit) {
        int age = this.getAge(pState);
        ItemStack held = pPlayer.getItemInHand(pHand);
        if (age >= 5 && held.is(Items.SHEARS)) {
            if (!pLevel.isClientSide) {
                boolean mature = age == MAX_AGE;
                int count = mature
                    ? 6 + pLevel.random.nextInt(3)   // 阶段7：6~8 个玫鲑子房
                    : 4 + pLevel.random.nextInt(3);  // 阶段6：4~6 个玫鲑
                ItemStack output = new ItemStack(
                    mature ? WDItems.ROSE_SALMON_OVARY.get() : WDItems.ROSE_SALMON.get(),
                    count
                );
                popResource(pLevel, pPos, output);
                pLevel.setBlock(pPos, pState.setValue(AGE, 4), 2);
                if (!pPlayer.getAbilities().instabuild) {
                    held.hurtAndBreak(1, pPlayer, p -> p.broadcastBreakEvent(pHand));
                }
            }
            return InteractionResult.sidedSuccess(pLevel.isClientSide);
        }
        return super.use(pState, pLevel, pPos, pPlayer, pHand, pHit);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(AGE);
    }
}
