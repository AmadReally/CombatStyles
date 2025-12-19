package com.naim.combatstyles.skills;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Assassin Shadow effect - increases movement speed and attack damage
 * Best for quick strikes and evasion
 */
public class AssassinShadowEffect extends MobEffect {
    
    public AssassinShadowEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x800080); // Purple color
        
        // Add movement speed bonus
        this.addAttributeModifier(
            Attributes.MOVEMENT_SPEED,
            "a1e5f890-c283-8393-da1e-5f7890123ef0",
            0.2D, // +20% movement speed
            AttributeModifier.Operation.MULTIPLY_TOTAL
        );
        
        // Add attack damage bonus (smaller than berserker)
        this.addAttributeModifier(
            Attributes.ATTACK_DAMAGE,
            "b2f60901-d394-9404-eb2f-608901234f01",
            1.5D, // +1.5 attack damage
            AttributeModifier.Operation.ADDITION
        );
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
