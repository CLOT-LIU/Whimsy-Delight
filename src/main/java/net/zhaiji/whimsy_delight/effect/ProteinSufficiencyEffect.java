package net.zhaiji.whimsy_delight.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 蛋白充足：本身不提供任何属性加成，只作为「吃了肉类食物」的层数储量。
 * 层数用 amplifier + 1 表示，最多 5 层。在该效果持续期间进食或饮用带力量效果的东西，
 * 会消耗 1 层蛋白并让该力量等级额外 +1；层数耗尽时效果消失。
 */
public class ProteinSufficiencyEffect extends MobEffect {
    public ProteinSufficiencyEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xE0A050);
    }
}
