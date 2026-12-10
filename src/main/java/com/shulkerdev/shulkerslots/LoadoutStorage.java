package com.shulkerdev.shulkerslots;

import com.mojang.serialization.Codec;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class LoadoutStorage {

    public static final int INVENTORY_SIZE = 27;
    public static final int DEFAULT_LOADOUT = -1;

    private static final Codec<List<ItemStack>> INVENTORY_CODEC =
            ItemStack.OPTIONAL_CODEC.listOf()
                    .xmap(
                            LoadoutStorage::normalizeInventory,
                            List::copyOf
                    );

    public static final AttachmentType<List<ItemStack>> DEFAULT_INVENTORY =
            AttachmentRegistry.create(
                    Identifier.fromNamespaceAndPath(
                            ShulkerSlots.MOD_ID,
                            "default_inventory"
                    ),
                    builder -> builder
                            .initializer(LoadoutStorage::createEmptyInventory)
                            .persistent(INVENTORY_CODEC)
            );

    public static final AttachmentType<Integer> ACTIVE_SLOT =
            AttachmentRegistry.create(
                    Identifier.fromNamespaceAndPath(
                            ShulkerSlots.MOD_ID,
                            "active_slot"
                    ),
                    builder -> builder
                            .initializer(() -> DEFAULT_LOADOUT)
                            .persistent(Codec.intRange(-1, 8))
                            .copyOnDeath()
                            .syncWith(
                                    ByteBufCodecs.VAR_INT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    private LoadoutStorage() {
    }

    public static void initialize() {
        // Ensures both attachments are registered.
    }

    private static List<ItemStack> createEmptyInventory() {
        List<ItemStack> inventory = new ArrayList<>(INVENTORY_SIZE);

        for (int i = 0; i < INVENTORY_SIZE; i++) {
            inventory.add(ItemStack.EMPTY);
        }

        return List.copyOf(inventory);
    }

    private static List<ItemStack> normalizeInventory(
            List<ItemStack> savedInventory
    ) {
        List<ItemStack> inventory = new ArrayList<>(INVENTORY_SIZE);

        for (int i = 0; i < INVENTORY_SIZE; i++) {
            if (i < savedInventory.size()) {
                ItemStack stack = savedInventory.get(i);

                inventory.add(
                        stack.isEmpty()
                                ? ItemStack.EMPTY
                                : stack.copy()
                );
            } else {
                inventory.add(ItemStack.EMPTY);
            }
        }

        return List.copyOf(inventory);
    }

    public static int getActiveSlot(Player player) {
        return player.getAttachedOrCreate(ACTIVE_SLOT);
    }

    public static boolean hasActiveShulker(Player player) {
        return getActiveSlot(player) != DEFAULT_LOADOUT;
    }

    public static void setActiveSlot(Player player, int slot) {
        if (slot < DEFAULT_LOADOUT
                || slot >= ShulkerBoxStorage.SLOT_COUNT) {
            throw new IllegalArgumentException(
                    "Invalid active Shulker slot: " + slot
            );
        }

        player.setAttached(ACTIVE_SLOT, slot);
    }

    public static List<ItemStack> getDefaultInventory(Player player) {
        return normalizeInventory(
                player.getAttachedOrCreate(DEFAULT_INVENTORY)
        );
    }

    public static void setDefaultInventory(
            Player player,
            List<ItemStack> inventory
    ) {
        if (inventory.size() != INVENTORY_SIZE) {
            throw new IllegalArgumentException(
                    "Default inventory must contain exactly 27 slots"
            );
        }

        player.setAttached(
                DEFAULT_INVENTORY,
                normalizeInventory(inventory)
        );
    }

    public static void clearDefaultInventory(Player player) {
        player.setAttached(
                DEFAULT_INVENTORY,
                createEmptyInventory()
        );
    }
}