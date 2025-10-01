package com.simplemod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Blocks;

public class SimpleMod implements ModInitializer {

    public static final Block MESSAGE_BLOCK = new MessageBlock(
            FabricBlockSettings.copyOf(Blocks.STONE)
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, new Identifier("simplemod", "message_block"), MESSAGE_BLOCK);
        Registry.register(Registries.ITEM, new Identifier("simplemod", "message_block"), new BlockItem(MESSAGE_BLOCK, new Item.Settings()));
    }
}