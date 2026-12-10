package com.shulkerdev.shulkerslots;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public final class ShulkerInsertionHandler {

    private static final int SHULKER_SIZE = 27;

    private static final boolean EASY_SHULKERS_LOADED =
            FabricLoader.getInstance()
                    .isModLoaded("easyshulkerboxes");

    private ShulkerInsertionHandler() {
    }

    public static boolean isEnabled() {
        return EASY_SHULKERS_LOADED;
    }

    public static boolean insert(
            ServerPlayer player,
            AbstractContainerMenu menu,
            int slotIndex
    ) {
        if (!isEnabled()) {
            return false;
        }

        if (player.containerMenu != menu) {
            return false;
        }

        if (slotIndex < 0
                || slotIndex >= ShulkerBoxStorage.SLOT_COUNT) {
            return false;
        }

        // Never modify the currently active Shulker.
        if (LoadoutStorage.getActiveSlot(player) == slotIndex) {
            return false;
        }

        ItemStack carried = menu.getCarried();

        if (carried.isEmpty()) {
            return false;
        }

        // Prevent nested Shulkers and incompatible items.
        if (carried.is(ItemTags.SHULKER_BOXES)
                || !carried.getItem()
                        .canFitInsideContainerItems()) {
            return false;
        }

        ItemStack box =
                ShulkerBoxStorage.getSlot(player, slotIndex);

        if (box.isEmpty()
                || !box.is(ItemTags.SHULKER_BOXES)
                || box.getCount() != 1) {
            return false;
        }

        ItemContainerContents contents =
                box.getOrDefault(
                        DataComponents.CONTAINER,
                        ItemContainerContents.EMPTY
                );

        NonNullList<ItemStack> inventory =
                NonNullList.withSize(
                        SHULKER_SIZE,
                        ItemStack.EMPTY
                );

        contents.copyInto(inventory);

        int itemCount = 0;
        for (ItemStack stack : inventory) {
            if (!stack.isEmpty()) {
                itemCount++;
            }
        }

        if (itemCount > SHULKER_SIZE) {
            return false;
        }

        // Work exclusively with independent copies.
        for (int i = 0; i < SHULKER_SIZE; i++) {
            ItemStack stack = inventory.get(i);

            if (!stack.isEmpty()) {
                inventory.set(i, stack.copy());
            }
        }

        ItemStack remaining = carried.copy();

        // Merge with matching existing stacks first.
        for (int i = 0; i < SHULKER_SIZE; i++) {

            if (remaining.isEmpty()) {
                break;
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

        // Fill empty Shulker inventory slots.
        for (int i = 0; i < SHULKER_SIZE; i++) {

            if (remaining.isEmpty()) {
                break;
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

        int insertedCount =
                carried.getCount() - remaining.getCount();

        // Nothing fits. Leave the cursor untouched.
        if (insertedCount <= 0) {
            return false;
        }

        box.set(
                DataComponents.CONTAINER,
                ItemContainerContents.fromItems(inventory)
        );

        // Commit the updated box before modifying the cursor.
        if (!ShulkerBoxStorage.setSlot(
                player,
                slotIndex,
                box
        )) {
            return false;
        }

        menu.setCarried(
                remaining.isEmpty()
                        ? ItemStack.EMPTY
                        : remaining
        );

        player.getInventory().setChanged();
        menu.broadcastChanges();

        return true;
    }
}