package net.zhaiji.whimsy_delight.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.zhaiji.whimsy_delight.WhimsyDelight;
import net.zhaiji.whimsy_delight.effect.ProteinSufficiencyEffect;

public class WDEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
        DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, WhimsyDelight.MOD_ID);

    // 蛋白充足
    public static final RegistryObject<MobEffect> PROTEIN_SUFFICIENCY = MOB_EFFECTS.register(
        "protein_sufficiency",
        ProteinSufficiencyEffect::new
    );

    private WDEffects() {
    }
}
