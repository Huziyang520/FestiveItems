package com.huziyang520.festiveitems.fabric;

import com.huziyang520.festiveitems.FestiveItems;
import com.huziyang520.keenlib.accessory.KeenAccessories;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

/**
 * Fabric entry: binds the registry helper and registers content on both sides.
 */
public class FestiveItemsFabric implements ModInitializer, ClientModInitializer {

    @Override
    public void onInitialize() {
        FestiveItems.bind(null);
        FestiveItems.init();
    }

    @Override
    public void onInitializeClient() {
        KeenAccessories.registerHeadRenderer(FestiveItems.christmasHat().value());
    }
}
