
package com.shulkerdev.shulkerslots;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;

public final class DeathManager {

    private DeathManager() {
    }

    public static void dropCustomInventory(ServerPlayer player) {

        // Drop all dedicated Shulker Boxes.
        for (int i = 0; i < ShulkerBoxStorage.SLOT_COUNT; i++) {

            ItemStack stack = ShulkerBoxStorage.getSlot(player, i);

            dropStack(player, stack);

            ShulkerBoxStorage.clearSlot(player, i);
        }

        // Drop the backed-up default inventory.
        for (ItemStack stack : LoadoutStorage.getDefaultInventory(player)) {
            dropStack(player, stack);
        }

        // Reset custom inventory state.
        LoadoutStorage.clearDefaultInventory(player);

        LoadoutStorage.setActiveSlot(
                player,
                LoadoutStorage.DEFAULT_LOADOUT
        );
    }

    public static void restoreCustomInventory(
            ServerPlayer oldPlayer,
            ServerPlayer newPlayer
    ) {
        // Copy all dedicated Shulker Boxes.
        for (int i = 0; i < ShulkerBoxStorage.SLOT_COUNT; i++) {

            ShulkerBoxStorage.setSlot(
                    newPlayer,
                    i,
                    ShulkerBoxStorage.getSlot(oldPlayer, i)
            );
        }

        // Restore the original inventory backup.
        LoadoutStorage.setDefaultInventory(
                newPlayer,
                LoadoutStorage.getDefaultInventory(oldPlayer)
        );

        // Restore the active loadout selection.
        LoadoutStorage.setActiveSlot(
                newPlayer,
                LoadoutStorage.getActiveSlot(oldPlayer)
        );
    }

    private static void dropStack(
            ServerPlayer player,
            ItemStack stack
    ) {
        if (stack.isEmpty()) {
            return;
        }

        // Respect vanilla Curse of Vanishing behavior.
        if (EnchantmentHelper.has(
                stack,
                EnchantmentEffectComponents.PREVENT_EQUIPMENT_DROP
        )) {
            return;
        }

        player.spawnAtLocation(player.level(), stack.copy());
    }
}
