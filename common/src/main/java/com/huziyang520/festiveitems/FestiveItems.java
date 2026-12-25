package com.huziyang520.festiveitems;

import com.huziyang520.festiveitems.item.ChristmasHatItem;
import com.huziyang520.keenlib.headwear.HeadwearTuning;
import com.huziyang520.keenlib.headwear.KeenHeadwear;
import com.huziyang520.keenlib.loot.KeenLoot;
import com.huziyang520.keenlib.mob.KeenMobEquipment;
import com.huziyang520.keenlib.registry.KeenRegistry;
import com.huziyang520.keenlib.text.KeenText;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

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

        FestiveItemsConfig.register();
        christmasHat = REGISTRY.item("christmas_hat", ChristmasHatItem::create);
        REGISTRY.tab("main",
                KeenText.trans("itemGroup.festiveitems.main", "Festive Items"),
                () -> new ItemStack(christmasHat.value()),
                output -> output.accept(new ItemStack(christmasHat.value())));
        registerHeadwearTunings();
        registerAcquisition();

        Constants.LOG.info("Festive Items registered the Christmas hat");
    }

    private static void registerAcquisition() {
        Holder<Item> hat = christmasHat;
        KeenMobEquipment.register(KeenMobEquipment::isHumanoidMonster, EquipmentSlot.HEAD,
                () -> new ItemStack(hat.value()), FestiveItemsConfig::mobHatChance);
        KeenMobEquipment.register(entity -> !KeenMobEquipment.isHumanoidMonster(entity), EquipmentSlot.HEAD,
                () -> new ItemStack(hat.value()),
                () -> FestiveItemsConfig.nonHumanoidHatEnabled() ? FestiveItemsConfig.mobHatChance() : 0.0);

        KeenLoot.addChance(BuiltInLootTables.SIMPLE_DUNGEON, hat, 15.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.ABANDONED_MINESHAFT, hat, 12.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.PILLAGER_OUTPOST, hat, 20.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.WOODLAND_MANSION, hat, 20.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.IGLOO_CHEST, hat, 20.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.SHIPWRECK_TREASURE, hat, 20.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.NETHER_BRIDGE, hat, 8.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.VILLAGE_PLAINS_HOUSE, hat, 8.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.VILLAGE_TAIGA_HOUSE, hat, 8.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.VILLAGE_SNOWY_HOUSE, hat, 8.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.VILLAGE_SAVANNA_HOUSE, hat, 8.0F, 1, 1);
        KeenLoot.addChance(BuiltInLootTables.VILLAGE_DESERT_HOUSE, hat, 8.0F, 1, 1);
    }

    private static void registerHeadwearTunings() {
        KeenHeadwear.register(EntityTypes.CREAKING, new HeadwearTuning(0.0F, 0.05F, 0.0F, 1.0F, 0.0F));
        KeenHeadwear.register(EntityTypes.CAMEL, new HeadwearTuning(0.0F, -0.04F, 0.0F, 1.0F, 0.0F));
        KeenHeadwear.register(EntityTypes.CAMEL_HUSK, new HeadwearTuning(0.0F, -0.04F, 0.0F, 1.0F, 0.0F));
    }

    public static Holder<Item> christmasHat() {
        return christmasHat;
    }
}
