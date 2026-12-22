package com.huziyang520.festiveitems.fabric;

import com.huziyang520.festiveitems.FestiveItems;
import net.fabricmc.api.ModInitializer;

/**
 * Fabric entry: binds the registry helper and registers content on both sides.
 */
public class FestiveItemsFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        FestiveItems.bind(null);
        FestiveItems.init();
    }
}
