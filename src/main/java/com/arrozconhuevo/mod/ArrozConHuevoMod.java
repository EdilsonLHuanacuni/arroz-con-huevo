package com.arrozconhuevo.mod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(ArrozConHuevoMod.MODID)
public class ArrozConHuevoMod {
    public static final String MODID = "arrozconhuevo";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<Item> ARROZ_CON_HUEVO = ITEMS.register("arroz_con_huevo", () -> {
        FoodProperties.Builder foodBuilder = new FoodProperties.Builder()
                .nutrition(12)
                .saturationModifier(0.8f)
                .usingConvertsTo(Items.BOWL);

        BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.fromNamespaceAndPath("farmersdelight", "nourished"))
                .ifPresent(effect -> foodBuilder.effect(() -> new MobEffectInstance(effect, 3600, 0), 1.0f));

        return new Item(new Item.Properties()
                .food(foodBuilder.build())
                .stacksTo(16));
    });

    public ArrozConHuevoMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ARROZ_CON_HUEVO);
        }
    }
}
