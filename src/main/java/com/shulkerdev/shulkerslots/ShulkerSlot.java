
package com.shulkerdev.shulkerslots;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class ShulkerSlot extends Slot {

    private final int shulkerIndex;

    public ShulkerSlot(
            ShulkerContainer container,
            int index,
            int x,
            int y
    ) {
        super(container, index, x, y);

        this.shulkerIndex = index;
    }

    public int getShulkerIndex() {
        return shulkerIndex;
    }

    public boolean isActive(Player player) {
        return LoadoutStorage.getActiveSlot(player)
                == shulkerIndex;
    }

    @Override
    public boolean mayPickup(Player player) {
        return !isActive(player)
                && super.mayPickup(player);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return !stack.isEmpty()
                && stack.is(ItemTags.SHULKER_BOXES);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }
}
