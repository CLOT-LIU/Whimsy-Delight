package net.zhaiji.whimsy_delight.datagen;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.zhaiji.whimsy_delight.WhimsyDelight;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinAttachedBlock;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinStemAttachedBlock;
import net.zhaiji.whimsy_delight.block.RoseSalmonCropBlock;
import net.zhaiji.whimsy_delight.init.WDBlocks;
import net.minecraftforge.client.model.generators.ConfiguredModel;

public class BlockStateProvider extends net.minecraftforge.client.model.generators.BlockStateProvider {
    public BlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, WhimsyDelight.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        craftStation();
        meatRafflesia();
        chickenTurnip();
        eggplant();
        gooseEggplant();
        duckEggplant();
        milkFungus();
        proteinSoil();
        bonebushLog();
        bonebushLeaves();
        bonebushSapling();
        bonebushShrub();
        bonebushSmallBone();
        salmonRoeberry();
        sturgeonRoeberry();
        lobsterPumpkin();
        baconKelp();
        roseSalmon();
        beefBamboo();
    }

    private void craftStation() {
        Block block = WDBlocks.CRAFTING_STATION.get();
        ModelFile modelFile = models().getExistingFile(modLoc("block/crafting_station"));
        horizontalBlock(block, modelFile);
        simpleBlockItem(block, modelFile);
    }

    private void meatRafflesia() {
        Block block = WDBlocks.MEAT_RAFFLESIA.get();
        ModelFile modelFile = models().getExistingFile(modLoc("block/meat_rafflesia"));
        for (int age = 0; age <= 3; age++) {
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_3, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void chickenTurnip() {
        Block block = WDBlocks.CHICKEN_TURNIP.get();
        for (int age = 0; age <= 3; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/chicken_turnip_stage_" + (age + 1)));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_3, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void eggplant() {
        Block block = WDBlocks.EGGPLANT.get();
        for (int age = 0; age <= 4; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/eggplant_stage_" + (age + 1)));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_4, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void gooseEggplant() {
        Block block = WDBlocks.GOOSE_EGGPLANT.get();
        String[] stageModels = {"eggplant_stage_1", "eggplant_stage_2", "eggplant_stage_3", "eggplant_stage_4", "goose_eggplant_stage_5"};
        for (int age = 0; age <= 4; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/" + stageModels[age]));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_4, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void duckEggplant() {
        Block block = WDBlocks.DUCK_EGGPLANT.get();
        String[] stageModels = {"eggplant_stage_1", "eggplant_stage_2", "eggplant_stage_3", "eggplant_stage_4", "duck_eggplant_stage_5"};
        for (int age = 0; age <= 4; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/" + stageModels[age]));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_4, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void milkFungus() {
        Block block = WDBlocks.MILK_FUNGUS.get();
        for (int age = 0; age <= 4; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/milk_fungus_stage_" + (age + 1)));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_4, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void proteinSoil() {
        Block block = WDBlocks.PROTEIN_SOIL.get();
        // 六个面全部使用统一贴图；独立方块掉落自身，生成物品模型
        ModelFile model = models().cubeAll("protein_soil", modLoc("block/protein_soil"));
        simpleBlock(block, model);
        simpleBlockItem(block, model);
    }

    private void bonebushLog() {
        RotatedPillarBlock block = (RotatedPillarBlock) WDBlocks.BONEBUSH_LOG.get();
        ModelFile vertical = models().cubeColumn(
            "bonebush_log",
            modLoc("block/bonebush_log"),
            modLoc("block/bonebush_log_top")
        );
        ModelFile horizontal = models().cubeColumnHorizontal(
            "bonebush_log_horizontal",
            modLoc("block/bonebush_log"),
            modLoc("block/bonebush_log_top")
        );
        getVariantBuilder(block)
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
                .modelForState().modelFile(vertical).addModel()
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X)
                .modelForState().modelFile(horizontal).rotationX(90).rotationY(90).addModel()
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
                .modelForState().modelFile(horizontal).rotationX(90).addModel();
        simpleBlockItem(block, vertical);
    }

    private void bonebushLeaves() {
        Block block = WDBlocks.BONEBUSH_LEAVES.get();
        ModelFile model = models().singleTexture(
            "block/bonebush_leaves",
            mcLoc("block/leaves"),
            "all",
            modLoc("block/bonebush_leaves")
        );
        // distance 1~7 × persistent true/false 全部指向同一模型
        for (int distance = 1; distance <= 7; distance++) {
            for (boolean persistent : new boolean[]{false, true}) {
                getVariantBuilder(block)
                    .partialState()
                    .with(LeavesBlock.DISTANCE, distance)
                    .with(LeavesBlock.PERSISTENT, persistent)
                    .modelForState()
                    .modelFile(model)
                    .addModel();
            }
        }
        simpleBlockItem(block, model);
    }

    private void bonebushSapling() {
        Block block = WDBlocks.BONEBUSH_SAPLING.get();
        ModelFile model = models().getExistingFile(modLoc("block/bonebush_sapling"));
        // stage 0/1 都指向同一模型
        getVariantBuilder(block)
            .partialState().with(SaplingBlock.STAGE, 0).modelForState().modelFile(model).addModel()
            .partialState().with(SaplingBlock.STAGE, 1).modelForState().modelFile(model).addModel();
        // 物品栏图标用手绘 16x16 平面图标（models/item/bonebush_sapling.json 为手写文件），不再继承 3D 方块模型
    }

    private void bonebushShrub() {
        Block block = WDBlocks.BONEBUSH_SHRUB.get();
        // 手写模型：models/block/bonebush_shrub.json（Blockbench 导出，含 display 变换）
        ModelFile model = models().getExistingFile(modLoc("block/bonebush_shrub"));
        simpleBlock(block, model);
        simpleBlockItem(block, model);
    }

    private void bonebushSmallBone() {
        Block block = WDBlocks.BONEBUSH_SMALL_BONE.get();
        // 手写模型：models/block/bonebush_small_bone.json（6×8×6 短柱）
        ModelFile model = models().getExistingFile(modLoc("block/bonebush_small_bone"));
        simpleBlock(block, model);
        simpleBlockItem(block, model);
    }

    private void salmonRoeberry() {
        Block block = WDBlocks.SALMON_ROEBERRY.get();
        // 阶段 0~2 共用贴图，阶段 3 用大马哈专属
        String[] stageModels = {"roeberry_stage_1", "roeberry_stage_2", "roeberry_stage_3", "salmon_roeberry_stage_4"};
        for (int age = 0; age <= 3; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/" + stageModels[age]));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_3, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void sturgeonRoeberry() {
        Block block = WDBlocks.STURGEON_ROEBERRY.get();
        String[] stageModels = {"roeberry_stage_1", "roeberry_stage_2", "roeberry_stage_3", "sturgeon_roeberry_stage_4"};
        for (int age = 0; age <= 3; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/" + stageModels[age]));
            getVariantBuilder(block)
                .partialState()
                .with(BlockStateProperties.AGE_3, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    private void lobsterPumpkin() {
        // 茎方块：5个生长阶段（stage_1~5，age 0~4）；stage_6 为结果后的附着茎模型
        Block stemBlock = WDBlocks.LOBSTER_PUMPKIN_STEM.get();
        for (int age = 0; age <= 4; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/lobster_pumpkin_stage_" + (age + 1)));
            getVariantBuilder(stemBlock)
                .partialState()
                .with(BlockStateProperties.AGE_4, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }

        // 普通产物方块（无方向属性）
        Block fruitBlock = WDBlocks.LOBSTER_PUMPKIN.get();
        ModelFile fruitModel = models().getExistingFile(modLoc("block/lobster_pumpkin"));
        getVariantBuilder(fruitBlock)
            .partialState()
            .modelForState()
            .modelFile(fruitModel)
            .addModel();
        simpleBlockItem(fruitBlock, fruitModel);

        // Attached产物方块（4个水平方向，模型按方向旋转）
        Block attachedBlock = WDBlocks.LOBSTER_PUMPKIN_ATTACHED.get();
        ModelFile attachedModel = models().getExistingFile(modLoc("block/lobster_pumpkin_attached"));
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            getVariantBuilder(attachedBlock)
                .partialState()
                .with(LobsterPumpkinAttachedBlock.FACING, dir)
                .modelForState()
                .modelFile(attachedModel)
                .rotationY((int) dir.toYRot())
                .addModel();
        }

        // 附着茎方块（4个水平方向，复用阶段6模型，朝向果实）
        // 注意：stage_6 模型的藤蔓默认朝西（-X）弯曲，因此旋转基准要偏移 270°
        Block attachedStemBlock = WDBlocks.LOBSTER_PUMPKIN_STEM_ATTACHED.get();
        ModelFile attachedStemModel = models().getExistingFile(modLoc("block/lobster_pumpkin_stage_6"));
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            getVariantBuilder(attachedStemBlock)
                .partialState()
                .with(LobsterPumpkinStemAttachedBlock.FACING, dir)
                .modelForState()
                .modelFile(attachedStemModel)
                .rotationY((int) ((dir.toYRot() + 270) % 360))
                .addModel();
        }
    }

    private void baconKelp() {
        // 培根海带：头部与茎体均为静态 cross 模型（与原版海带一致，age 不改变外观）
        ModelFile headModel = models().cross("bacon_kelp", modLoc("block/bacon_kelp"));
        getVariantBuilder(WDBlocks.BACON_KELP.get())
            .forAllStates(state -> ConfiguredModel.builder().modelFile(headModel).build());

        ModelFile plantModel = models().cross("bacon_kelp_plant", modLoc("block/bacon_kelp_plant"));
        getVariantBuilder(WDBlocks.BACON_KELP_PLANT.get())
            .forAllStates(state -> ConfiguredModel.builder().modelFile(plantModel).build());
    }

    private void roseSalmon() {
        // 玫鲑作物：7 个生长阶段（age 0~6），使用手写交叉模型 rose_salmon_stage_1~7
        Block block = WDBlocks.ROSE_SALMON.get();
        for (int age = 0; age <= 6; age++) {
            ModelFile modelFile = models().getExistingFile(modLoc("block/rose_salmon_stage_" + (age + 1)));
            getVariantBuilder(block)
                .partialState()
                .with(RoseSalmonCropBlock.AGE, age)
                .modelForState()
                .modelFile(modelFile)
                .addModel();
        }
    }

    // —— 肥牛竹笋系列 ——
    // 简单方块、去皮竹块走 datagen 自动生成 blockstate + 方块模型
    // 楼梯/台阶/栅栏/按钮/压力板因为需要手写 blockstate，用 getVariantBuilder 手写
    private void beefBamboo() {
        // 竹板（cubeAll）
        ModelFile planksModel = models().cubeAll("beef_bamboo_planks",
            modLoc("block/beef_bamboo_planks"));
        simpleBlock(WDBlocks.BEEF_BAMBOO_PLANKS.get(), planksModel);
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS.get(), planksModel);

        // 竹马赛克（cubeAll）
        ModelFile mosaicModel = models().cubeAll("beef_bamboo_mosaic",
            modLoc("block/beef_bamboo_mosaic"));
        simpleBlock(WDBlocks.BEEF_BAMBOO_MOSAIC.get(), mosaicModel);
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC.get(), mosaicModel);

        // 去皮竹块（RotatedPillarBlock：三方向）
        RotatedPillarBlock bambooBlock = (RotatedPillarBlock) WDBlocks.BEEF_BAMBOO_BLOCK.get();
        ModelFile vertical = models().cubeColumn("beef_bamboo_block",
            modLoc("block/beef_bamboo_block_side"),
            modLoc("block/beef_bamboo_block_top"));
        ModelFile horizontal = models().cubeColumnHorizontal("beef_bamboo_block_horizontal",
            modLoc("block/beef_bamboo_block_side"),
            modLoc("block/beef_bamboo_block_top"));
        getVariantBuilder(bambooBlock)
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
                .modelForState().modelFile(vertical).addModel()
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X)
                .modelForState().modelFile(horizontal).rotationX(90).rotationY(90).addModel()
            .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
                .modelForState().modelFile(horizontal).rotationX(90).addModel();
        simpleBlockItem(bambooBlock, vertical);

        // 楼梯/台阶/栅栏/按钮/压力板：blockstate 手写（JSON 在 blockstates 目录），
        // 物品模型继承方块模型。方块模型用 parent 继承原版模板。
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_STAIRS.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_planks_stairs")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_SLAB.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_planks_slab")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_FENCE.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_planks_fence_inventory")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_BUTTON.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_planks_button_inventory")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_PRESSURE_PLATE.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_planks_pressure_plate")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC_STAIRS.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_mosaic_stairs")));
        simpleBlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC_SLAB.get(),
            models().getExistingFile(modLoc("block/beef_bamboo_mosaic_slab")));
    }
}
