package com.example.item;

import com.example.VisualMod;
import com.example.item.BolilloItem;
import com.example.item.GasPotionItem;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.function.Function;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModItems {

    public static final ResourceKey<Item> GAS_POTION_KEY =
            ResourceKey.create(Registries.ITEM, VisualMod.id("gas_potion"));

    public static final Item GAS_POTION =
            register(GAS_POTION_KEY, GasPotionItem::new, new Item.Properties());

    // 1. Llave y registro de la cerveza placeholder
    public static final ResourceKey<Item> CACHAZA_BEBIDA_KEY =
            ResourceKey.create(Registries.ITEM, VisualMod.id("cachaza_bebida"));

    public static final Item CACHAZA_BEBIDA =
            register(CACHAZA_BEBIDA_KEY, Item::new, new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.2F)
                            .alwaysEdible()
                            .build())
                    .component(DataComponents.CONSUMABLE, Consumable.builder()
                            .consumeSeconds(1.6F)
                            .animation(ItemUseAnimation.DRINK)
                            .sound(SoundEvents.GENERIC_DRINK)
                            .hasConsumeParticles(false)
                            .onConsume(new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(MobEffects.NAUSEA, 300, 255), 1.0F))
                            .onConsume(new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(MobEffects.STRENGTH, 400, 0), 1.0F))
                            .build())
    public static final ResourceKey<Item> BOLILLO_KEY =
            ResourceKey.create(Registries.ITEM, VisualMod.id("bolillo"));

    public static final Item BOLILLO =
            register(
                    BOLILLO_KEY,
                    BolilloItem::new,
                    new Item.Properties().sword(ToolMaterial.IRON, 5.0F, -2.4F)
            );

    private static Item register(
            ResourceKey<Item> key,
            Function<Item.Properties, Item> factory,
            Item.Properties properties
    ) {
        Item item = factory.apply(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> entries.accept(GAS_POTION));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(entries -> entries.accept(CACHAZA_BEBIDA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(entries -> entries.accept(BOLILLO));
    }
}