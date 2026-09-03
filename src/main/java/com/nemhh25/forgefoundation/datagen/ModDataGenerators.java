package com.nemhh25.forgefoundation.datagen;

import com.nemhh25.forgefoundation.worldgen.ModBiomeModifiers;
import com.nemhh25.forgefoundation.worldgen.RubyOreGeneration;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;

public class ModDataGenerators extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder().add(Registries.CONFIGURED_FEATURE, RubyOreGeneration::bootstrapConfigured).add(Registries.PLACED_FEATURE, RubyOreGeneration::bootstrapPlaced).add(ForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap);


    public ModDataGenerators(PackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, BUILDER, Set.of("forgefoundation"));
    }
}