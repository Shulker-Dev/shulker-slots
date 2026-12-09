package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.ShulkerBoxStorage;
import com.shulkerdev.shulkerslots.ShulkerContainer;
import com.shulkerdev.shulkerslots.ShulkerSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void shulkerslots$addSlots(
            Inventory inventory,
            boolean active,
            Player owner,
            CallbackInfo ci
    ) {
        ShulkerContainer container = new ShulkerContainer(owner);

        InventoryMenuAccessor menu =
                (InventoryMenuAccessor) this;

        for (int i = 0; i < ShulkerBoxStorage.SLOT_COUNT; i++) {
            menu.shulkerslots$addSlot(
                    new ShulkerSlot(
                            container,
                            i,
                            8 + i * 18,
                            -21
                    )
            );
        }
    }

    @Inject(
            method = "quickMoveStack",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$preventQuickMove(
            Player player,
            int slotIndex,
            CallbackInfoReturnable<ItemStack> cir
    ) {
        if (slotIndex >= 46 && slotIndex < 55) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
}