package com.huziyang520.festiveitems;

import com.huziyang520.keenlib.config.KeenConfig;
import com.huziyang520.keenlib.config.KeenConfigApi;
import com.huziyang520.keenlib.config.KeenConfigScope;
import com.huziyang520.keenlib.text.KeenText;

import java.time.LocalDate;

/**
 * Server-side gameplay options, exposed through KeenLib's config screen.
 */
public final class FestiveItemsConfig {

    private static final String SECTION_MOBS = "mobs";
    private static final String MOB_HAT_CHANCE = "mob_hat_chance";
    private static final String MOB_HAT_CHRISTMAS_CHANCE = "mob_hat_christmas_chance";
    private static final String NON_HUMANOID_HAT = "non_humanoid_hat";
    private static final int DEFAULT_MOB_HAT_CHANCE = 5;
    private static final int DEFAULT_MOB_HAT_CHRISTMAS_CHANCE = 50;
    private static final boolean DEFAULT_NON_HUMANOID_HAT = true;
    private static final String LABEL_PREFIX = "festiveitems.configuration.";

    private static final KeenConfig FILE = KeenConfig.create(Constants.MOD_ID);

    private FestiveItemsConfig() {
    }

    public static void register() {
        KeenConfigApi.business(Constants.MOD_ID, KeenText.trans(LABEL_PREFIX + "title", Constants.MOD_NAME))
                .scope(KeenConfigScope.SERVER)
                .category(SECTION_MOBS, KeenText.trans(LABEL_PREFIX + SECTION_MOBS, "Mobs"))
                .intSlider(MOB_HAT_CHANCE, DEFAULT_MOB_HAT_CHANCE, 0, 100,
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + MOB_HAT_CHANCE,
                                "Christmas hat chance (%)"),
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + MOB_HAT_CHANCE + ".tooltip",
                                "Chance for a mob to spawn wearing a Christmas hat."))
                .intSlider(MOB_HAT_CHRISTMAS_CHANCE, DEFAULT_MOB_HAT_CHRISTMAS_CHANCE, 0, 100,
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + MOB_HAT_CHRISTMAS_CHANCE,
                                "Christmas season chance (%)"),
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + MOB_HAT_CHRISTMAS_CHANCE + ".tooltip",
                                "Chance used from December 24 through January 6."))
                .booleanToggle(NON_HUMANOID_HAT, DEFAULT_NON_HUMANOID_HAT,
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + NON_HUMANOID_HAT,
                                "Non-humanoid mobs wear hats"),
                        KeenText.trans(LABEL_PREFIX + SECTION_MOBS + "." + NON_HUMANOID_HAT + ".tooltip",
                                "Let non-humanoid mobs spawn wearing the Christmas hat at the same chance as humanoid monsters."))
                .submit();
    }

    /** Current chance (0..1); the Christmas season window follows the real-world date. */
    public static double mobHatChance() {
        LocalDate today = LocalDate.now();
        boolean christmas = (today.getMonthValue() == 12 && today.getDayOfMonth() >= 24)
                || (today.getMonthValue() == 1 && today.getDayOfMonth() <= 6);
        int value = FILE.getInt(christmas ? MOB_HAT_CHRISTMAS_CHANCE : MOB_HAT_CHANCE,
                christmas ? DEFAULT_MOB_HAT_CHRISTMAS_CHANCE : DEFAULT_MOB_HAT_CHANCE);
        return Math.max(0, Math.min(100, value)) / 100.0;
    }

    /** Whether non-humanoid mobs may spawn wearing the hat. */
    public static boolean nonHumanoidHatEnabled() {
        return FILE.getBoolean(NON_HUMANOID_HAT, DEFAULT_NON_HUMANOID_HAT);
    }
}
