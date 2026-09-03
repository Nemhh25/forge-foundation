package com.nemhh25.forgefoundation.worldgen;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers.AddFeaturesBiomeModifier;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_RUBY_ORE =
            ResourceKey.create(
                    ForgeRegistries.Keys.BIOME_MODIFIERS,
                    new ResourceLocation("forgefoundation", "add_ruby_ore")
            );

    public static void bootstrap(
            net.minecraft.data.worldgen.BootstapContext<BiomeModifier> context
    ) {

        var biomes = context.lookup(Registries.BIOME);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        HolderSet<Biome> overworld =
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD);

        context.register(
                ADD_RUBY_ORE,
                new AddFeaturesBiomeModifier(
                        overworld,
                        HolderSet.direct(
                                placedFeatures.getOrThrow(
                                        RubyOreGeneration.RUBY_ORE_PLACED_KEY
                                )
                        ),
                        GenerationStep.Decoration.UNDERGROUND_ORES
                )
        );
    }
}