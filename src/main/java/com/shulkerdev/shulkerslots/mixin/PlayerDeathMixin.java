
package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.DeathManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerDeathMixin {

    @Inject(
            method = "dropEquipment",
            at = @At("TAIL")
    )
    private void shulkerslots$dropCustomInventory(
            ServerLevel level,
            CallbackInfo ci
    ) {
        if (!((Object) this instanceof ServerPlayer player)) {
            return;
        }

        if (level.getGameRules().get(GameRules.KEEP_INVENTORY)) {
            return;
        }

        DeathManager.dropCustomInventory(player);
    }
}
