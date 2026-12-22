package com.huziyang520.festiveitems.item;

import com.huziyang520.festiveitems.Constants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;

/**
 * Christmas hat: a decorative head item with no armour value and no durability.
 */
public class ChristmasHatItem extends Item {

    /**
     * Equipment asset key; its layer texture sits under textures/entity/equipment/humanoid/.
     */
    public static final ResourceKey<EquipmentAsset> ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID,
            Identifier.fromNamespaceAndPath(Constants.MOD_ID, "christmas_hat"));

    public ChristmasHatItem(Properties properties) {
        super(properties);
    }

    /**
     * Factory used by the registry; the head slot and asset are the only components needed.
     */
    public static ChristmasHatItem create(Properties properties) {
        return new ChristmasHatItem(properties
                .stacksTo(1)
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD)
                        .setEquipSound(SoundEvents.ARMOR_EQUIP_LEATHER.value())
                        .setAsset(ASSET)
                        .setSwappable(true)
                        .setDamageOnHurt(false)
                        .build()));
    }
}
