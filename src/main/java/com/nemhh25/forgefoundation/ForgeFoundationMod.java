package com.nemhh25.forgefoundation;

import com.nemhh25.forgefoundation.config.ModConfigs;
import com.nemhh25.forgefoundation.datagen.ModDataGenerators;
import com.nemhh25.forgefoundation.registry.ModBlocks;
import com.nemhh25.forgefoundation.registry.ModCreativeTab;
import com.nemhh25.forgefoundation.registry.ModItems;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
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

        // Registra as configurações — gera config/forgefoundation-common.toml
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ModConfigs.SPEC, "forgefoundation-common.toml");

        // Registra itens, blocos, creative tab
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTab.register(modEventBus);

        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::gatherData);
    }

    private void gatherData(final GatherDataEvent event) {
        event.getGenerator().addProvider(
                event.includeServer(),
                new ModDataGenerators(
                        event.getGenerator().getPackOutput(),
                        event.getLookupProvider()
                )
        );
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM PREINIT");
        LOGGER.info("Registered {} items for mod '{}'", ModItems.ITEMS.getEntries().size(), MOD_ID);
        LOGGER.info("Registered {} blocks for mod '{}'", ModBlocks.BLOCKS.getEntries().size(), MOD_ID);
        LOGGER.info("Config: drop_amount={}, generate_ore={}, vein_size={}",
                ModConfigs.RUBY_ORE_DROP_AMOUNT.get(),
                ModConfigs.GENERATE_RUBY_ORE.get(),
                ModConfigs.RUBY_ORE_VEIN_SIZE.get());
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("HELLO FROM CLIENT SETUP");
    }
}