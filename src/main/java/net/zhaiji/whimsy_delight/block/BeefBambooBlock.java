package net.zhaiji.whimsy_delight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BambooLeaves;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import javax.annotation.Nullable;

/**
 * 肥牛竹：原版 BambooStalkBlock 的子类。
 * <p>
 * 原版实现里大量硬编码 {@code Blocks.BAMBOO} / {@code Blocks.BAMBOO_SAPLING}：
 * 放置时会直接变成原版竹笋，生长、高度统计、叶片更新也只认原版竹子，
 * 因此这里把所有相关判定改成按本方块自身（{@code this}）来判断。
 */
public class BeefBambooBlock extends BambooStalkBlock {
    /**
     * 是否为刚种下、尚未长高的竹笋形态。
     * 原版没有这个属性，age=0 既代表竹笋也代表底部节，无法区分，
     * 所以单独加一个属性，只有 true 时才渲染十字竹笋模型。
     */
    public static final BooleanProperty SHOOT = BooleanProperty.create("shoot");

    /**
     * 整根竹子在方块内的水平偏移档位（0~3）。
     * 放置时随机确定一次，之后向上生长的每一节都继承同一个值，
     * 保证整根竹子位置一致，竹笋在哪竹竿就从哪长上去。
     */
    public static final IntegerProperty OFFSET = IntegerProperty.create("offset", 0, 3);

    public BeefBambooBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(SHOOT, false).setValue(OFFSET, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(SHOOT, OFFSET);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        if (!context.getLevel().getFluidState(context.getClickedPos()).isEmpty()) {
            return null;
        }
        BlockState below = context.getLevel().getBlockState(context.getClickedPos().below());
        if (!below.is(BlockTags.BAMBOO_PLANTABLE_ON) && !below.is(this)) {
            return null;
        }
        int age = below.is(this) && below.getValue(AGE) > 0 ? 1 : 0;
        int offset = below.is(this) ? below.getValue(OFFSET) : offsetFromPos(context.getClickedPos());
        return defaultBlockState()
            .setValue(AGE, age)
            .setValue(SHOOT, !below.is(this))
            .setValue(OFFSET, offset);
    }

    /**
     * 由方块坐标直接派生偏移档位，等价于"放下就随机"。
     * 必须是位置的确定性函数：客户端预测和服务端算出的值一致，
     * 否则会先按默认档渲染再跳到随机档，看起来就是放下后忽然挪一下。
     */
    private static int offsetFromPos(BlockPos pos) {
        long seed = Mth.getSeed(pos.getX(), pos.getY(), pos.getZ());
        return (int) Math.floorMod(seed, 4L);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        return below.is(BlockTags.BAMBOO_PLANTABLE_ON) || below.is(this);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!state.canSurvive(level, pos)) {
            level.scheduleTick(pos, this, 1);
        }
        if (direction == Direction.UP && neighborState.is(this) && neighborState.getValue(AGE) > state.getValue(AGE)) {
            level.setBlock(pos, state.cycle(AGE), 2);
        }
        // 下方接上了自己的竹竿，说明已经从竹笋变成竹丛的一部分，切回竹竿外观
        if (direction == Direction.DOWN && neighborState.is(this) && state.getValue(SHOOT)) {
            level.setBlock(pos, state.setValue(SHOOT, false), 2);
        }
        return state;
    }

    @Override
    protected void growBamboo(BlockState state, Level level, BlockPos pos, RandomSource random, int age) {
        // 竹笋开始长高后，自身切换成竹竿外观，避免整列都是竹笋模型
        if (state.getValue(SHOOT)) {
            state = state.setValue(SHOOT, false);
            level.setBlock(pos, state, 3);
        }
        BlockState below = level.getBlockState(pos.below());
        BlockPos below2Pos = pos.below(2);
        BlockState below2 = level.getBlockState(below2Pos);
        BambooLeaves leaves = BambooLeaves.NONE;
        if (age >= 1) {
            if (below.is(this) && below.getValue(LEAVES) != BambooLeaves.NONE) {
                leaves = BambooLeaves.LARGE;
                if (below2.is(this)) {
                    level.setBlock(pos.below(), below.setValue(LEAVES, BambooLeaves.SMALL), 3);
                    level.setBlock(below2Pos, below2.setValue(LEAVES, BambooLeaves.NONE), 3);
                }
            } else {
                leaves = BambooLeaves.SMALL;
            }
        }
        int i = state.getValue(AGE) != 1 && !below2.is(this) ? 0 : 1;
        int j = (age < 11 || !(random.nextFloat() < 0.25F)) && age != 15 ? 0 : 1;
        level.setBlock(pos.above(), defaultBlockState()
            .setValue(AGE, i)
            .setValue(LEAVES, leaves)
            .setValue(STAGE, j)
            .setValue(SHOOT, false)
            .setValue(OFFSET, state.getValue(OFFSET)), 3);
    }

    @Override
    protected int getHeightAboveUpToMax(BlockGetter level, BlockPos pos) {
        int i;
        for (i = 0; i < 16 && level.getBlockState(pos.above(i + 1)).is(this); ++i) {
        }
        return i;
    }

    @Override
    protected int getHeightBelowUpToMax(BlockGetter level, BlockPos pos) {
        int i;
        for (i = 0; i < 16 && level.getBlockState(pos.below(i + 1)).is(this); ++i) {
        }
        return i;
    }
}
