package net.aquiferic.farmlifegourmet.registry;

import static net.aquiferic.kitchenkit.registry.ModRecipes.COOKING;
import static net.aquiferic.kitchenkit.registry.ModRecipes.CUTTING;
import static net.aquiferic.kitchenkit.registry.ModRecipes.FRYING;
import static net.aquiferic.kitchenkit.registry.ModRecipes.SQUEEZING;

import net.aquiferic.diversitycore.api.registry.FluidEntry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModRecipes {
    private static final String EGGS = "#c:eggs";
    private static final String KITCHENKIT = "kitchenkit";

    private ModRecipes() {}

    static void init() {
        var recipes = ModRegistries.RECIPES;
        recipes.shaped("unfired_mug", ModItems.UNFIRED_MUG).pattern("CBC", " C ").define('C', "minecraft:clay_ball").define('B', "minecraft:bone_meal").count(2).register();
        recipes.smelting("smelting/mug", ModItems.MUG).input(ModItems.UNFIRED_MUG).register();
        recipes.blasting("blasting/mug", ModItems.MUG).input(ModItems.UNFIRED_MUG).register();
        recipes.shapeless("hamburger", ModItems.HAMBURGER).requires("minecraft:bread").requires("#c:crops/lettuce").requires("#c:foods/cheese").requires("#c:foods/cooked_beef").register();
        recipes.smelting("smelting/sunny_side_egg", ModItems.SUNNY_SIDE_EGG).input(EGGS).experience(0.1f).cookingCategory(CookingBookCategory.FOOD).register();
        recipes.smoking("smoking/sunny_side_egg", ModItems.SUNNY_SIDE_EGG).input(EGGS).experience(0.1f).register();
        recipes.smoking("smoking/beef_patty", ModItems.BEEF_PATTY).input(ModItems.MINCED_BEEF).experience(0.1f).register();
        recipes.campfireCooking("campfire_cooking/beef_patty", ModItems.BEEF_PATTY).input(ModItems.MINCED_BEEF).register();
        unionCooking("cooked_bacon", ModItems.COOKED_BACON, "#c:foods/raw_bacon", 0.1f);
        if (ModList.get().isLoaded(KITCHENKIT)) KitchenRecipes.register();
    }

    private static void unionCooking(String name, DeferredItem<Item> result, String ingredient, float experience) {
        var recipes = ModRegistries.RECIPES;
        recipes.smelting("smelting/" + name, result).input(ingredient).experience(experience).cookingCategory(CookingBookCategory.FOOD).register();
        recipes.smoking("smoking/" + name, result).input(ingredient).experience(experience).register();
        recipes.campfireCooking("campfire_cooking/" + name, result).input(ingredient).register();
    }

    private static final class KitchenRecipes {
        private static void register() {
            var recipes = ModRegistries.RECIPES;
            var milk = NeoForgeMod.MILK.getId().toString();
            var mug = ModItems.MUG.getId().toString();

            cutting("minced_beef", "minecraft:beef", "#c:tools/knife", ModItems.MINCED_BEEF, 2);
            cutting("raw_bacon", "minecraft:porkchop", "#c:tools/knife", ModItems.RAW_BACON, 2);

            recipes.json("frying/sunny_side_egg", FRYING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient(EGGS)
                .result(ModItems.SUNNY_SIDE_EGG.getId().toString())
                .category(CookingBookCategory.FOOD)
                .showNotification(false)
                .cookingTime(200)
                .build());

            recipes.json("cooking/boiled_egg", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient(EGGS)
                .fluid("minecraft:water", 250)
                .result(ModItems.BOILED_EGG.getId().toString())
                .cookingTime(200)
                .build());
            recipes.json("cooking/fries", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient("#c:crops/potato")
                .fluid("#c:plant_oil", 50)
                .result(ModItems.FRIES.getId().toString())
                .cookingTime(200)
                .build());
            recipes.json("cooking/salt", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .fluid("minecraft:water", 1000)
                .result("#c:dusts/salt")
                .cookingTime(200)
                .build());
            recipes.json("cooking/cheese", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient("#c:dusts/salt")
                .fluid(milk, 1000)
                .result(ModItems.CHEESE.getId().toString())
                .cookingTime(200)
                .build());
            recipes.json("cooking/green_tea", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient("#c:crops/tea")
                .fluid("minecraft:water", 250)
                .container(mug)
                .result(ModItems.GREEN_TEA.getId().toString())
                .cookingTime(200)
                .build());
            recipes.json("cooking/hot_chocolate", COOKING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient("minecraft:cocoa_beans", 2)
                .ingredient("minecraft:sugar")
                .fluid(milk, 250)
                .container(mug)
                .result(ModItems.HOT_CHOCOLATE.getId().toString())
                .cookingTime(200)
                .build());

            squeezing("soybean", "c:crops/soybean", ModFluids.PLANT_OIL, 125);
            squeezing("grape", "c:crops/grape", ModFluids.GRAPE_JUICE, 250);
            squeezing("tea_seeds", "c:seeds/tea", ModFluids.PLANT_OIL, 250);
        }

        private static void squeezing(String name, String ingredientTag, FluidEntry fluid, int amount) {
            ModRegistries.RECIPES.json("squeezing/" + name, SQUEEZING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT).hasTag(ingredientTag))
                .ingredient("#" + ingredientTag)
                .fluidResult(fluid.source().getId().toString(), amount)
                .duration(60)
                .build());
        }

        private static void cutting(String name, String ingredient, String tool, DeferredItem<Item> result, int count) {
            cutting(name, ingredient, tool, result.getId().toString(), count);
        }
        private static void cutting(String name, String ingredient, String tool, String result, int count) {
            ModRegistries.RECIPES.json("cutting/" + name, CUTTING.builder()
                .condition(condition -> condition.modLoaded(KITCHENKIT))
                .ingredient(ingredient)
                .tool(tool)
                .result(result, count)
                .build());
        }
    }
}
