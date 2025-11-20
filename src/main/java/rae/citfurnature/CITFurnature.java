package rae.citfurnature;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rae.citfurnature.block.ModBlocks;
import rae.citfurnature.item.ModItems;

public class CITFurnature implements ModInitializer {

    public static final String MOD_ID = "citfurnature"; // IMPORTANT: no dash!
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("CIT Furniture Mod initializing!");

        ModBlocks.register();
        ModItems.register();
    }
}