package rae.citfurnature.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block STOOL1 = new Block(
            FabricBlockSettings.create().strength(1f)
    );

    public static void register() {
        Registry.register(
                Registries.BLOCK,
                Identifier.of("citfurnature", "stool1"),
                STOOL1
        );
    }
}
