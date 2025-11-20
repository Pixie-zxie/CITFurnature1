package rae.citfurnature.item;

import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import rae.citfurnature.block.ModBlocks;

public class ModItems {

    public static void register() {
        Registry.register(
                Registries.ITEM,
                Identifier.of("citfurnature", "stool1"),
                new BlockItem(ModBlocks.STOOL1, new Item.Settings())
        );
    }
}

