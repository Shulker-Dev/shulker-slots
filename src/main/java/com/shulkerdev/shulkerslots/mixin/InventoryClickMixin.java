package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.ShulkerBoxStorage;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractRecipeBookScreen.class)
public abstract class InventoryClickMixin {

    @Inject(
            method = "hasClickedOutside",
            at = @At("HEAD"),
            cancellable = true
    )
    private void shulkerslots$includeExtraSlots(
            double mouseX,
            double mouseY,
            int left,
            int top,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!((Object) this instanceof InventoryScreen)) {
            return;
        }

        int startX = left + 7;
        int startY = top - 22;
        int endX = startX + ShulkerBoxStorage.SLOT_COUNT * 18;
        int endY = startY + 18;

        if (mouseX >= startX && mouseX < endX
                && mouseY >= startY && mouseY < endY) {
            cir.setReturnValue(false);
        }
    }
}