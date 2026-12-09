package net.zhaiji.whimsy_delight.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.zhaiji.whimsy_delight.WhimsyDelight;
import net.zhaiji.whimsy_delight.block.BaconKelpBlock;
import net.zhaiji.whimsy_delight.block.BaconKelpPlantBlock;
import net.zhaiji.whimsy_delight.block.BeefBambooBlock;
import net.zhaiji.whimsy_delight.block.BonebushSaplingBlock;
import net.zhaiji.whimsy_delight.block.BonebushShrubBlock;
import net.zhaiji.whimsy_delight.block.BonebushSmallBoneBlock;
import net.zhaiji.whimsy_delight.block.ChickenTurnipCropBlock;
import net.zhaiji.whimsy_delight.block.CraftingStationBlock;
import net.zhaiji.whimsy_delight.block.DuckEggplantCropBlock;
import net.zhaiji.whimsy_delight.block.EggplantCropBlock;
import net.zhaiji.whimsy_delight.block.GooseEggplantCropBlock;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinAttachedBlock;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinBlock;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinStemAttachedBlock;
import net.zhaiji.whimsy_delight.block.LobsterPumpkinStemBlock;
import net.zhaiji.whimsy_delight.block.MeatRafflesiaCropBlock;
import net.zhaiji.whimsy_delight.block.MilkFungusCropBlock;
import net.zhaiji.whimsy_delight.block.ProteinSoilBlock;
import net.zhaiji.whimsy_delight.block.RoeberryBushBlock;
import net.zhaiji.whimsy_delight.block.RoseSalmonCropBlock;
import net.zhaiji.whimsy_delight.init.WDItems;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class WDBlocks {
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(Registries.BLOCK, WhimsyDelight.MOD_ID);

    // 大五花
    public static final RegistryObject<Block> MEAT_RAFFLESIA = BLOCK.register(
        "meat_rafflesia",
        MeatRafflesiaCropBlock::new
    );

    // 鸡腿萝卜
    public static final RegistryObject<Block> CHICKEN_TURNIP = BLOCK.register(
        "chicken_turnip",
        ChickenTurnipCropBlock::new
    );

    // 蛋茄
    public static final RegistryObject<Block> EGGPLANT = BLOCK.register(
        "eggplant",
        EggplantCropBlock::new
    );

    // 鹅蛋茄（蛋茄变种）
    public static final RegistryObject<Block> GOOSE_EGGPLANT = BLOCK.register(
        "goose_eggplant",
        GooseEggplantCropBlock::new
    );

    // 鸭蛋茄（蛋茄变种）
    public static final RegistryObject<Block> DUCK_EGGPLANT = BLOCK.register(
        "duck_eggplant",
        DuckEggplantCropBlock::new
    );

    // 牛乳菌
    public static final RegistryObject<Block> MILK_FUNGUS = BLOCK.register(
        "milk_fungus",
        MilkFungusCropBlock::new
    );

    // 蛋白沃土（独立方块，所有不需要耕地的植物都能种在上面）
    public static final RegistryObject<Block> PROTEIN_SOIL = BLOCK.register(
        "protein_soil",
        ProteinSoilBlock::new
    );

    // 工作站
    public static final RegistryObject<Block> CRAFTING_STATION = BLOCK.register(
        "crafting_station",
        CraftingStationBlock::new
    );

    // 筒骨木原木（白色筒骨侧面 + 红色骨髓截面）
    public static final RegistryObject<Block> BONEBUSH_LOG = BLOCK.register(
        "bonebush_log",
        () -> new RotatedPillarBlock(
            Properties.of()
                .mapColor(MapColor.QUARTZ)
                .strength(2.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava()
        )
    );

    // 筒骨树叶
    public static final RegistryObject<Block> BONEBUSH_LEAVES = BLOCK.register(
        "bonebush_leaves",
        () -> new LeavesBlock(
            Properties.of()
                .mapColor(MapColor.PLANT)
                .strength(0.2F)
                .randomTicks()
                .sound(SoundType.GRASS)
                .noOcclusion()
                .isSuffocating((pState, pLevel, pPos) -> false)
                .isViewBlocking((pState, pLevel, pPos) -> false)
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY)
        )
    );

    // 筒骨树苗
    public static final RegistryObject<Block> BONEBUSH_SAPLING = BLOCK.register(
        "bonebush_sapling",
        BonebushSaplingBlock::new
    );

    // 筒骨灌木（树苗长成后的常态形态）
    public static final RegistryObject<Block> BONEBUSH_SHRUB = BLOCK.register(
        "bonebush_shrub",
        BonebushShrubBlock::new
    );

    // 小筒骨（破坏筒骨灌木掉落）
    public static final RegistryObject<Block> BONEBUSH_SMALL_BONE = BLOCK.register(
        "bonebush_small_bone",
        BonebushSmallBoneBlock::new
    );

    // 龙虾南瓜
    public static final RegistryObject<Block> LOBSTER_PUMPKIN_STEM = BLOCK.register(
        "lobster_pumpkin_stem",
        LobsterPumpkinStemBlock::new
    );

    public static final RegistryObject<Block> LOBSTER_PUMPKIN = BLOCK.register(
        "lobster_pumpkin",
        LobsterPumpkinBlock::new
    );

    public static final RegistryObject<Block> LOBSTER_PUMPKIN_ATTACHED = BLOCK.register(
        "lobster_pumpkin_attached",
        LobsterPumpkinAttachedBlock::new
    );

    // 龙虾南瓜附着茎（茎结果后的状态，果实被收走后变回成熟茎）
    public static final RegistryObject<Block> LOBSTER_PUMPKIN_STEM_ATTACHED = BLOCK.register(
        "lobster_pumpkin_stem_attached",
        LobsterPumpkinStemAttachedBlock::new
    );

    // 培根海带（头部/茎体，机制同原版海带）
    public static final RegistryObject<Block> BACON_KELP = BLOCK.register(
        "bacon_kelp",
        BaconKelpBlock::new
    );

    public static final RegistryObject<Block> BACON_KELP_PLANT = BLOCK.register(
        "bacon_kelp_plant",
        BaconKelpPlantBlock::new
    );

    // 大马哈鱼子莓丛
    public static final RegistryObject<Block> SALMON_ROEBERRY = BLOCK.register(
        "salmon_roeberry",
        () -> new RoeberryBushBlock(WDItems.SALMON_ROEBERRY)
    );

    // 鲟鱼子莓丛
    public static final RegistryObject<Block> STURGEON_ROEBERRY = BLOCK.register(
        "sturgeon_roeberry",
        () -> new RoeberryBushBlock(WDItems.STURGEON_ROEBERRY)
    );

    // 玫鲑作物（7 个生长阶段）
    public static final RegistryObject<Block> ROSE_SALMON = BLOCK.register(
        "rose_salmon",
        RoseSalmonCropBlock::new
    );

    // —— 肥牛竹笋系列 ——
    // 竹板（所有面同一张贴图）
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS = BLOCK.register(
        "beef_bamboo_planks",
        () -> new Block(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 竹板楼梯
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS_STAIRS = BLOCK.register(
        "beef_bamboo_planks_stairs",
        () -> new StairBlock(BEEF_BAMBOO_PLANKS.get()::defaultBlockState, Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 竹板台阶
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS_SLAB = BLOCK.register(
        "beef_bamboo_planks_slab",
        () -> new SlabBlock(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 竹板栅栏
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS_FENCE = BLOCK.register(
        "beef_bamboo_planks_fence",
        () -> new FenceBlock(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava()
            .noOcclusion())
    );

    // 竹板按钮
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS_BUTTON = BLOCK.register(
        "beef_bamboo_planks_button",
        () -> new ButtonBlock(Properties.of()
            .noCollission()
            .strength(0.5F)
            .sound(SoundType.BAMBOO)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY),
            BlockSetType.BAMBOO, 30, true)
    );

    // 竹板压力板
    public static final RegistryObject<Block> BEEF_BAMBOO_PLANKS_PRESSURE_PLATE = BLOCK.register(
        "beef_bamboo_planks_pressure_plate",
        () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, Properties.of()
            .strength(0.5F)
            .noCollission()
            .sound(SoundType.BAMBOO)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY),
            BlockSetType.BAMBOO)
    );

    // 竹马赛克
    public static final RegistryObject<Block> BEEF_BAMBOO_MOSAIC = BLOCK.register(
        "beef_bamboo_mosaic",
        () -> new Block(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 竹马赛克楼梯
    public static final RegistryObject<Block> BEEF_BAMBOO_MOSAIC_STAIRS = BLOCK.register(
        "beef_bamboo_mosaic_stairs",
        () -> new StairBlock(BEEF_BAMBOO_MOSAIC.get()::defaultBlockState, Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 竹马赛克台阶
    public static final RegistryObject<Block> BEEF_BAMBOO_MOSAIC_SLAB = BLOCK.register(
        "beef_bamboo_mosaic_slab",
        () -> new SlabBlock(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 去皮竹块（侧面 + 顶部/底部不同贴图）
    public static final RegistryObject<Block> BEEF_BAMBOO_BLOCK = BLOCK.register(
        "beef_bamboo_block",
        () -> new RotatedPillarBlock(Properties.of()
            .strength(2.0F, 3.0F)
            .mapColor(MapColor.SAND)
            .sound(SoundType.BAMBOO)
            .ignitedByLava())
    );

    // 肥牛竹（竹子本体，age 0 为竹笋形态，可骨粉催熟向上生长）
    public static final RegistryObject<Block> BEEF_BAMBOO = BLOCK.register(
        "beef_bamboo",
        () -> new BeefBambooBlock(Properties.of()
            .mapColor(MapColor.PLANT)
            .randomTicks()
            .strength(1.0F)
            .sound(SoundType.BAMBOO)
            .noOcclusion()
            .dynamicShape()
            .ignitedByLava()
            .isRedstoneConductor((pState, pLevel, pPos) -> false))
    );
}
