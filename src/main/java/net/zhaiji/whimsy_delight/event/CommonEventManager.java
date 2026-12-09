package net.zhaiji.whimsy_delight.event;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.zhaiji.whimsy_delight.init.WDBlocks;

public class CommonEventManager {
    public static void init(IEventBus modBus, IEventBus forgeBus) {
        CommonEventManager.modBusListener(modBus);
        CommonEventManager.forgeBusListener(forgeBus);
    }

    public static void modBusListener(IEventBus modBus) {
        modBus.addListener(CommonEventManager::commonSetup);
    }

    public static void forgeBusListener(IEventBus forgeBus) {
        forgeBus.addListener(ProteinSufficiencyHandler::onItemUseFinish);
    }

    /**
     * 可燃性注册。
     * <p>
     * 1.20.1 没有公开的可燃性注册 API —— 火焰蔓延几率存在 {@link FireBlock} 的私有表里，
     * 写入方法是私有的 {@code setFlammable}，所以通过 {@code META-INF/accesstransformer.cfg}
     * 把它放宽为 public 后在这里统一注册。
     * <p>
     * 参数顺序：{@code (方块, 引燃几率, 燃烧几率)}，数值对齐原版木头/树叶/竹子。
     */
    public static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            FireBlock fire = (FireBlock) Blocks.FIRE;
            // 肥牛竹：竹子本体易燃（同原版竹子）
            fire.setFlammable(WDBlocks.BEEF_BAMBOO.get(), 60, 20);
            // 肥牛竹木制系列（同原版木板类）
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS_STAIRS.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS_SLAB.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS_FENCE.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS_BUTTON.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_PLANKS_PRESSURE_PLATE.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_MOSAIC.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_MOSAIC_STAIRS.get(), 5, 20);
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_MOSAIC_SLAB.get(), 5, 20);
            // 去皮竹块（同原版木头方块）
            fire.setFlammable(WDBlocks.BEEF_BAMBOO_BLOCK.get(), 5, 20);
            // 筒骨原木（同原版原木）
            fire.setFlammable(WDBlocks.BONEBUSH_LOG.get(), 5, 5);
            // 筒骨树叶 / 筒骨灌木（同原版树叶）
            fire.setFlammable(WDBlocks.BONEBUSH_LEAVES.get(), 30, 60);
            fire.setFlammable(WDBlocks.BONEBUSH_SHRUB.get(), 30, 60);
        });
    }

    private CommonEventManager() {
    }
}
