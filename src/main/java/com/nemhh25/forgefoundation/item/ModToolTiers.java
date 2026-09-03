package com.nemhh25.forgefoundation.item;

import com.nemhh25.forgefoundation.registry.ModItems;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.Tags;

import java.util.function.Supplier;

public class ModToolTiers {
    public static final Tier RUBY = new ForgeTier(
            1,                                                  // level
            500,                                                // uses
            7.0f,                                               // speed
            2.0f,                                               // attack damage bonus
            14,                                                 // enchantability
            Tags.Blocks.NEEDS_WOOD_TOOL,                        // tag — correta agora ✅
            () -> Ingredient.of(ModItems.RUBY.get())  // repair ingredient
    );
}