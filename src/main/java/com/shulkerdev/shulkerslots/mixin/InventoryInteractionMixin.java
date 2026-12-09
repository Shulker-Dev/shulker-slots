
package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.LoadoutManager;
import com.shulkerdev.shulkerslots.ShulkerSlot;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerMenu.class)
public abstract class InventoryInteractionMixin {

    @Inject(
            method = "clicked",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$handleClick(
            int slotIndex,
            int button,
            ContainerInput input,
            Player player,
            CallbackInfo ci
    ) {
        AbstractContainerMenu menu =
                (AbstractContainerMenu) (Object) this;

        if (!(menu instanceof InventoryMenu)) {
            return;
        }

        if (slotIndex < 0 || slotIndex >= menu.slots.size()) {
            return;
        }

        Slot slot = menu.getSlot(slotIndex);

        if (!(slot instanceof ShulkerSlot shulkerSlot)) {
            return;
        }

        // Right-click with an empty cursor switches loadouts.
        if (input == ContainerInput.PICKUP
                && button == 1
                && menu.getCarried().isEmpty()
                && !slot.getItem().isEmpty()) {

            if (player instanceof ServerPlayer serverPlayer
                    && serverPlayer.containerMenu == menu) {

                LoadoutManager.switchLoadout(
                        serverPlayer,
                        shulkerSlot.getShulkerIndex()
                );
            }

            ci.cancel();
            return;
        }

        // Active Shulker Boxes cannot be moved or replaced.
        if (shulkerSlot.isActive(player)) {
            ci.cancel();
            return;
        }

        // Prevent cursor-based modification of equipped boxes.
        if (input == ContainerInput.PICKUP
                && button == 1
                && !menu.getCarried().isEmpty()
                && !slot.getItem().isEmpty()) {
            ci.cancel();
            return;
        }

        // Restrict advanced interactions.
        if (input != ContainerInput.PICKUP) {
            ci.cancel();
        }
    }

    @Inject(
            method = "tryItemClickBehaviourOverride",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$preventItemOverrides(
            Player player,
            ClickAction clickAction,
            Slot slot,
            ItemStack clicked,
            ItemStack carried,
            CallbackInfoReturnable<Boolean> cir
    ) {
        // Dedicated slots use attachment-backed defensive copies.
        // External item-click overrides must not modify those copies.
        if (slot instanceof ShulkerSlot) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "canDragTo",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$preventDragging(
            Slot slot,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (slot instanceof ShulkerSlot) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "canTakeItemForPickAll",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$preventCollecting(
            ItemStack stack,
            Slot slot,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (slot instanceof ShulkerSlot) {
            cir.setReturnValue(false);
        }
    }
}
