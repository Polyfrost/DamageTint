package org.polyfrost.damagetint.client;

import org.polyfrost.oneconfig.api.config.v1.ConfigManager;
import org.polyfrost.oneconfig.api.config.v1.Properties;
import org.polyfrost.oneconfig.api.config.v1.Property;
import org.polyfrost.oneconfig.api.config.v1.Tree;

/**
 * Shows OverflowAnimations' damage tint options in DamageTint's config. OverflowAnimations still owns the values.
 */
final class OverflowAnimationsOptions {

    //? if >1.8.9 {
    private static final String CONFIG_ID = "overflowanimations.json";
    //?} else
    //private static final String CONFIG_ID = "overflowanimations-1.8.9.json";
    private static final String STYLE = "damageTintStyle";
    private static final String[] OPTIONS = {STYLE, "hitColorArmor", "glintAffectsArmorTint", "damageTintHeldItems", "damageTintCape"};

    private OverflowAnimationsOptions() {
    }

    static void attach() {
        Tree source = ConfigManager.active().get(CONFIG_ID);
        Tree target = DamageTintConfig.INSTANCE.getTree();
        if (source == null || target == null) {
            return;
        }

        for (String id : OPTIONS) {
            Property<?> option = source.getProp(id);
            if (option != null) {
                mirror(Property.recast(option), target);
            }
        }
        // Loading a profile may have painted OverflowAnimations' style before the callback below was added
        DamageTintConfig.updateOverlayColors();
    }

    private static void mirror(Property<Object> option, Tree target) {
        String id = option.getID();
        @SuppressWarnings("unchecked")
        Class<Object> type = (Class<Object>) option.type;
        Property<Object> mirror = Properties.functional(option::get, option::set, id, option.getTitle(), option.description, type);
        mirror.addMetadata(option.getMetadata());
        mirror.addMetadata("category", "General");
        mirror.addMetadata("subcategory", "OverflowAnimations");
        mirror.addDisplayCondition(option::getDisplay);
        option.addDisplayListener(display -> mirror.revaluateDisplay());
        // Option rows only listen to their own property, so changes made on OverflowAnimations' side are passed on
        option.addCallback(value -> {
            mirror.setReferential(value);
            return false;
        });

        //? if >1.8.9 {
        if (id.equals(STYLE)) {
            // OverflowAnimations writes its style over the overlay DamageTint has colored
            option.addCallback(value -> {
                DamageTintConfig.updateOverlayColors();
                return false;
            });
            // DamageTint's own color replaces the style while it is enabled
            mirror.addDisplayCondition(() -> DamageTintConfig.enabled ? Property.Display.DISABLED : Property.Display.SHOWN);
            target.getProp("enabled").addDependent(mirror);
        }
        //?}

        // put() would copy the value last saved in DamageTint's file over OverflowAnimations' current one
        target.remove(id);
        target.put(mirror);
    }
}
