package com.naim.combatstyles.styles;

/**
 * Enum representing different combat styles available in the mod
 * Each style has unique bonuses and special abilities
 */
public enum CombatStyleType {
    
    BERSERKER("Berserker", "Aggressive fighting style with increased damage but lower defense"),
    ASSASSIN("Assassin", "Swift and deadly, focuses on critical hits and evasion"),
    GUARDIAN("Guardian", "Defensive style with blocking bonuses and counter-attacks"),
    DUELIST("Duelist", "Balanced style focused on one-on-one combat"),
    WARRIOR("Warrior", "Versatile style with balanced offense and defense");
    
    private final String displayName;
    private final String description;
    
    CombatStyleType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getDescription() {
        return description;
    }
}
