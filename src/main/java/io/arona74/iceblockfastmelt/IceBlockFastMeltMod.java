package io.arona74.iceblockfastmelt;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IceBlockFastMeltMod implements ModInitializer {
    public static final String MOD_ID = "iceblockfastmelt";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("Ice Block Fast Melt Mod initialized!");
    }
}