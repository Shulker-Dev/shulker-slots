package com.shulkerdev.shulkerslots.mixin;

import net.minecraft.core.NonNullList;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeInventoryMixin {

    @Redirect(
            method = "selectTab",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/NonNullList;size()I"
            )
    )
    private int shulkerslots$limitCreativeSlots(
            NonNullList<?> slots
    ) {
        return Math.min(slots.size(), 46);
    }

    @Redirect(
            method = "slotClicked",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/NonNullList;size()I"
            )
    )
    private int shulkerslots$protectStoredBoxes(
            NonNullList<?> items
    ) {
        return Math.min(items.size(), 46);
    }
}