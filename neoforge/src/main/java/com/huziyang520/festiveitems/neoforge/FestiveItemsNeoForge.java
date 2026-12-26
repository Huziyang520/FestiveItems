package com.huziyang520.festiveitems.neoforge;

import com.huziyang520.festiveitems.Constants;
import com.huziyang520.festiveitems.FestiveItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.InitializeClientRegistriesEvent;

/**
 * NeoForge entry: registration is deferred, so the mod event bus is required.
 */
@Mod(Constants.MOD_ID)
public class FestiveItemsNeoForge {

    public FestiveItemsNeoForge(IEventBus eventBus, ModContainer container, Dist dist) {
        FestiveItems.bind(eventBus);
        FestiveItems.init();
        if (dist.isClient()) {
            eventBus.addListener(InitializeClientRegistriesEvent.class,
                    event -> FestiveItemsNeoForgeClient.register());
        }
    }
}
