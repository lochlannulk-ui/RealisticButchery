package com.realisticbutchery.registry;

import com.realisticbutchery.RealisticButchery;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, RealisticButchery.MOD_ID);

    // ========== TOOLS & CUTLERY ==========
    public static final RegistryObject<Item> BUTCHER_KNIFE = ITEMS.register("butcher_knife",
            () -> new Item(new Item.Properties().setId(ITEMS.key("butcher_knife")).stacksTo(1).durability(250)));

    public static final RegistryObject<Item> SKINNING_KNIFE = ITEMS.register("skinning_knife",
            () -> new Item(new Item.Properties().setId(ITEMS.key("skinning_knife")).stacksTo(1).durability(200)));

    public static final RegistryObject<Item> CLEAVER = ITEMS.register("cleaver",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cleaver")).stacksTo(1).durability(300)));

    public static final RegistryObject<Item> BONING_KNIFE = ITEMS.register("boning_knife",
            () -> new Item(new Item.Properties().setId(ITEMS.key("boning_knife")).stacksTo(1).durability(180)));

    public static final RegistryObject<Item> CUTTING_BOARD = ITEMS.register("cutting_board",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cutting_board")).stacksTo(16)));

    public static final RegistryObject<Item> WOODEN_SPOON = ITEMS.register("wooden_spoon",
            () -> new Item(new Item.Properties().setId(ITEMS.key("wooden_spoon")).stacksTo(1)));

    public static final RegistryObject<Item> FRYING_PAN = ITEMS.register("frying_pan",
            () -> new Item(new Item.Properties().setId(ITEMS.key("frying_pan")).stacksTo(1)));

    public static final RegistryObject<Item> COOKING_POT = ITEMS.register("cooking_pot",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cooking_pot")).stacksTo(1)));

    // ========== COW PARTS ==========
    public static final RegistryObject<Item> RAW_BEEF_LIVER = registerFood("raw_beef_liver", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_BEEF_LIVER = registerFood("cooked_beef_liver", 6, 0.6f, false);
    public static final RegistryObject<Item> RAW_BEEF_HEART = registerFood("raw_beef_heart", 4, 0.4f, true);
    public static final RegistryObject<Item> COOKED_BEEF_HEART = registerFood("cooked_beef_heart", 7, 0.7f, false);
    public static final RegistryObject<Item> RAW_BEEF_BRAIN = registerFood("raw_beef_brain", 2, 0.2f, true);
    public static final RegistryObject<Item> COOKED_BEEF_BRAIN = registerFood("cooked_beef_brain", 4, 0.4f, false);
    public static final RegistryObject<Item> RAW_BEEF_KIDNEY = registerFood("raw_beef_kidney", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_BEEF_KIDNEY = registerFood("cooked_beef_kidney", 5, 0.5f, false);
    public static final RegistryObject<Item> RAW_BEEF_TONGUE = registerFood("raw_beef_tongue", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_BEEF_TONGUE = registerFood("cooked_beef_tongue", 6, 0.6f, false);
    public static final RegistryObject<Item> RAW_BEEF_RIBS = registerFood("raw_beef_ribs", 4, 0.4f, true);
    public static final RegistryObject<Item> COOKED_BEEF_RIBS = registerFood("cooked_beef_ribs", 8, 0.8f, false);
    public static final RegistryObject<Item> RAW_BEEF_BRISKET = registerFood("raw_beef_brisket", 4, 0.4f, true);
    public static final RegistryObject<Item> COOKED_BEEF_BRISKET = registerFood("cooked_beef_brisket", 9, 0.9f, false);
    public static final RegistryObject<Item> RAW_GROUND_BEEF = registerFood("raw_ground_beef", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_GROUND_BEEF = registerFood("cooked_ground_beef", 6, 0.6f, false);
    public static final RegistryObject<Item> BEEF_HIDE = ITEMS.register("beef_hide",
            () -> new Item(new Item.Properties().setId(ITEMS.key("beef_hide"))));
    public static final RegistryObject<Item> COW_BLOOD = ITEMS.register("cow_blood",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cow_blood")).stacksTo(16)));
    public static final RegistryObject<Item> COW_BONES = ITEMS.register("cow_bones",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cow_bones"))));
    public static final RegistryObject<Item> COW_FAT = ITEMS.register("cow_fat",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cow_fat"))));
    public static final RegistryObject<Item> COW_INTESTINES = ITEMS.register("cow_intestines",
            () -> new Item(new Item.Properties().setId(ITEMS.key("cow_intestines"))));

    // ========== PIG PARTS ==========
    public static final RegistryObject<Item> RAW_PORK_LIVER = registerFood("raw_pork_liver", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_PORK_LIVER = registerFood("cooked_pork_liver", 6, 0.6f, false);
    public static final RegistryObject<Item> RAW_PORK_HEART = registerFood("raw_pork_heart", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_PORK_HEART = registerFood("cooked_pork_heart", 6, 0.6f, false);
    public static final RegistryObject<Item> RAW_PORK_BRAIN = registerFood("raw_pork_brain", 2, 0.2f, true);
    public static final RegistryObject<Item> COOKED_PORK_BRAIN = registerFood("cooked_pork_brain", 4, 0.4f, false);
    public static final RegistryObject<Item> RAW_PORK_BELLY = registerFood("raw_pork_belly", 4, 0.5f, true);
    public static final RegistryObject<Item> COOKED_BACON = registerFood("cooked_bacon", 5, 0.6f, false);
    public static final RegistryObject<Item> RAW_PORK_RIBS = registerFood("raw_pork_ribs", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_PORK_RIBS = registerFood("cooked_pork_ribs", 7, 0.7f, false);
    public static final RegistryObject<Item> RAW_GROUND_PORK = registerFood("raw_ground_pork", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_GROUND_PORK = registerFood("cooked_ground_pork", 6, 0.6f, false);
    public static final RegistryObject<Item> PIG_HIDE = ITEMS.register("pig_hide",
            () -> new Item(new Item.Properties().setId(ITEMS.key("pig_hide"))));
    public static final RegistryObject<Item> PIG_BLOOD = ITEMS.register("pig_blood",
            () -> new Item(new Item.Properties().setId(ITEMS.key("pig_blood")).stacksTo(16)));
    public static final RegistryObject<Item> PIG_FAT = ITEMS.register("pig_fat",
            () -> new Item(new Item.Properties().setId(ITEMS.key("pig_fat"))));
    public static final RegistryObject<Item> PIG_INTESTINES = ITEMS.register("pig_intestines",
            () -> new Item(new Item.Properties().setId(ITEMS.key("pig_intestines"))));

    // ========== CHICKEN PARTS ==========
    public static final RegistryObject<Item> RAW_CHICKEN_LIVER = registerFood("raw_chicken_liver", 2, 0.2f, true);
    public static final RegistryObject<Item> COOKED_CHICKEN_LIVER = registerFood("cooked_chicken_liver", 4, 0.4f, false);
    public static final RegistryObject<Item> RAW_CHICKEN_HEART = registerFood("raw_chicken_heart", 1, 0.1f, true);
    public static final RegistryObject<Item> COOKED_CHICKEN_HEART = registerFood("cooked_chicken_heart", 3, 0.3f, false);
    public static final RegistryObject<Item> RAW_CHICKEN_GIZZARD = registerFood("raw_chicken_gizzard", 2, 0.2f, true);
    public static final RegistryObject<Item> COOKED_CHICKEN_GIZZARD = registerFood("cooked_chicken_gizzard", 4, 0.4f, false);
    public static final RegistryObject<Item> RAW_CHICKEN_WINGS = registerFood("raw_chicken_wings", 2, 0.2f, true);
    public static final RegistryObject<Item> COOKED_CHICKEN_WINGS = registerFood("cooked_chicken_wings", 5, 0.5f, false);
    public static final RegistryObject<Item> RAW_CHICKEN_THIGHS = registerFood("raw_chicken_thighs", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_CHICKEN_THIGHS = registerFood("cooked_chicken_thighs", 6, 0.6f, false);
    public static final RegistryObject<Item> CHICKEN_FEATHERS_BUNDLE = ITEMS.register("chicken_feathers_bundle",
            () -> new Item(new Item.Properties().setId(ITEMS.key("chicken_feathers_bundle"))));
    public static final RegistryObject<Item> CHICKEN_BLOOD = ITEMS.register("chicken_blood",
            () -> new Item(new Item.Properties().setId(ITEMS.key("chicken_blood")).stacksTo(16)));

    // ========== SHEEP PARTS ==========
    public static final RegistryObject<Item> RAW_MUTTON_LIVER = registerFood("raw_mutton_liver", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_MUTTON_LIVER = registerFood("cooked_mutton_liver", 5, 0.5f, false);
    public static final RegistryObject<Item> RAW_MUTTON_HEART = registerFood("raw_mutton_heart", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_MUTTON_HEART = registerFood("cooked_mutton_heart", 6, 0.6f, false);
    public static final RegistryObject<Item> RAW_LAMB_RIBS = registerFood("raw_lamb_ribs", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_LAMB_RIBS = registerFood("cooked_lamb_ribs", 7, 0.7f, false);
    public static final RegistryObject<Item> SHEEP_HIDE = ITEMS.register("sheep_hide",
            () -> new Item(new Item.Properties().setId(ITEMS.key("sheep_hide"))));
    public static final RegistryObject<Item> SHEEP_BLOOD = ITEMS.register("sheep_blood",
            () -> new Item(new Item.Properties().setId(ITEMS.key("sheep_blood")).stacksTo(16)));

    // ========== OTHER FOODS / PROCESSED ==========
    public static final RegistryObject<Item> RAW_SAUSAGE = registerFood("raw_sausage", 3, 0.3f, true);
    public static final RegistryObject<Item> COOKED_SAUSAGE = registerFood("cooked_sausage", 6, 0.7f, false);
    public static final RegistryObject<Item> BLOOD_SAUSAGE = registerFood("blood_sausage", 5, 0.5f, false);
    public static final RegistryObject<Item> LIVER_PATE = registerFood("liver_pate", 4, 0.5f, false);
    public static final RegistryObject<Item> BONE_BROTH = registerFood("bone_broth", 4, 0.4f, false);
    public static final RegistryObject<Item> STEAK_AND_KIDNEY_PIE = registerFood("steak_and_kidney_pie", 10, 1.0f, false);
    public static final RegistryObject<Item> MEAT_STEW = registerFood("meat_stew", 8, 0.8f, false);
    public static final RegistryObject<Item> FRIED_BRAINS = registerFood("fried_brains", 5, 0.5f, false);
    public static final RegistryObject<Item> TONGUE_SANDWICH = registerFood("tongue_sandwich", 7, 0.7f, false);
    public static final RegistryObject<Item> BACON_AND_EGGS = registerFood("bacon_and_eggs", 8, 0.8f, false);
    public static final RegistryObject<Item> RIBEYE_STEAK = registerFood("ribeye_steak", 10, 1.0f, false);
    public static final RegistryObject<Item> PULLED_PORK = registerFood("pulled_pork", 8, 0.8f, false);
    public static final RegistryObject<Item> CHICKEN_NUGGETS = registerFood("chicken_nuggets", 5, 0.5f, false);
    public static final RegistryObject<Item> HAMBURGER = registerFood("hamburger", 9, 0.9f, false);
    public static final RegistryObject<Item> HOTDOG = registerFood("hotdog", 6, 0.6f, false);

    // Helper for food items
    private static RegistryObject<Item> registerFood(String name, int nutrition, float saturation, boolean isRaw) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()
                .setId(ITEMS.key(name))
                .food(new FoodProperties.Builder()
                        .nutrition(nutrition)
                        .saturationModifier(saturation)
                        .build())
        ));
    }
}
