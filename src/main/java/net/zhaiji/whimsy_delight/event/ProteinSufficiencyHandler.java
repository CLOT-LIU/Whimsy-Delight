package net.zhaiji.whimsy_delight.event;

import com.mojang.datafixers.util.Pair;
import net.minecraft.advancements.Advancement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.zhaiji.whimsy_delight.WhimsyDelight;
import net.zhaiji.whimsy_delight.init.WDEffects;
import net.zhaiji.whimsy_delight.init.WDTags;

/**
 * 「蛋白充足」玩法：
 * 吃过富含蛋白的食物后获得该效果，层数即效果的 amplifier + 1，最多 5 层。
 * 效果期间每次获得力量效果（食物或药水），力量等级 +1 并消耗 1 层蛋白；
 * 若是通过药水获得的，额外授予成就。
 */
public class ProteinSufficiencyHandler {
    /** 蛋白充足持续时间：5 分钟。 */
    private static final int PROTEIN_DURATION_TICKS = 5 * 60 * 20;
    /** 蛋白充足最大层数（amplifier 上限 = 层数 - 1）。 */
    public static final int MAX_PROTEIN_LAYERS = 5;
    /** 吃一次富含蛋白的食物补充的层数。 */
    private static final int PROTEIN_LAYERS_PER_MEAL = 5;

    private static final ResourceLocation POTION_STRENGTH_ADVANCEMENT =
        new ResourceLocation(WhimsyDelight.MOD_ID, "protein_strength_potion");

    public static void onItemUseFinish(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        // getItem() 是正在食用的那件物品本身；getResultStack() 是食用后的产物（吃食物时通常为空）
        ItemStack stack = event.getItem();
        int layers = getProteinLayers(player);

        // 先结算力量加成与层数消耗，再补充蛋白层数，避免同一次进食自我触发
        if (layers > 0 && grantsStrength(stack)) {
            // 效果可能是按概率附加的，只有真的获得了力量才值得消耗一层
            MobEffectInstance strength = player.getEffect(MobEffects.DAMAGE_BOOST);
            if (strength != null) {
                boostStrength(player, strength);
                consumeProteinLayer(player, layers);
                if (isPotion(stack)) {
                    awardPotionStrengthAdvancement(player);
                }
            }
        }

        if (stack.is(WDTags.Items.PROTEIN_RICH_FOOD)) {
            addProteinLayers(player, PROTEIN_LAYERS_PER_MEAL);
        }
    }

    /** 当前蛋白层数（0 表示没有该效果）。 */
    public static int getProteinLayers(ServerPlayer player) {
        MobEffectInstance instance = player.getEffect(WDEffects.PROTEIN_SUFFICIENCY.get());
        return instance == null ? 0 : instance.getAmplifier() + 1;
    }

    /** 补充层数，达到上限后不再增加；同时刷新持续时间。 */
    private static void addProteinLayers(ServerPlayer player, int amount) {
        MobEffectInstance current = player.getEffect(WDEffects.PROTEIN_SUFFICIENCY.get());
        int layers = current == null ? 0 : current.getAmplifier() + 1;
        int target = Math.min(MAX_PROTEIN_LAYERS, layers + amount);
        if (current != null) {
            player.removeEffect(WDEffects.PROTEIN_SUFFICIENCY.get());
        }
        player.addEffect(new MobEffectInstance(
            WDEffects.PROTEIN_SUFFICIENCY.get(), PROTEIN_DURATION_TICKS, target - 1, false, true
        ));
    }

    /** 消耗一层；最后一层被消耗时效果直接消失。 */
    private static void consumeProteinLayer(ServerPlayer player, int currentLayers) {
        MobEffectInstance current = player.getEffect(WDEffects.PROTEIN_SUFFICIENCY.get());
        int duration = current == null ? PROTEIN_DURATION_TICKS : current.getDuration();
        int remaining = currentLayers - 1;
        player.removeEffect(WDEffects.PROTEIN_SUFFICIENCY.get());
        if (remaining > 0) {
            player.addEffect(new MobEffectInstance(
                WDEffects.PROTEIN_SUFFICIENCY.get(), duration, remaining - 1, false, true
            ));
        }
    }

    /** 把玩家当前的力量提升一级，时长与可见性保持不变。 */
    private static void boostStrength(ServerPlayer player, MobEffectInstance strength) {
        int duration = strength.getDuration();
        int amplifier = Math.min(255, strength.getAmplifier() + 1);
        boolean ambient = strength.isAmbient();
        boolean visible = strength.isVisible();
        player.removeEffect(MobEffects.DAMAGE_BOOST);
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, duration, amplifier, ambient, visible));
    }

    /** 授予「药不能停」成就（通过药水获得力量并触发加成时）。 */
    private static void awardPotionStrengthAdvancement(ServerPlayer player) {
        MinecraftServer server = player.getServer();
        if (server == null) {
            return;
        }
        Advancement advancement = server.getAdvancements().getAdvancement(POTION_STRENGTH_ADVANCEMENT);
        if (advancement != null) {
            player.getAdvancements().award(advancement, "code");
        }
    }

    /** 该物品被食用/饮用后是否会带来力量效果（食物或药水）。 */
    private static boolean grantsStrength(ItemStack stack) {
        FoodProperties food = stack.getItem().getFoodProperties();
        if (food != null) {
            for (Pair<MobEffectInstance, Float> entry : food.getEffects()) {
                if (entry.getFirst().getEffect() == MobEffects.DAMAGE_BOOST) {
                    return true;
                }
            }
        }
        for (MobEffectInstance instance : PotionUtils.getMobEffects(stack)) {
            if (instance.getEffect() == MobEffects.DAMAGE_BOOST) {
                return true;
            }
        }
        return false;
    }

    private static boolean isPotion(ItemStack stack) {
        return stack.is(Items.POTION) || stack.is(Items.SPLASH_POTION) || stack.is(Items.LINGERING_POTION);
    }

    private ProteinSufficiencyHandler() {
    }
}
