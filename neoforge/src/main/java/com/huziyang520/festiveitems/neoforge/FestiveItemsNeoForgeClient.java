package com.huziyang520.festiveitems.neoforge;

import com.huziyang520.festiveitems.FestiveItems;
import com.huziyang520.keenlib.accessory.KeenAccessories;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

final class FestiveItemsNeoForgeClient {

    private FestiveItemsNeoForgeClient() {
    }

    static void register() {
        Holder<Item> hat = FestiveItems.christmasHat();
        if (hat == null || (hat instanceof DeferredHolder<?, ?> deferred && !deferred.isBound())) {
            return;
        }
        KeenAccessories.registerHeadRenderer(hat.value());
    }
}
