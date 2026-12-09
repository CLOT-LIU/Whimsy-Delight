package net.zhaiji.whimsy_delight.datagen;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.zhaiji.whimsy_delight.WhimsyDelight;
import net.zhaiji.whimsy_delight.init.WDItems;

public class ItemModelProvider extends net.minecraftforge.client.model.generators.ItemModelProvider {
    public ItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, WhimsyDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(WDItems.MEAT_RAFFLESIA_SEEDS.get());
        basicItem(WDItems.MEAT_RAFFLESIA_BUD.get());
        basicItem(WDItems.MEAT_RAFFLESIA.get());
        basicItem(WDItems.CHICKEN_TURNIP.get());
        basicItem(WDItems.EGGPLANT_SEEDS.get());
        basicItem(WDItems.EGGPLANT.get());
        basicItem(WDItems.GOOSE_EGGPLANT_SEEDS.get());
        basicItem(WDItems.GOOSE_EGGPLANT.get());
        basicItem(WDItems.DUCK_EGGPLANT_SEEDS.get());
        basicItem(WDItems.DUCK_EGGPLANT.get());
        basicItem(WDItems.MILK_FUNGUS_SPORES.get());
        basicItem(WDItems.MILK_FUNGUS_SAC.get());
        basicItem(WDItems.CHEESE.get());
        basicItem(WDItems.SALMON_ROEBERRY.get());
        basicItem(WDItems.STURGEON_ROEBERRY.get());
        basicItem(WDItems.LOBSTER_PUMPKIN_SEEDS.get());
        basicItem(WDItems.LOBSTER_PUMPKIN.get());
        basicItem(WDItems.BACON_KELP.get());
        basicItem(WDItems.ROSE_SALMON.get());
        basicItem(WDItems.ROSE_SALMON_LEAVES.get());
        basicItem(WDItems.ROSE_SALMON_OVARY.get());
        basicItem(WDItems.ROSE_SALMON_SUSHI.get());
        basicItem(WDItems.ROSE_SALMON_BOUQUET.get());
        basicItem(WDItems.ROSE_SALMON_ROE.get());
        basicItem(WDItems.BLOOMING_FLOWER_OF_LOVE.get());
        basicItem(WDItems.FRUITFUL_FLOWER_OF_LOVE.get());
        // 肥牛竹物品模型为手写文件 models/item/beef_bamboo.json（平面图标，贴图取 block/beef_bamboo_sapling）
        basicItem(WDItems.BEEF_BAMBOO_SHOOT.get());
        basicItem(WDItems.BEEF_BAMBOO_SHOOT_SLICE.get());
        basicItem(WDItems.BEEF_BAMBOO_SHOOT_SLICE_COOKED.get());
        basicItem(WDItems.BACON_KELP_RAW.get());
        basicItem(WDItems.BACON_KELP_COOKED.get());
        basicItem(WDItems.BAMBOO_TUBE.get());
        basicItem(WDItems.BAMBOO_TUBE_RICE.get());
        basicItem(WDItems.BAMBOO_TUBE_RICE_COOKED.get());
        basicItem(WDItems.LOBSTER_MEAT_RAW.get());
        basicItem(WDItems.LOBSTER_PASTE_RAW.get());
        basicItem(WDItems.LOBSTER_MEAT_COOKED.get());
        basicItem(WDItems.LOBSTER_PASTE_COOKED.get());
        // 小筒骨为方块（模型见 BlockStateProvider#bonebushSmallBone，物品模型继承方块模型）
        // 原木、树叶、树苗的物品模型由 BlockStateProvider 的 simpleBlockItem 生成（继承方块模型）
    }
}
