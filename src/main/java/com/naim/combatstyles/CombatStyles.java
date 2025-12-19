package com.naim.combatstyles;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import com.naim.combatstyles.skills.SkillRegistry;
import com.naim.combatstyles.styles.StyleRegistry;
import com.naim.combatstyles.items.ItemRegistry;

/**
 * Combat Styles - A battle styles mod for Epic Fight
 * Adds combat styles like Berserker, Assassin, and Guardian
 * Compatible with Epic Fight 20.14+
 */
@Mod(CombatStyles.MODID)
public class CombatStyles {
    public static final String MODID = "combatstyles";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CombatStyles() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register mod lifecycle events
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);

        // Register custom registries
        SkillRegistry.register(modEventBus);
        StyleRegistry.register(modEventBus);
        ItemRegistry.register(modEventBus);

        // Register creative tab handler
        modEventBus.addListener(ItemRegistry::addCreative);

        // Register ourselves for server and other game events
        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("Combat Styles mod initialized!");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Combat Styles common setup");
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("Combat Styles client setup");
    }
}
