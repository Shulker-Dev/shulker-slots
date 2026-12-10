
package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.LoadoutStorage;
import com.shulkerdev.shulkerslots.ShulkerBoxStorage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {

    private static final Identifier SHULKERSLOTS_SELECTION_SPRITE =
            Identifier.fromNamespaceAndPath(
                    "minecraft",
                    "hud/hotbar_selection"
            );

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void shulkerslots$renderBackgrounds(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        InventoryScreen screen = (InventoryScreen) (Object) this;

        InventoryScreenAccessor accessor =
                (InventoryScreenAccessor) screen;

        int startX = accessor.shulkerslots$getLeftPos() + 7;
        int slotY = accessor.shulkerslots$getTopPos() - 22;

        // Render all nine Shulker slot backgrounds.
        for (int i = 0; i < ShulkerBoxStorage.SLOT_COUNT; i++) {
            int x = startX + i * 18;

            graphics.fill(
                    x, slotY,
                    x + 18, slotY + 18,
                    0xFF8B8B8B
            );

            graphics.fill(
                    x + 1, slotY + 1,
                    x + 17, slotY + 17,
                    0xFF373737
            );
        }

        // Read the synchronized active loadout.
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            return;
        }

        int activeSlot =
                LoadoutStorage.getActiveSlot(minecraft.player);

        if (activeSlot < 0
                || activeSlot >= ShulkerBoxStorage.SLOT_COUNT) {
            return;
        }

        int activeX = startX + activeSlot * 18;

        // Reuse Minecraft's native hotbar selection sprite.
        // Resource packs automatically override this texture.
        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                SHULKERSLOTS_SELECTION_SPRITE,
                activeX - 3,
                slotY - 3,
                24,
                23
        );
    }
}
