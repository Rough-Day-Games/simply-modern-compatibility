package com.thethirdswan.sm_compat.setup;

import com.thethirdswan.sm_compat.SmCompat;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import tfcorewashing.init.TfcorewashingModItems;

import java.util.concurrent.CompletableFuture;

public class SmCompatRecipeProvider extends RecipeProvider {
    public SmCompatRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        super.buildRecipes(recipeOutput);
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_dust"))
                )
                .requires(Ingredient.of(SmCompatItemTags.COPPER_BEARING_BRIQUET))
                .requires(Ingredient.of(SmCompatItemTags.COPPER_BEARING_PELLET))
                .group("modern_industrialization")
                .unlockedBy("copper_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_COPPER))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "materials/copper_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "silver_dust"))
                )
                .requires(Ingredient.of(TfcorewashingModItems.BRIQUET_SILVER))
                .requires(Ingredient.of(TfcorewashingModItems.PELLET_SILVER))
                .group("modern_industrialization")
                .unlockedBy("silver_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_SILVER))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "materials/silver_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "gold_dust"))
                )
                .requires(Ingredient.of(TfcorewashingModItems.BRIQUET_GOLD))
                .requires(Ingredient.of(TfcorewashingModItems.PELLET_GOLD))
                .group("modern_industrialization")
                .unlockedBy("gold_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_GOLD))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "materials/gold_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "tin_dust"))
                )
                .requires(Ingredient.of(TfcorewashingModItems.BRIQUET_CASSITERITE))
                .requires(Ingredient.of(TfcorewashingModItems.PELLET_CASSITERITE))
                .group("modern_industrialization")
                .unlockedBy("cassiterite_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_CASSITERITE))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "materials/tin_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        SmCompatItems.ZINC_DUST
                )
                .requires(Ingredient.of(TfcorewashingModItems.BRIQUET_SPHALERITE))
                .requires(Ingredient.of(TfcorewashingModItems.PELLET_SPHALERITE))
                .group("sm_compat")
                .unlockedBy("sphalerite_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_SPHALERITE))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, "materials/zinc_dust"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        SmCompatItems.BRONZE_ITEMS.get(SmCompatItems.Bronzes.BISMUTH_BRONZE).get(SmCompatItems.ItemTypes.DUST), 5
                )
                .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_dust")), 3)
                .requires(SmCompatItems.BISMUTH_DUST)
                .requires(SmCompatItems.ZINC_DUST)
                .group("sm_compat")
                .unlockedBy("copper_dust", InventoryChangeTrigger.TriggerInstance.hasItems(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_dust"))))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, "materials/bismuth_bronze_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        SmCompatItems.BRONZE_ITEMS.get(SmCompatItems.Bronzes.BLACK_BRONZE).get(SmCompatItems.ItemTypes.DUST), 4
                )
                .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_dust")), 2)
                .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "gold_dust")), 1)
                .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "silver_dust")), 1)
                .group("sm_compat")
                .unlockedBy("copper_dust", InventoryChangeTrigger.TriggerInstance.hasItems(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_dust"))))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SmCompat.MODID, "materials/black_bronze_dust"));
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "bronze_dust"))
                )
                .requires(Ingredient.of(SmCompatItemTags.COPPER_BEARING_BRIQUET))
                .requires(Ingredient.of(SmCompatItemTags.COPPER_BEARING_POWDER), 2)
                .requires(Ingredient.of(TfcorewashingModItems.CASSITERITE_POWDER), 2)
                .group("sm_compat")
                .unlockedBy("copper_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(TfcorewashingModItems.PELLET_COPPER))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "materials/bronze_dust"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.TOOLS,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "forge_hammer"))
                ).group("modern_industrialization")
                .pattern("SSS")
                .pattern(" W ")
                .pattern("WWW")
                .define('S', TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.SHEET))
                .define('W', TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT))
                .unlockedBy("wrought_iron_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT)))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "forge_hammer"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.TOOLS,
                        BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "steam_mining_drill"))
                ).group("modern_industrialization")
                .pattern("FDD")
                .pattern("SCD")
                .pattern("BSF")
                .define('F', TFCBlocks.FIREBOX)
                .define('D', TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "gems/diamond")))
                .define('C', BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("modern_industrialization", "copper_drill_head")))
                .define('S', TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET))
                .define('B', Items.BUCKET)
                .unlockedBy("wrought_iron_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BUCKET))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("modern_industrialization", "tools/steam_mining_drill"));
    }
}
