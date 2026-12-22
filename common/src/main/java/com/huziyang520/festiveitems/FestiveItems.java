package com.huziyang520.festiveitems;

import com.huziyang520.festiveitems.item.ChristmasHatItem;
import com.huziyang520.keenlib.registry.KeenRegistry;
import com.huziyang520.keenlib.text.KeenText;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Registers the festive item set and its creative tab.
 */
public final class FestiveItems {

    private static final KeenRegistry REGISTRY = KeenRegistry.of(Constants.MOD_ID);

    private static Holder<Item> christmasHat;
    private static boolean initialized;

    private FestiveItems() {
    }

    public static void bind(Object eventBus) {
        REGISTRY.bind(eventBus);
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;

        christmasHat = REGISTRY.item("christmas_hat", ChristmasHatItem::create);
        REGISTRY.tab("main",
                KeenText.trans("itemGroup.festiveitems.main", "Festive Items"),
                () -> new ItemStack(christmasHat.value()),
                output -> output.accept(new ItemStack(christmasHat.value())));

        Constants.LOG.info("Festive Items registered the Christmas hat");
    }

    public static Holder<Item> christmasHat() {
        return christmasHat;
    }
}
