package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Subtopic: item-use methods and functional interfaces. Each registered item
// stores a small executable action that applies one Java topic in the game.
public class JavaTopicDemoItem extends Item {
    private final String displayName;
    private final DemoAction action;

    public JavaTopicDemoItem(String displayName, DemoAction action, Properties properties) {
        super(properties.stacksTo(1));
        this.displayName = displayName;
        this.action = action;
    }

    // Keep each item's name readable without requiring a translation for every demo ID.
    @Override
    public Component getName(ItemStack stack) {
        return Component.literal(this.displayName);
    }

    // Item use is routed through Minecraft's normal client/server interaction system.
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel serverLevel) {
            ItemStack stack = player.getItemInHand(hand);
            this.action.execute(serverLevel, player);
            // Only the durability lesson item has a damage component, so only it loses durability here.
            if (stack.isDamageableItem()) {
                stack.hurtAndBreak(1, serverLevel, player,
                        brokenItem -> player.sendSystemMessage(Component.literal("Demo tool broke: " + brokenItem)));
            }
        }
        return InteractionResult.SUCCESS;
    }

    // A functional interface lets every registered demo item provide its own behavior.
    @FunctionalInterface
    public interface DemoAction {
        void execute(ServerLevel level, Player player);
    }
}
