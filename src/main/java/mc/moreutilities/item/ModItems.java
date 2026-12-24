package mc.moreutilities.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.component.Consumables;
import mc.moreutilities.MoreUtilities;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModItems {

    private static Item.Properties jarProperties() {
        return new Item.Properties()
                .stacksTo(16)
                .craftRemainder(GLASS_JAR)
                .usingConvertsTo(GLASS_JAR);
    }

    public static final Item GLASS_JAR = register("glass_jar", new Item.Properties());

    public static final Item HONEY_BREAD = register("honey_bread", new Item.Properties().food(new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.6f)
            .build()));

    public static final Item SWEET_BERRY_JAM = register("sweet_berry_jam", jarProperties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.3f)
                    .build(),
            Consumables.defaultDrink().sound(SoundEvents.HONEY_DRINK).build()));

    public static final Item GLOW_BERRY_JAM = register("glow_berry_jam", jarProperties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.3f)
                    .alwaysEdible()
                    .build(),
            Consumables.defaultDrink().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,20 * 20, 0), 1.0f)).sound(SoundEvents.HONEY_DRINK).build()));

    public static final Item SWEET_BERRY_PIE = register("sweet_berry_pie", new Item.Properties().food(new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.3f)
            .build()));

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, MoreUtilities.id(name));
        Item item = new Item(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tab ->
                {
                    tab.accept(HONEY_BREAD);
                    tab.accept(SWEET_BERRY_JAM);
                    tab.accept(SWEET_BERRY_PIE);
                    tab.accept(GLOW_BERRY_JAM);
                }
        );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(tab -> tab.accept(GLASS_JAR));
    }
}
