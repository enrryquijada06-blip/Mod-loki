package com.enrryzx.baculoloki;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class BaculoLokiMod implements ModInitializer {

    public static final String MOD_ID = "baculo_loki";

    public static final RegistryKey<Item> BACULO_KEY = RegistryKey.of(
        RegistryKeys.ITEM,
        Identifier.of(MOD_ID, "baculo_impulso")
    );

    public static final Item BACULO_IMPULSO = Registry.register(
        Registries.ITEM,
        BACULO_KEY,
        new BaculoImpulsoItem(
            new Item.Settings()
                .registryKey(BACULO_KEY)
                .maxCount(1)
                .rarity(Rarity.EPIC)
        )
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(BACULO_IMPULSO);
        });
    }
}
