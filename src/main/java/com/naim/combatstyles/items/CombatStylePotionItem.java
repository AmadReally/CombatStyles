package com.naim.combatstyles.items;

import com.naim.combatstyles.skills.SkillRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/**
 * Drinkable potion item that applies combat style effects
 */
public class CombatStylePotionItem extends Item {

    public enum StyleType {
        BERSERKER,
        GUARDIAN,
        ASSASSIN
    }

    private final StyleType styleType;

    public CombatStylePotionItem(Properties properties, StyleType styleType) {
        super(properties);
        this.styleType = styleType;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32; // Same as regular potions
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide && entity instanceof Player player) {
            // Apply the appropriate effect based on style type
            int duration = 600; // 30 seconds (600 ticks)
            int amplifier = 0;

            switch (styleType) {
                case BERSERKER:
                    player.addEffect(new MobEffectInstance(
                            SkillRegistry.BERSERKER_RAGE.get(), duration, amplifier));
                    break;
                case GUARDIAN:
                    player.addEffect(new MobEffectInstance(
                            SkillRegistry.GUARDIAN_STANCE.get(), duration, amplifier));
                    break;
                case ASSASSIN:
                    player.addEffect(new MobEffectInstance(
                            SkillRegistry.ASSASSIN_SHADOW.get(), duration, amplifier));
                    break;
            }

            // Play drinking sound
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 1.0F, 1.0F);

            // Consume the item
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return stack;
    }

    public StyleType getStyleType() {
        return styleType;
    }
}

// Helper class for item usage
class ItemUtils {
    public static InteractionResultHolder<ItemStack> startUsingInstantly(Level level, Player player,
            InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }
}
