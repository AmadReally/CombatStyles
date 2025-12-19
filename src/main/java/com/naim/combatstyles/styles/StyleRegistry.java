package com.naim.combatstyles.styles;

import com.naim.combatstyles.CombatStyles;
import net.minecraftforge.eventbus.api.IEventBus;

/**
 * Registry for combat styles (Berserker, Assassin, Guardian, etc.)
 * These styles modify how the player fights using Epic Fight mechanics
 */
public class StyleRegistry {
    
    public static void register(IEventBus eventBus) {
        CombatStyles.LOGGER.info("Style Registry initialized");
        // Combat styles will be registered here
    }
}
