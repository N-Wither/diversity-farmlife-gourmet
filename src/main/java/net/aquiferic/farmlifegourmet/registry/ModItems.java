package net.aquiferic.farmlifegourmet.registry;

import net.aquiferic.diversitycore.api.registry.ItemBuilder;
import net.aquiferic.diversitycore.registry.ModMobEffects;
import net.aquiferic.diversitycore.util.QS;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModItems {
    private static ItemBuilder<Item> create(String path) {
        return ModRegistries.CONTENT.items().create(path);
    }
    public static final DeferredItem<Item> UNFIRED_MUG = create("unfired_mug").displayName("Unfired Mug").register();
    public static final DeferredItem<Item> UNFIRED_PLATE = create("unfired_plate").displayName("Unfired Plate").register();
    public static final DeferredItem<Item> MUG = ModRegistries.CONTENT.items().<Item>create("mug", properties -> new BlockItem(ModBlocks.MUG.get(), properties)).displayName("Mug").register();
    public static final DeferredItem<Item> PLANT_OIL = create("plant_oil")
        .displayName("Plant Oil")
        .register();
    public static final DeferredItem<Item> ANIMAL_FAT = create("animal_fat")
        .displayName("Animal Fat")
        .register();
    public static final DeferredItem<Item> RAW_NOODLE = create("raw_noodle")
        .displayName("Raw Noodle").displayName("zh_cn", "生面条").register();
    public static final DeferredItem<Item> SPAGHETTI = create("spaghetti")
        .tag("c:pasta")
        .displayName("Spaghetti").displayName("zh_cn", "意大利面").register();
    public static final DeferredItem<Item> FLOUR = create("flour")
        .displayName("Flour")
        .tag("c:flours/wheat", "c:flour")
        .register();
    public static final DeferredItem<Item> CORN_FLOUR = create("corn_flour")
        .displayName("Corn Flour")
        .tag("c:flours/corn")
        .register();
    public static final DeferredItem<Item> RICE_FLOUR = create("rice_flour")
        .displayName("Rice Flour")
        .tag("c:flours/rice")
        .register();
    public static final DeferredItem<Item> DOUGH = create("dough")
        .displayName("Dough")
        .tag("c:doughs/wheat", "c:foods/dough", "c:dough")
        .register();
    public static final DeferredItem<Item> CORN_DOUGH = create("corn_dough")
        .displayName("Corn Dough")
        .tag("c:doughs/corn")
        .register();
    public static final DeferredItem<Item> RICE_DOUGH = create("rice_dough")
        .displayName("Rice Dough")
        .tag("c:doughs/rice")
        .register();
    public static final DeferredItem<Item> MINCED_BEEF = create("minced_beef")
        .properties(p -> p.food(QS.fp(2, 0.3)))
        .tag("c:foods/raw_beef", "c:foods/raw_meat", "minecraft:meat")
        .displayName("Minced Beef")
        .register();
    public static final DeferredItem<Item> BEEF_PATTY = create("beef_patty")
        .properties(p -> p.food(QS.fp(4, 0.5)))
        .tag("c:foods/cooked_beef", "c:foods/cooked_meat", "minecraft:meat")
        .displayName("Beef Patty")
        .register();
    public static final DeferredItem<Item> RAW_BACON = create("raw_bacon")
        .properties(p -> p.food(QS.fp(2, 0.3)))
        .tag("c:foods/raw_pork", "c:foods/raw_meat", "c:foods/raw_bacon", "minecraft:meat")
        .displayName("Raw Bacon")
        .register();
    public static final DeferredItem<Item> COOKED_BACON = create("cooked_bacon")
        .properties(p -> p.food(QS.fp(4, 0.5)))
        .tag("c:foods/cooked_pork", "c:foods/cooked_meat", "minecraft:meat")
        .displayName("Cooked Bacon")
        .register();
    public static final DeferredItem<Item> CHEESE = create("cheese")
        .displayName("Cheese")
        .tag("c:foods/cheese", "c:cheese", "c:cheeses")
        .properties(p -> p.food(QS.fp(3, 0.8)))
        .register();
    public static final DeferredItem<Item> SUNNY_SIDE_EGG = create("sunny_side_egg")
        .displayName("Sunny Side Egg")
        .tag("c:foods/cooked_egg", "c:foods/fried_egg")
        .properties(p -> p.food(QS.fp(2, 1)))
        .register();
    public static final DeferredItem<Item> BOILED_EGG = create("boiled_egg")
        .displayName("Boiled Egg")
        .tag("c:foods/cooked_egg", "c:foods/boiled_egg")
        .properties(p -> p.food(QS.fp(2, 1)))
        .register();
    public static final DeferredItem<Item> FRIES = create("fries")
        .displayName("Fries")
        .tag("c:foods/cooked_potato", "c:foods/fries")
        .properties(p -> p.food(QS.fp(6, 0.5)))
        .register();
    public static final DeferredItem<Item> HAMBURGER = create("hamburger")
        .displayName("Hamburger")
        .tag("c:foods/hamburger")
        .properties(p -> p.food(QS.fp(12, 0.7)))
        .register();
    public static final DeferredItem<BlockItem> SPAGHETTI_BOLOGNESE =
        ModRegistries.CONTENT.items().create("spaghetti_bolognese",
            p -> new BlockItem(ModBlocks.SPAGHETTI_BOLOGNESE.get(), p))
        .displayName("Spaghetti Bolognese")
        .properties(p -> p.food(QS.fp(10, 0.7)).usingConvertsTo(ModBlocks.PLATE_ITEM.get()))
        .register();
    public static final DeferredItem<BlockItem> GREEN_TEA = ModRegistries.CONTENT.items().create("green_tea",
        p -> new BlockItem(ModBlocks.GREEN_TEA.get(), p))
        .displayName("Green Tea")
        .tag("c:drinks/tea")
        .properties(p -> p.component(DataComponents.CONSUMABLE, Consumables.defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 60)))
            .build())
            .usingConvertsTo(ModItems.MUG.get()))
        .register();
    public static final DeferredItem<BlockItem> HOT_CHOCOLATE =
        ModRegistries.CONTENT.items().create("hot_chocolate",
            p -> new BlockItem(ModBlocks.HOT_CHOCOLATE.get(), p))
        .displayName("Hot Chocolate")
        .tag("c:drinks/hot_chocolate")
        .properties(properties -> properties
            .food(new FoodProperties.Builder().nutrition(3).saturationModifier(1).alwaysEdible().build(),
                Consumables.defaultDrink()
                    .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.WARMED, 3 * 60 * 20)))
                    .build())
            .usingConvertsTo(ModItems.MUG.get()))
        .register();
    public static final DeferredItem<Item> GRAPE_JUICE = create("grape_juice")
        .displayName("Grape Juice")
        .tag("c:drinks/grape_juice")
        .properties(properties -> properties
            .food(QS.fp(3, 1), Consumables.DEFAULT_DRINK)
            .usingConvertsTo(Items.GLASS_BOTTLE))
        .register();

    private ModItems() {}

    static void init() {}
}
