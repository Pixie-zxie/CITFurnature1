package rae.citfurnature.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import rae.citfurnature.block.ModBlocks;

public class ModItemGroups {

    public static final ItemGroup CIT_FURNITURE = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModBlocks.STOOL1))
            .build(); // no arguments
}
