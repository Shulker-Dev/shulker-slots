package com.shulkerdev.shulkerslots;

import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.ArrayList;
import java.util.List;

public final class LoadoutManager {

    private static final int MAIN_INVENTORY_START = 9;
    private static final int MAIN_INVENTORY_SIZE = 27;

    private LoadoutManager() {
    }

    public static boolean switchLoadout(
            ServerPlayer player,
            int requestedSlot
    ) {
        if (requestedSlot < 0
                || requestedSlot >= ShulkerBoxStorage.SLOT_COUNT) {
            return false;
        }

        int activeSlot = LoadoutStorage.getActiveSlot(player);

        int targetSlot = requestedSlot == activeSlot
                ? LoadoutStorage.DEFAULT_LOADOUT
                : requestedSlot;

        ItemStack outgoingBox = ItemStack.EMPTY;
        ItemStack incomingBox = ItemStack.EMPTY;

        // Validate the currently active Shulker.
        if (activeSlot != LoadoutStorage.DEFAULT_LOADOUT) {
            outgoingBox = ShulkerBoxStorage.getSlot(
                    player,
                    activeSlot
            );

            if (!isValidShulker(outgoingBox)) {
                return false;
            }

            ItemContainerContents contents =
                    outgoingBox.getOrDefault(
                            DataComponents.CONTAINER,
                            ItemContainerContents.EMPTY
                    );

            if (!contents.equals(ItemContainerContents.EMPTY)) {
                return false;
            }
        }

        List<ItemStack> defaultInventory = copyInventory(
                LoadoutStorage.getDefaultInventory(player)
        );

        List<ItemStack> incomingInventory;

        // Validate and extract the requested loadout.
        if (targetSlot == LoadoutStorage.DEFAULT_LOADOUT) {
            incomingInventory = defaultInventory;
        } else {
            incomingBox = ShulkerBoxStorage.getSlot(
                    player,
                    targetSlot
            );

            if (!isValidShulker(incomingBox)) {
                return false;
            }

            ItemContainerContents contents =
                    incomingBox.getOrDefault(
                            DataComponents.CONTAINER,
                            ItemContainerContents.EMPTY
                    );

            NonNullList<ItemStack> extracted =
                    NonNullList.withSize(
                            MAIN_INVENTORY_SIZE,
                            ItemStack.EMPTY
                    );

            contents.copyInto(extracted);

            int itemCount = 0;
            for (ItemStack stack : extracted) {
                if (!stack.isEmpty()) {
                    itemCount++;
                }
            }

            if (itemCount > MAIN_INVENTORY_SIZE) {
                return false;
            }

            incomingInventory = copyInventory(extracted);
        }

        List<ItemStack> outgoingInventory =
                captureMainInventory(player);

        List<ItemStack> overflowItems = new ArrayList<>();

        // Prevent incompatible items from entering a Shulker.
        if (activeSlot != LoadoutStorage.DEFAULT_LOADOUT) {

            for (int i = 0; i < MAIN_INVENTORY_SIZE; i++) {

                ItemStack stack = outgoingInventory.get(i);

                if (stack.isEmpty()) {
                    continue;
                }

                boolean incompatible =
                        stack.is(ItemTags.SHULKER_BOXES)
                        || !stack.getItem()
                                .canFitInsideContainerItems();

                if (!incompatible) {
                    continue;
                }

                // Remove incompatible items from the outgoing
                // Shulker inventory.
                outgoingInventory.set(i, ItemStack.EMPTY);

                // Transfer them into the backed-up default
                // inventory, collecting any overflow.
                ItemStack remainder = insertIntoDefaultInventory(
                        defaultInventory,
                        stack
                );

                if (!remainder.isEmpty()) {
                    overflowItems.add(remainder);
                }
            }

            outgoingBox.set(
                    DataComponents.CONTAINER,
                    ItemContainerContents.fromItems(
                            outgoingInventory
                    )
            );
        }

        // The active Shulker remains empty while equipped.
        if (targetSlot != LoadoutStorage.DEFAULT_LOADOUT) {
            incomingBox.set(
                    DataComponents.CONTAINER,
                    ItemContainerContents.EMPTY
            );
        }

        // Save the outgoing loadout.
        if (activeSlot == LoadoutStorage.DEFAULT_LOADOUT) {
            LoadoutStorage.setDefaultInventory(
                    player,
                    outgoingInventory
            );
        } else {
            ShulkerBoxStorage.setSlot(
                    player,
                    activeSlot,
                    outgoingBox
            );

            LoadoutStorage.setDefaultInventory(
                    player,
                    defaultInventory
            );
        }

        // Prepare the incoming loadout.
        if (targetSlot == LoadoutStorage.DEFAULT_LOADOUT) {
            LoadoutStorage.clearDefaultInventory(player);
        } else {
            ShulkerBoxStorage.setSlot(
                    player,
                    targetSlot,
                    incomingBox
            );
        }

        // Complete the inventory switch.
        applyMainInventory(player, incomingInventory);

        LoadoutStorage.setActiveSlot(player, targetSlot);

        player.getInventory().setChanged();
        player.inventoryMenu.broadcastChanges();

        // Drop overflow only after the switch is complete.
        for (ItemStack stack : overflowItems) {
            player.spawnAtLocation(
                    player.level(),
                    stack.copy()
            );
        }

        return true;
    }

    private static ItemStack insertIntoDefaultInventory(
            List<ItemStack> inventory,
            ItemStack stack
    ) {
        ItemStack remaining = stack.copy();

        // Merge with compatible existing stacks first.
        for (int i = 0; i < inventory.size(); i++) {

            if (remaining.isEmpty()) {
                return ItemStack.EMPTY;
            }

            ItemStack existing = inventory.get(i);

            if (existing.isEmpty()) {
                continue;
            }

            if (!ItemStack.isSameItemSameComponents(
                    existing,
                    remaining
            )) {
                continue;
            }

            int availableSpace =
                    existing.getMaxStackSize()
- existing.getCount();

            if (availableSpace <= 0) {
                continue;
            }

            int transferCount = Math.min(
                    availableSpace,
                    remaining.getCount()
            );

            existing.grow(transferCount);
            remaining.shrink(transferCount);
        }

        // Fill empty default inventory slots.
        for (int i = 0; i < inventory.size(); i++) {

            if (remaining.isEmpty()) {
                return ItemStack.EMPTY;
            }

            if (!inventory.get(i).isEmpty()) {
                continue;
            }

            int transferCount = Math.min(
                    remaining.getMaxStackSize(),
                    remaining.getCount()
            );

            inventory.set(
                    i,
                    remaining.split(transferCount)
            );
        }

        // Anything that does not fit becomes overflow.
        return remaining.isEmpty()
                ? ItemStack.EMPTY
                : remaining;
    }

    private static boolean isValidShulker(ItemStack stack) {
        return !stack.isEmpty()
                && stack.is(ItemTags.SHULKER_BOXES)
                && stack.getCount() == 1;
    }

    private static List<ItemStack> captureMainInventory(
            ServerPlayer player
    ) {
        Inventory inventory = player.getInventory();

        List<ItemStack> captured =
                new ArrayList<>(MAIN_INVENTORY_SIZE);

        for (int i = 0; i < MAIN_INVENTORY_SIZE; i++) {

            ItemStack stack = inventory.getItem(
                    MAIN_INVENTORY_START + i
            );

            captured.add(
                    stack.isEmpty()
                            ? ItemStack.EMPTY
                            : stack.copy()
            );
        }

        return captured;
    }

    private static void applyMainInventory(
            ServerPlayer player,
            List<ItemStack> contents
    ) {
        if (contents.size() != MAIN_INVENTORY_SIZE) {
            throw new IllegalArgumentException(
                    "Loadout must contain exactly 27 slots"
            );
        }

        Inventory inventory = player.getInventory();

        for (int i = 0; i < MAIN_INVENTORY_SIZE; i++) {

            ItemStack stack = contents.get(i);

            inventory.setItem(
                    MAIN_INVENTORY_START + i,
                    stack.isEmpty()
                            ? ItemStack.EMPTY
                            : stack.copy()
            );
        }
    }

    private static List<ItemStack> copyInventory(
            List<ItemStack> contents
    ) {
        List<ItemStack> copied =
                new ArrayList<>(contents.size());

        for (ItemStack stack : contents) {
            copied.add(
                    stack.isEmpty()
                            ? ItemStack.EMPTY
                            : stack.copy()
            );
        }

        return copied;
    }
}