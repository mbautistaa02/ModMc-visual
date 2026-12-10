package com.example.item;

import com.example.VisualMod;
import com.example.item.BolilloItem;
import com.example.item.GasPotionItem;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModItems {

    public static final ResourceKey<Item> GAS_POTION_KEY =
            ResourceKey.create(Registries.ITEM, VisualMod.id("gas_potion"));

    public static final Item GAS_POTION =
            register(GAS_POTION_KEY, GasPotionItem::new, new Item.Properties());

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

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(entries -> entries.accept(BOLILLO));
    }
}