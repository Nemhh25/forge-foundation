package com.nemhh25.forgefoundation.worldgen;

import com.nemhh25.forgefoundation.ForgeFoundationMod;
import com.nemhh25.forgefoundation.registry.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class RubyOreGeneration {

    public static final ResourceKey<ConfiguredFeature<?, ?>> RUBY_ORE_CONFIGURED_KEY = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(ForgeFoundationMod.MOD_ID, "ruby_ore"));

    public static final ResourceKey<PlacedFeature> RUBY_ORE_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(ForgeFoundationMod.MOD_ID, "ruby_ore"));

    public static void bootstrapConfigured(BootstapContext<ConfiguredFeature<?, ?>> context) {

        ConfiguredFeature<?, ?> rubyOre = new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.RUBY_ORE.get().defaultBlockState())), 9));

        context.register(RUBY_ORE_CONFIGURED_KEY, rubyOre);
    }

    public static void bootstrapPlaced(BootstapContext<PlacedFeature> context) {

        Holder.Reference<ConfiguredFeature<?, ?>> configured = context.lookup(net.minecraft.core.registries.Registries.CONFIGURED_FEATURE).getOrThrow(RUBY_ORE_CONFIGURED_KEY);

        PlacedFeature rubyOre = new PlacedFeature(configured, List.of(CountPlacement.of(4), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(80)), BiomeFilter.biome()));

        context.register(RUBY_ORE_PLACED_KEY, rubyOre);
    }
}