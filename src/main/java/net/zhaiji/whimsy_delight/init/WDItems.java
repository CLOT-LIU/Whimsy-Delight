package net.zhaiji.whimsy_delight.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.zhaiji.whimsy_delight.WhimsyDelight;

public class WDItems {
    public static final DeferredRegister<Item> ITEM = DeferredRegister.create(Registries.ITEM, WhimsyDelight.MOD_ID);

    // 大五花种子
    public static final RegistryObject<Item> MEAT_RAFFLESIA_SEEDS = ITEM.register(
        "meat_rafflesia_seeds",
        () -> new ItemNameBlockItem(WDBlocks.MEAT_RAFFLESIA.get(), new Item.Properties())
    );

    // 大五花花苞
    public static final RegistryObject<Item> MEAT_RAFFLESIA_BUD = ITEM.register(
        "meat_rafflesia_bud",
        () -> new Item(new Item.Properties())
    );

    // 大五花（可食用，吃下获得「蛋白充足」）
    public static final RegistryObject<Item> MEAT_RAFFLESIA = ITEM.register(
        "meat_rafflesia",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(4).saturationMod(0.5F).build()
        ))
    );

    // 鸡腿萝卜（产物 = 种子）
    public static final RegistryObject<Item> CHICKEN_TURNIP = ITEM.register(
        "chicken_turnip",
        () -> new ItemNameBlockItem(WDBlocks.CHICKEN_TURNIP.get(), new Item.Properties())
    );

    // 蛋茄种子
    public static final RegistryObject<Item> EGGPLANT_SEEDS = ITEM.register(
        "eggplant_seeds",
        () -> new ItemNameBlockItem(WDBlocks.EGGPLANT.get(), new Item.Properties())
    );

    // 蛋茄
    public static final RegistryObject<Item> EGGPLANT = ITEM.register(
        "eggplant",
        () -> new Item(new Item.Properties())
    );

    // 鹅蛋茄种子
    public static final RegistryObject<Item> GOOSE_EGGPLANT_SEEDS = ITEM.register(
        "goose_eggplant_seeds",
        () -> new ItemNameBlockItem(WDBlocks.GOOSE_EGGPLANT.get(), new Item.Properties())
    );

    // 鹅蛋茄（产物）
    public static final RegistryObject<Item> GOOSE_EGGPLANT = ITEM.register(
        "goose_eggplant",
        () -> new Item(new Item.Properties())
    );

    // 鸭蛋茄种子
    public static final RegistryObject<Item> DUCK_EGGPLANT_SEEDS = ITEM.register(
        "duck_eggplant_seeds",
        () -> new ItemNameBlockItem(WDBlocks.DUCK_EGGPLANT.get(), new Item.Properties())
    );

    // 鸭蛋茄（产物）
    public static final RegistryObject<Item> DUCK_EGGPLANT = ITEM.register(
        "duck_eggplant",
        () -> new Item(new Item.Properties())
    );

    // 牛乳菌孢子（右键种植，只能种在牛乳菌地面上）
    public static final RegistryObject<Item> MILK_FUNGUS_SPORES = ITEM.register(
        "milk_fungus_spores",
        () -> new ItemNameBlockItem(WDBlocks.MILK_FUNGUS.get(), new Item.Properties())
    );

    // 蛋白沃土（独立方块，挖掉掉自身）
    public static final RegistryObject<Item> PROTEIN_SOIL = ITEM.register(
        "protein_soil",
        () -> new BlockItem(WDBlocks.PROTEIN_SOIL.get(), new Item.Properties())
    );

    // 牛乳菌囊（收获物，可食用：饱食度2 饱和度1.0）
    public static final RegistryObject<Item> MILK_FUNGUS_SAC = ITEM.register(
        "milk_fungus_sac",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.25F).build()
        ))
    );

    // 芝士（可食用：饱食度5 饱和度6.0）
    public static final RegistryObject<Item> CHEESE = ITEM.register(
        "cheese",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.6F).build()
        ))
    );

    // 工作站
    public static final RegistryObject<Item> CRAFTING_STATION = ITEM.register(
        "crafting_station",
        () -> new BlockItem(WDBlocks.CRAFTING_STATION.get(), new Item.Properties())
    );

    // 筒骨木原木
    public static final RegistryObject<Item> BONEBUSH_LOG = ITEM.register(
        "bonebush_log",
        () -> new BlockItem(WDBlocks.BONEBUSH_LOG.get(), new Item.Properties())
    );

    // 筒骨树叶
    public static final RegistryObject<Item> BONEBUSH_LEAVES = ITEM.register(
        "bonebush_leaves",
        () -> new BlockItem(WDBlocks.BONEBUSH_LEAVES.get(), new Item.Properties())
    );

    // 筒骨树苗
    public static final RegistryObject<Item> BONEBUSH_SAPLING = ITEM.register(
        "bonebush_sapling",
        () -> new BlockItem(WDBlocks.BONEBUSH_SAPLING.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BONEBUSH_SHRUB = ITEM.register(
        "bonebush_shrub",
        () -> new BlockItem(WDBlocks.BONEBUSH_SHRUB.get(), new Item.Properties())
    );

    // 小筒骨（方块）
    public static final RegistryObject<Item> BONEBUSH_SMALL_BONE = ITEM.register(
        "bonebush_small_bone",
        () -> new BlockItem(WDBlocks.BONEBUSH_SMALL_BONE.get(), new Item.Properties())
    );

    // 龙虾南瓜种子
    public static final RegistryObject<Item> LOBSTER_PUMPKIN_SEEDS = ITEM.register(
        "lobster_pumpkin_seeds",
        () -> new ItemNameBlockItem(WDBlocks.LOBSTER_PUMPKIN_STEM.get(), new Item.Properties())
    );

    // 龙虾南瓜（产物）
    public static final RegistryObject<Item> LOBSTER_PUMPKIN = ITEM.register(
        "lobster_pumpkin",
        () -> new BlockItem(WDBlocks.LOBSTER_PUMPKIN.get(), new Item.Properties())
    );

    // 大马哈鱼子莓（产物 = 种子，右键种植）
    public static final RegistryObject<Item> SALMON_ROEBERRY = ITEM.register(
        "salmon_roeberry",
        () -> new ItemNameBlockItem(WDBlocks.SALMON_ROEBERRY.get(), new Item.Properties())
    );

    // 鲟鱼子莓（产物 = 种子，右键种植）
    public static final RegistryObject<Item> STURGEON_ROEBERRY = ITEM.register(
        "sturgeon_roeberry",
        () -> new ItemNameBlockItem(WDBlocks.STURGEON_ROEBERRY.get(), new Item.Properties())
    );

    // 培根海带（可放置于水中，同原版海带物品）
    public static final RegistryObject<Item> BACON_KELP = ITEM.register(
        "bacon_kelp",
        () -> new BlockItem(WDBlocks.BACON_KELP.get(), new Item.Properties())
    );

    // 玫鲑（产物，用于工作站切割）
    public static final RegistryObject<Item> ROSE_SALMON = ITEM.register(
        "rose_salmon",
        () -> new Item(new Item.Properties())
    );

    // 玫鲑叶子
    public static final RegistryObject<Item> ROSE_SALMON_LEAVES = ITEM.register(
        "rose_salmon_leaves",
        () -> new Item(new Item.Properties())
    );

    // 玫鲑子房
    public static final RegistryObject<Item> ROSE_SALMON_OVARY = ITEM.register(
        "rose_salmon_ovary",
        () -> new Item(new Item.Properties())
    );

    // 玫鲑寿司
    public static final RegistryObject<Item> ROSE_SALMON_SUSHI = ITEM.register(
        "rose_salmon_sushi",
        () -> new Item(new Item.Properties())
    );

    // 玫鲑花束
    public static final RegistryObject<Item> ROSE_SALMON_BOUQUET = ITEM.register(
        "rose_salmon_bouquet",
        () -> new Item(new Item.Properties())
    );

    // 玫鲑鱼籽（种子，右键耕地上种植）
    public static final RegistryObject<Item> ROSE_SALMON_ROE = ITEM.register(
        "rose_salmon_roe",
        () -> new ItemNameBlockItem(WDBlocks.ROSE_SALMON.get(), new Item.Properties())
    );

    // 盛开花之恋
    public static final RegistryObject<Item> BLOOMING_FLOWER_OF_LOVE = ITEM.register(
        "blooming_flower_of_love",
        () -> new Item(new Item.Properties())
    );

    // 丰收花之恋
    public static final RegistryObject<Item> FRUITFUL_FLOWER_OF_LOVE = ITEM.register(
        "fruitful_flower_of_love",
        () -> new Item(new Item.Properties())
    );

    // —— 肥牛竹笋系列 BlockItem ——
    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS = ITEM.register(
        "beef_bamboo_planks",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS_STAIRS = ITEM.register(
        "beef_bamboo_planks_stairs",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_STAIRS.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS_SLAB = ITEM.register(
        "beef_bamboo_planks_slab",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_SLAB.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS_FENCE = ITEM.register(
        "beef_bamboo_planks_fence",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_FENCE.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS_BUTTON = ITEM.register(
        "beef_bamboo_planks_button",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_BUTTON.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_PLANKS_PRESSURE_PLATE = ITEM.register(
        "beef_bamboo_planks_pressure_plate",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_PLANKS_PRESSURE_PLATE.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_MOSAIC = ITEM.register(
        "beef_bamboo_mosaic",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_MOSAIC_STAIRS = ITEM.register(
        "beef_bamboo_mosaic_stairs",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC_STAIRS.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_MOSAIC_SLAB = ITEM.register(
        "beef_bamboo_mosaic_slab",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_MOSAIC_SLAB.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO_BLOCK = ITEM.register(
        "beef_bamboo_block",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO_BLOCK.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> BEEF_BAMBOO = ITEM.register(
        "beef_bamboo",
        () -> new BlockItem(WDBlocks.BEEF_BAMBOO.get(), new Item.Properties())
    );

    // —— 肥牛竹笋食物系列 ——
    // 肥牛竹笋（生吃）
    public static final RegistryObject<Item> BEEF_BAMBOO_SHOOT = ITEM.register(
        "beef_bamboo_shoot",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.3F).build()
        ))
    );

    // 肥牛竹笋片（生）
    public static final RegistryObject<Item> BEEF_BAMBOO_SHOOT_SLICE = ITEM.register(
        "beef_bamboo_shoot_slice",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(1).saturationMod(0.2F).build()
        ))
    );

    // 肥牛竹笋片（熟）
    public static final RegistryObject<Item> BEEF_BAMBOO_SHOOT_SLICE_COOKED = ITEM.register(
        "beef_bamboo_shoot_slice_cooked",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(4).saturationMod(0.6F).build()
        ))
    );

    // 培根海带（生）
    public static final RegistryObject<Item> BACON_KELP_RAW = ITEM.register(
        "bacon_kelp_raw",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build()
        ))
    );

    // 培根海带（熟）
    public static final RegistryObject<Item> BACON_KELP_COOKED = ITEM.register(
        "bacon_kelp_cooked",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.8F).build()
        ))
    );

    // 竹筒（材料）
    public static final RegistryObject<Item> BAMBOO_TUBE = ITEM.register(
        "bamboo_tube",
        () -> new Item(new Item.Properties())
    );

    // 竹筒饭（生）
    public static final RegistryObject<Item> BAMBOO_TUBE_RICE = ITEM.register(
        "bamboo_tube_rice",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build()
        ))
    );

    // 竹筒饭（熟）
    public static final RegistryObject<Item> BAMBOO_TUBE_RICE_COOKED = ITEM.register(
        "bamboo_tube_rice_cooked",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build()
        ))
    );

    // —— 龙虾南瓜切制产物 ——
    // 生龙虾肉
    public static final RegistryObject<Item> LOBSTER_MEAT_RAW = ITEM.register(
        "lobster_meat_raw",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build()
        ))
    );

    // 生龙虾膏
    public static final RegistryObject<Item> LOBSTER_PASTE_RAW = ITEM.register(
        "lobster_paste_raw",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(3).saturationMod(0.3F).build()
        ))
    );

    // 熟龙虾肉
    public static final RegistryObject<Item> LOBSTER_MEAT_COOKED = ITEM.register(
        "lobster_meat_cooked",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.8F).build()
        ))
    );

    // 熟龙虾膏
    public static final RegistryObject<Item> LOBSTER_PASTE_COOKED = ITEM.register(
        "lobster_paste_cooked",
        () -> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.9F).build()
        ))
    );
}
