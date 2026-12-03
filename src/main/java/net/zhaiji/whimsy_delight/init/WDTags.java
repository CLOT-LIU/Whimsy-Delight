package net.zhaiji.whimsy_delight.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.zhaiji.whimsy_delight.WhimsyDelight;

public class WDTags {
    public static class Items {
        /**
         * 富含蛋白的食物：吃下后获得「蛋白充足」。
         * 数据包文件：data/whimsy_delight/tags/items/protein_rich_food.json
         */
        public static final TagKey<Item> PROTEIN_RICH_FOOD = ItemTags.create(
            new ResourceLocation(WhimsyDelight.MOD_ID, "protein_rich_food")
        );

        private Items() {
        }
    }

    private WDTags() {
    }
}
