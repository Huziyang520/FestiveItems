package com.huziyang520.festiveitems.neoforge;

import com.huziyang520.festiveitems.FestiveItems;
import com.huziyang520.keenlib.accessory.KeenAccessories;

final class FestiveItemsNeoForgeClient {

    private FestiveItemsNeoForgeClient() {
    }

    static void register() {
        KeenAccessories.registerHeadRenderer(FestiveItems.christmasHat().value());
    }
}
