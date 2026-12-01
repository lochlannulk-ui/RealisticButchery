package com.realisticbutchery;

import com.mojang.logging.LogUtils;
import com.realisticbutchery.registry.ModBlocks;
import com.realisticbutchery.registry.ModCreativeTabs;
import com.realisticbutchery.registry.ModItems;
import com.realisticbutchery.event.AnimalDeathHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.api.distmarker.Dist;
import org.slf4j.Logger;

@Mod(RealisticButchery.MOD_ID)
public final class RealisticButchery {
    public static final String MOD_ID = "realisticbutchery";
    private static final Logger LOGGER = LogUtils.getLogger();

    public RealisticButchery(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();

        // Register deferred registers
        ModBlocks.BLOCKS.register(modBusGroup);
        ModItems.ITEMS.register(modBusGroup);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modBusGroup);

        // Common setup
        FMLCommonSetupEvent.getBus(modBusGroup).addListener(this::commonSetup);

        // Register event handlers on the Forge event bus
        MinecraftForge.EVENT_BUS.register(new AnimalDeathHandler());

        LOGGER.info("Realistic Butchery initialized - prepare for realistic hunting and cooking!");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Realistic Butchery common setup complete.");
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("Realistic Butchery client setup complete.");
        }
    }
}
