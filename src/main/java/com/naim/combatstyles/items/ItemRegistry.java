package com.naim.combatstyles.items;

import com.naim.combatstyles.CombatStyles;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

/**
 * Registry for all items in Combat Styles mod
 */
public class ItemRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
            CombatStyles.MODID);

    // Combat Style Potions/Elixirs
    public static final RegistryObject<Item> BERSERKER_ELIXIR = ITEMS.register("berserker_elixir",
            () -> new CombatStylePotionItem(
                    new Item.Properties().stacksTo(16),
                    CombatStylePotionItem.StyleType.BERSERKER));

    public static final RegistryObject<Item> GUARDIAN_ELIXIR = ITEMS.register("guardian_elixir",
            () -> new CombatStylePotionItem(
                    new Item.Properties().stacksTo(16),
                    CombatStylePotionItem.StyleType.GUARDIAN));

    public static final RegistryObject<Item> ASSASSIN_ELIXIR = ITEMS.register("assassin_elixir",
            () -> new CombatStylePotionItem(
                    new Item.Properties().stacksTo(16),
                    CombatStylePotionItem.StyleType.ASSASSIN));

    // Combat Style Essence (crafting ingredient)
    public static final RegistryObject<Item> COMBAT_ESSENCE = ITEMS.register("combat_essence",
            () -> new Item(new Item.Properties().stacksTo(64)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        CombatStyles.LOGGER.info("Item Registry initialized with " + ITEMS.getEntries().size() + " items");
    }

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(BERSERKER_ELIXIR);
            event.accept(GUARDIAN_ELIXIR);
            event.accept(ASSASSIN_ELIXIR);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(COMBAT_ESSENCE);
        }
    }
}
