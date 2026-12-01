package com.realisticbutchery.registry;

import com.realisticbutchery.RealisticButchery;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RealisticButchery.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BUTCHERY_TAB = CREATIVE_MODE_TABS.register("butchery_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.BUTCHER_KNIFE.get()))
                    .title(Component.translatable("itemGroup.realisticbutchery.butchery"))
                    .displayItems((parameters, output) -> {
                        // Tools
                        output.accept(ModItems.BUTCHER_KNIFE.get());
                        output.accept(ModItems.SKINNING_KNIFE.get());
                        output.accept(ModItems.CLEAVER.get());
                        output.accept(ModItems.BONING_KNIFE.get());
                        output.accept(ModItems.CUTTING_BOARD.get());
                        output.accept(ModItems.WOODEN_SPOON.get());
                        output.accept(ModItems.FRYING_PAN.get());
                        output.accept(ModItems.COOKING_POT.get());

                        // Blocks
                        output.accept(ModBlocks.CUTTING_BOARD_BLOCK.get());
                        output.accept(ModBlocks.STOVE.get());
                        output.accept(ModBlocks.OVEN.get());
                        output.accept(ModBlocks.PREP_TABLE.get());
                        output.accept(ModBlocks.MEAT_HOOK.get());

                        // Cow
                        output.accept(ModItems.RAW_BEEF_LIVER.get());
                        output.accept(ModItems.COOKED_BEEF_LIVER.get());
                        output.accept(ModItems.RAW_BEEF_HEART.get());
                        output.accept(ModItems.COOKED_BEEF_HEART.get());
                        output.accept(ModItems.RAW_BEEF_BRAIN.get());
                        output.accept(ModItems.COOKED_BEEF_BRAIN.get());
                        output.accept(ModItems.RAW_BEEF_KIDNEY.get());
                        output.accept(ModItems.COOKED_BEEF_KIDNEY.get());
                        output.accept(ModItems.RAW_BEEF_TONGUE.get());
                        output.accept(ModItems.COOKED_BEEF_TONGUE.get());
                        output.accept(ModItems.RAW_BEEF_RIBS.get());
                        output.accept(ModItems.COOKED_BEEF_RIBS.get());
                        output.accept(ModItems.RAW_BEEF_BRISKET.get());
                        output.accept(ModItems.COOKED_BEEF_BRISKET.get());
                        output.accept(ModItems.RAW_GROUND_BEEF.get());
                        output.accept(ModItems.COOKED_GROUND_BEEF.get());
                        output.accept(ModItems.BEEF_HIDE.get());
                        output.accept(ModItems.COW_BLOOD.get());
                        output.accept(ModItems.COW_BONES.get());
                        output.accept(ModItems.COW_FAT.get());
                        output.accept(ModItems.COW_INTESTINES.get());

                        // Pig
                        output.accept(ModItems.RAW_PORK_LIVER.get());
                        output.accept(ModItems.COOKED_PORK_LIVER.get());
                        output.accept(ModItems.RAW_PORK_HEART.get());
                        output.accept(ModItems.COOKED_PORK_HEART.get());
                        output.accept(ModItems.RAW_PORK_BRAIN.get());
                        output.accept(ModItems.COOKED_PORK_BRAIN.get());
                        output.accept(ModItems.RAW_PORK_BELLY.get());
                        output.accept(ModItems.COOKED_BACON.get());
                        output.accept(ModItems.RAW_PORK_RIBS.get());
                        output.accept(ModItems.COOKED_PORK_RIBS.get());
                        output.accept(ModItems.RAW_GROUND_PORK.get());
                        output.accept(ModItems.COOKED_GROUND_PORK.get());
                        output.accept(ModItems.PIG_HIDE.get());
                        output.accept(ModItems.PIG_BLOOD.get());
                        output.accept(ModItems.PIG_FAT.get());
                        output.accept(ModItems.PIG_INTESTINES.get());

                        // Chicken
                        output.accept(ModItems.RAW_CHICKEN_LIVER.get());
                        output.accept(ModItems.COOKED_CHICKEN_LIVER.get());
                        output.accept(ModItems.RAW_CHICKEN_HEART.get());
                        output.accept(ModItems.COOKED_CHICKEN_HEART.get());
                        output.accept(ModItems.RAW_CHICKEN_GIZZARD.get());
                        output.accept(ModItems.COOKED_CHICKEN_GIZZARD.get());
                        output.accept(ModItems.RAW_CHICKEN_WINGS.get());
                        output.accept(ModItems.COOKED_CHICKEN_WINGS.get());
                        output.accept(ModItems.RAW_CHICKEN_THIGHS.get());
                        output.accept(ModItems.COOKED_CHICKEN_THIGHS.get());
                        output.accept(ModItems.CHICKEN_FEATHERS_BUNDLE.get());
                        output.accept(ModItems.CHICKEN_BLOOD.get());

                        // Sheep
                        output.accept(ModItems.RAW_MUTTON_LIVER.get());
                        output.accept(ModItems.COOKED_MUTTON_LIVER.get());
                        output.accept(ModItems.RAW_MUTTON_HEART.get());
                        output.accept(ModItems.COOKED_MUTTON_HEART.get());
                        output.accept(ModItems.RAW_LAMB_RIBS.get());
                        output.accept(ModItems.COOKED_LAMB_RIBS.get());
                        output.accept(ModItems.SHEEP_HIDE.get());
                        output.accept(ModItems.SHEEP_BLOOD.get());

                        // Processed foods
                        output.accept(ModItems.RAW_SAUSAGE.get());
                        output.accept(ModItems.COOKED_SAUSAGE.get());
                        output.accept(ModItems.BLOOD_SAUSAGE.get());
                        output.accept(ModItems.LIVER_PATE.get());
                        output.accept(ModItems.BONE_BROTH.get());
                        output.accept(ModItems.STEAK_AND_KIDNEY_PIE.get());
                        output.accept(ModItems.MEAT_STEW.get());
                        output.accept(ModItems.FRIED_BRAINS.get());
                        output.accept(ModItems.TONGUE_SANDWICH.get());
                        output.accept(ModItems.BACON_AND_EGGS.get());
                        output.accept(ModItems.RIBEYE_STEAK.get());
                        output.accept(ModItems.PULLED_PORK.get());
                        output.accept(ModItems.CHICKEN_NUGGETS.get());
                        output.accept(ModItems.HAMBURGER.get());
                        output.accept(ModItems.HOTDOG.get());
                    })
                    .build());
}
