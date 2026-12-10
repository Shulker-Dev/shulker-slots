
package com.shulkerdev.shulkerslots.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerMenu.class)
public interface InventoryMenuAccessor {

    @Invoker("addSlot")
    Slot shulkerslots$addSlot(Slot slot);

    @Invoker("moveItemStackTo")
    boolean shulkerslots$moveItemStackTo(
            ItemStack stack,
            int startIndex,
            int endIndex,
            boolean fromLast
    );
}
