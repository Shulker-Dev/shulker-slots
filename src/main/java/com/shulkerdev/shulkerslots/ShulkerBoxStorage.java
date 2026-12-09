package com.shulkerdev.shulkerslots;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class ShulkerBoxStorage {

    public static final int SLOT_COUNT = 9;

    private static final Codec<List<ItemStack>> SLOTS_CODEC =
            ItemStack.OPTIONAL_CODEC.listOf()
                    .xmap(
                            ShulkerBoxStorage::normalizeSlots,
                            List::copyOf
                    );

    private static final StreamCodec<RegistryFriendlyByteBuf, List<ItemStack>>
            SLOTS_STREAM_CODEC = StreamCodec.of(
                    (buffer, slots) -> {
                        for (int i = 0; i < SLOT_COUNT; i++) {
                            ItemStack.OPTIONAL_STREAM_CODEC.encode(
                                    buffer, slots.get(i)
                            );
                        }
                    },
                    buffer -> {
                        List<ItemStack> slots = new ArrayList<>(SLOT_COUNT);

                        for (int i = 0; i < SLOT_COUNT; i++) {
                            slots.add(
                                    ItemStack.OPTIONAL_STREAM_CODEC.decode(buffer)
                            );
                        }

                        return List.copyOf(slots);
                    }
            );

    public static final AttachmentType<List<ItemStack>> SHULKER_BOXES =
            AttachmentRegistry.create(
                    Identifier.fromNamespaceAndPath(
                            ShulkerSlots.MOD_ID,
                            "shulker_boxes"
                    ),
                    builder -> builder
                            .initializer(ShulkerBoxStorage::createEmptySlots)
                            .persistent(SLOTS_CODEC)
                            .syncWith(
                                    SLOTS_STREAM_CODEC,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    private ShulkerBoxStorage() {
    }

    public static void initialize() {
        // Calling this method ensures the attachment is registered.
    }

    private static List<ItemStack> createEmptySlots() {
        List<ItemStack> slots = new ArrayList<>(SLOT_COUNT);

        for (int i = 0; i < SLOT_COUNT; i++) {
            slots.add(ItemStack.EMPTY);
        }

        return List.copyOf(slots);
    }

    private static List<ItemStack> normalizeSlots(List<ItemStack> savedSlots) {
        List<ItemStack> slots = new ArrayList<>(SLOT_COUNT);

        for (int i = 0; i < SLOT_COUNT; i++) {
            if (i < savedSlots.size()) {
                ItemStack stack = savedSlots.get(i);
                slots.add(stack.isEmpty() ? ItemStack.EMPTY : stack.copy());
            } else {
                slots.add(ItemStack.EMPTY);
            }
        }

        return List.copyOf(slots);
    }

    public static List<ItemStack> getSlots(Player player) {
        return normalizeSlots(
                player.getAttachedOrCreate(SHULKER_BOXES)
        );
    }

    public static ItemStack getSlot(Player player, int slot) {
        checkSlot(slot);

        ItemStack stack = player.getAttachedOrCreate(SHULKER_BOXES).get(slot);

        return stack.isEmpty() ? ItemStack.EMPTY : stack.copy();
    }

    public static boolean setSlot(Player player, int slot, ItemStack stack) {
        checkSlot(slot);

        if (!stack.isEmpty()
                && (!stack.is(ItemTags.SHULKER_BOXES) || stack.getCount() != 1)) {
            return false;
        }

        List<ItemStack> slots = new ArrayList<>(
                player.getAttachedOrCreate(SHULKER_BOXES)
        );

        slots.set(slot, stack.isEmpty() ? ItemStack.EMPTY : stack.copy());

        player.setAttached(SHULKER_BOXES, List.copyOf(slots));

        return true;
    }

    public static void clearSlot(Player player, int slot) {
        setSlot(player, slot, ItemStack.EMPTY);
    }

    private static void checkSlot(int slot) {
        if (slot < 0 || slot >= SLOT_COUNT) {
            throw new IndexOutOfBoundsException(
                    "Shulker slot must be between 0 and 8: " + slot
            );
        }
    }
}