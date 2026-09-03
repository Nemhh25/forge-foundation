package com.nemhh25.forgefoundation.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    // Categoria: Mining
    public static final ForgeConfigSpec.IntValue RUBY_ORE_DROP_AMOUNT;
    public static final ForgeConfigSpec.DoubleValue RUBY_PICKAXE_SPEED_MULTIPLIER;

    // Categoria: World Generation
    public static final ForgeConfigSpec.BooleanValue GENERATE_RUBY_ORE;
    public static final ForgeConfigSpec.IntValue RUBY_ORE_VEIN_SIZE;

    static {
        BUILDER.comment("Forge Foundation — Mining Settings")
                .push("mining");

        RUBY_ORE_DROP_AMOUNT = BUILDER
                .comment("Quantos Rubis o minério Ruby Ore dropa ao ser minerado (1-4)")
                .defineInRange("ruby_ore_drop_amount", 1, 1, 4);

        RUBY_PICKAXE_SPEED_MULTIPLIER = BUILDER
                .comment("Multiplicador de velocidade da picareta de Ruby (1.0 = normal)")
                .defineInRange("ruby_pickaxe_speed_multiplier", 1.0, 0.5, 3.0);

        BUILDER.pop();

        BUILDER.comment("Forge Foundation — World Generation Settings")
                .push("worldgen");

        GENERATE_RUBY_ORE = BUILDER
                .comment("Se true, gera Ruby Ore naturalmente no mundo")
                .define("generate_ruby_ore", true);

        RUBY_ORE_VEIN_SIZE = BUILDER
                .comment("Tamanho médio da veia de minério de Rubi (1-8)")
                .defineInRange("ruby_ore_vein_size", 4, 1, 8);

        BUILDER.pop();
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}