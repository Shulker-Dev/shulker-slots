
package com.shulkerdev.shulkerslots;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShulkerSlots implements ModInitializer {

    public static final String MOD_ID = "shulkerslots";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ShulkerBoxStorage.initialize();
        LoadoutStorage.initialize();

        LOGGER.info("Shulker Slots initialized!");
    }
}
