package com.realisticbutchery.registry;

import com.realisticbutchery.RealisticButchery;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, RealisticButchery.MOD_ID);

    public static final RegistryObject<Block> CUTTING_BOARD_BLOCK = registerBlock("cutting_board_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("cutting_board_block"))
                    .mapColor(MapColor.WOOD)
                    .strength(1.5f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()));

    public static final RegistryObject<Block> STOVE = registerBlock("stove",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("stove"))
                    .mapColor(MapColor.METAL)
                    .strength(3.5f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> OVEN = registerBlock("oven",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("oven"))
                    .mapColor(MapColor.METAL)
                    .strength(3.5f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> PREP_TABLE = registerBlock("prep_table",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("prep_table"))
                    .mapColor(MapColor.WOOD)
                    .strength(2.0f)
                    .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> MEAT_HOOK = registerBlock("meat_hook",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("meat_hook"))
                    .mapColor(MapColor.METAL)
                    .strength(2.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion()));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registered = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties().setId(ModItems.ITEMS.key(name))));
        return registered;
    }
}
