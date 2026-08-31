package com.nemhh25.forgefoundation;

import com.nemhh25.forgefoundation.registry.ModBlocks;
import com.nemhh25.forgefoundation.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ForgeFoundationMod.MOD_ID)
public class ForgeFoundationMod {
    public static final String MOD_ID = "forgefoundation";
    private static final Logger LOGGER = LoggerFactory.getLogger(ForgeFoundationMod.class);

    public ForgeFoundationMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register deferred registers
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        // Register setup method for modloading
        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::clientSetup);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM PREINIT");
        LOGGER.info("Registered {} items for mod '{}'", ModItems.ITEMS.getEntries().size(), MOD_ID);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("HELLO FROM CLIENT SETUP");
    }
}