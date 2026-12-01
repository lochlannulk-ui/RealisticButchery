package com.realisticbutchery.event;

import com.realisticbutchery.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

import java.util.Collection;

/**
 * Handles realistic animal drops when animals are killed.
 * Animals drop organs, blood, hides, bones, and specific cuts.
 */
public class AnimalDeathHandler {

    @SubscribeEvent
    public void onLivingDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        Level level = entity.level();

        if (level.isClientSide()) return;

        Collection<ItemEntity> drops = event.getDrops();

        if (entity instanceof Cow) {
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_LIVER.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_HEART.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_BRAIN.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_KIDNEY.get(), 2));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_TONGUE.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_RIBS.get(), 2 + level.random.nextInt(2)));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_BEEF_BRISKET.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.BEEF_HIDE.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.COW_BLOOD.get(), 2 + level.random.nextInt(3)));
            addDrop(drops, entity, new ItemStack(ModItems.COW_BONES.get(), 3 + level.random.nextInt(3)));
            addDrop(drops, entity, new ItemStack(ModItems.COW_FAT.get(), 1 + level.random.nextInt(2)));
            addDrop(drops, entity, new ItemStack(ModItems.COW_INTESTINES.get(), 1));
            if (level.random.nextFloat() < 0.6f) {
                addDrop(drops, entity, new ItemStack(ModItems.RAW_GROUND_BEEF.get(), 1 + level.random.nextInt(2)));
            }
        } else if (entity instanceof Pig) {
            addDrop(drops, entity, new ItemStack(ModItems.RAW_PORK_LIVER.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_PORK_HEART.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_PORK_BRAIN.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_PORK_BELLY.get(), 1 + level.random.nextInt(2)));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_PORK_RIBS.get(), 2));
            addDrop(drops, entity, new ItemStack(ModItems.PIG_HIDE.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.PIG_BLOOD.get(), 2 + level.random.nextInt(2)));
            addDrop(drops, entity, new ItemStack(ModItems.PIG_FAT.get(), 2 + level.random.nextInt(2)));
            addDrop(drops, entity, new ItemStack(ModItems.PIG_INTESTINES.get(), 1));
            if (level.random.nextFloat() < 0.5f) {
                addDrop(drops, entity, new ItemStack(ModItems.RAW_GROUND_PORK.get(), 1));
            }
        } else if (entity instanceof Chicken) {
            addDrop(drops, entity, new ItemStack(ModItems.RAW_CHICKEN_LIVER.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_CHICKEN_HEART.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_CHICKEN_GIZZARD.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_CHICKEN_WINGS.get(), 2));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_CHICKEN_THIGHS.get(), 2));
            addDrop(drops, entity, new ItemStack(ModItems.CHICKEN_FEATHERS_BUNDLE.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.CHICKEN_BLOOD.get(), 1));
        } else if (entity instanceof Sheep) {
            addDrop(drops, entity, new ItemStack(ModItems.RAW_MUTTON_LIVER.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_MUTTON_HEART.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.RAW_LAMB_RIBS.get(), 2));
            addDrop(drops, entity, new ItemStack(ModItems.SHEEP_HIDE.get(), 1));
            addDrop(drops, entity, new ItemStack(ModItems.SHEEP_BLOOD.get(), 1 + level.random.nextInt(2)));
        }
    }

    private void addDrop(Collection<ItemEntity> drops, LivingEntity entity, ItemStack stack) {
        if (stack.isEmpty()) return;
        ItemEntity itemEntity = new ItemEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(), stack);
        itemEntity.setDefaultPickUpDelay();
        drops.add(itemEntity);
    }
}
