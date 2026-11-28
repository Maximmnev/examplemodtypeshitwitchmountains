package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Subtopic: Java classes, methods, and event-driven interactions. A card is a
// visible in-game object whose use event presents one small programming lesson.
public class JavaLessonCardItem extends Item {
    public JavaLessonCardItem(Properties properties) {
        super(properties);
    }

    // Right-clicking a named lesson card prints its Java snippet and Minecraft example.
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        JavaLesson lesson = JavaLessonCatalog.findLesson(stack);
        if (lesson == null) {
            return InteractionResult.PASS;
        }

        // Send lesson text from the logical server so multiplayer clients receive it consistently.
        if (!level.isClientSide()) {
            player.sendSystemMessage(
                    Component.literal("Section " + lesson.sectionNumber() + ": " + lesson.sectionTitle()
                            + " — " + lesson.subtopic()));
            player.sendSystemMessage(Component.literal("Java: " + lesson.javaExample()));
            player.sendSystemMessage(Component.literal("Minecraft: " + lesson.minecraftExample()));
        }
        return InteractionResult.SUCCESS;
    }
}
