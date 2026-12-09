package com.shulkerdev.shulkerslots;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ShulkerContainer implements Container {

    private final Player owner;

    public ShulkerContainer(Player owner) {
        this.owner = owner;
    }

    @Override
    public int getContainerSize() {
        return ShulkerBoxStorage.SLOT_COUNT;
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < getContainerSize(); i++) {
            if (!getItem(i).isEmpty()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        return ShulkerBoxStorage.getSlot(owner, slot);
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        if (count <= 0) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = getItem(slot);

        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }

        ItemStack removed = stack.split(count);

        ShulkerBoxStorage.setSlot(owner, slot, stack);

        return removed;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        ItemStack stack = getItem(slot);

        if (!stack.isEmpty()) {
            ShulkerBoxStorage.clearSlot(owner, slot);
        }

        return stack;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (stack.isEmpty() || canPlaceItem(slot, stack)) {
            ShulkerBoxStorage.setSlot(owner, slot, stack);
        }
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return !stack.isEmpty()
                && stack.is(ItemTags.SHULKER_BOXES)
                && stack.getCount() == 1;
    }

    @Override
    public void setChanged() {
        // Storage changes are committed through the attachment API.
    }

    @Override
    public boolean stillValid(Player player) {
        return player == owner;
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < getContainerSize(); i++) {
            ShulkerBoxStorage.clearSlot(owner, i);
        }
    }
}