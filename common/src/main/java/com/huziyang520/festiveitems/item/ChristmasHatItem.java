package com.huziyang520.festiveitems.item;

import com.huziyang520.festiveitems.Constants;
import com.huziyang520.keenlib.accessory.AccessorySlot;
import com.huziyang520.keenlib.accessory.KeenAccessories;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.Equippable;

/**
 * Christmas hat: a decorative head item with no armour value and no durability.
 *
 * <p>No equipment asset is set on purpose. {@code HumanoidArmorLayer.shouldRender} returns true
 * whenever an asset id is present, which clears {@code LivingEntityRenderState.headItem}; the item
 * model would then never be drawn on the head. Leaving the asset out routes the hat through
 * {@code CustomHeadLayer}, so the real 3D model is rendered instead of a flat armour layer.
 *
 * <p>Mobs without a {@code CustomHeadLayer} are drawn by KeenLib's headwear layer, which fits the
 * model to the mob's head geometry.
 */
public class ChristmasHatItem extends Item {

    public ChristmasHatItem(Properties properties) {
        super(properties);
    }

    /**
     * Factory used by the registry; the head slot is the only component needed.
     */
    public static ChristmasHatItem create(Properties properties) {
        return new ChristmasHatItem(KeenAccessories.wearable(properties
                .stacksTo(1)
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD)
                        .setEquipSound(SoundEvents.ARMOR_EQUIP_LEATHER)
                        .setSwappable(true)
                        .setDamageOnHurt(false)
                        .build()), AccessorySlot.HEAD));
    }
}
