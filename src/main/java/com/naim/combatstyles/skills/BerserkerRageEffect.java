package com.naim.combatstyles.skills;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Berserker Rage effect - increases attack damage and speed
 * but slightly reduces defense
 */
public class BerserkerRageEffect extends MobEffect {
    
    public BerserkerRageEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xFF0000); // Red color
        
        // Add attack damage bonus
        this.addAttributeModifier(
            Attributes.ATTACK_DAMAGE,
            "c7a1b456-8e4f-4f5a-9c7a-1b3456789abc",
            2.0D, // +2 attack damage
            AttributeModifier.Operation.ADDITION
        );
        
        // Add attack speed bonus
        this.addAttributeModifier(
            Attributes.ATTACK_SPEED,
            "d8b2c567-9f50-5060-ad8b-2c4567890bcd",
            0.3D, // +30% attack speed
            AttributeModifier.Operation.MULTIPLY_TOTAL
        );
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
