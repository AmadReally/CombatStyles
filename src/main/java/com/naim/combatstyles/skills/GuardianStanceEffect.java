package com.naim.combatstyles.skills;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Guardian Stance effect - increases armor and knockback resistance
 */
public class GuardianStanceEffect extends MobEffect {
    
    public GuardianStanceEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x4169E1); // Royal blue color
        
        // Add armor bonus
        this.addAttributeModifier(
            Attributes.ARMOR,
            "e9c3d678-a061-6171-be9c-3d5678901cde",
            4.0D, // +4 armor
            AttributeModifier.Operation.ADDITION
        );
        
        // Add knockback resistance
        this.addAttributeModifier(
            Attributes.KNOCKBACK_RESISTANCE,
            "f0d4e789-b172-7282-cf0d-4e6789012def",
            0.5D, // +50% knockback resistance
            AttributeModifier.Operation.ADDITION
        );
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
