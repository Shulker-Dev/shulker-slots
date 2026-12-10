
package com.shulkerdev.shulkerslots.mixin;

import com.shulkerdev.shulkerslots.DeathManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerRespawnMixin {

    @Inject(
            method = "restoreFrom",
            at = @At("TAIL")
    )
    private void shulkerslots$restoreCustomInventory(
            ServerPlayer oldPlayer,
            boolean alive,
            CallbackInfo ci
    ) {
        ServerPlayer newPlayer = (ServerPlayer) (Object) this;

        boolean keepInventory = newPlayer.level()
                .getGameRules()
                .get(GameRules.KEEP_INVENTORY);

        if (alive || keepInventory || oldPlayer.isSpectator()) {

            DeathManager.restoreCustomInventory(
                    oldPlayer,
                    newPlayer
            );
        }
    }
}
