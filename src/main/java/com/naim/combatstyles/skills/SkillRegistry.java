package com.naim.combatstyles.skills;

import com.naim.combatstyles.CombatStyles;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.effect.MobEffect;

/**
 * Registry for combat skills and effects
 */
public class SkillRegistry {
    
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = 
        DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, CombatStyles.MODID);
    
    // Combat Style Effects
    public static final RegistryObject<MobEffect> BERSERKER_RAGE = 
        MOB_EFFECTS.register("berserker_rage", BerserkerRageEffect::new);
    
    public static final RegistryObject<MobEffect> GUARDIAN_STANCE = 
        MOB_EFFECTS.register("guardian_stance", GuardianStanceEffect::new);
    
    public static final RegistryObject<MobEffect> ASSASSIN_SHADOW = 
        MOB_EFFECTS.register("assassin_shadow", AssassinShadowEffect::new);
    
    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
        CombatStyles.LOGGER.info("Skill Registry initialized with " + MOB_EFFECTS.getEntries().size() + " effects");
    }
}

