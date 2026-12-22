package org.polyfrost.damagetint.client

import org.polyfrost.oneconfig.api.config.v1.ConfigManager
import org.polyfrost.oneconfig.api.config.v1.Properties
import org.polyfrost.oneconfig.api.config.v1.Property
import org.polyfrost.oneconfig.api.config.v1.Tree

/**
 * Shows OverflowAnimations' damage tint options in DamageTint's config. OverflowAnimations still owns the values.
 */
internal object OverflowAnimationsOptions {
    //? if >1.8.9 {
    private const val CONFIG_ID = "overflowanimations.json"

    //?} else
    //private const val CONFIG_ID = "overflowanimations-1.8.9.json"
    private const val STYLE = "damageTintStyle"
    private val OPTIONS = arrayOf(STYLE, "hitColorArmor", "glintAffectsArmorTint", "damageTintHeldItems", "damageTintCape")

    fun attach() {
        val source = ConfigManager.active().get(CONFIG_ID) ?: return
        val target = DamageTintConfig.tree ?: return

        for (id in OPTIONS) {
            source.getProp(id)?.let { mirror(Property.recast(it), target) }
        }
        // Loading a profile may have painted OverflowAnimations' style before the callback below was added
        DamageTintConfig.updateOverlayColors()
    }

    private fun mirror(option: Property<Any?>, target: Tree) {
        val id = option.id

        // a property's type is the class of the values it holds
        @Suppress("UNCHECKED_CAST")
        val type = option.type as Class<Any?>
        val mirror = Properties.functional(option::get, option::set, id, option.title, option.description, type)
        mirror.addMetadata(option.metadata)
        mirror.addMetadata("category", "General")
        mirror.addMetadata("subcategory", "OverflowAnimations")
        mirror.addDisplayCondition { option.display }
        option.addDisplayListener { mirror.revaluateDisplay() }
        // Option rows only listen to their own property, so changes made on OverflowAnimations' side are passed on
        option.addCallback { value ->
            mirror.setReferential(value)
            false
        }

        //? if >1.8.9 {
        if (id == STYLE) {
            // OverflowAnimations writes its style over the overlay DamageTint has colored
            option.addCallback {
                DamageTintConfig.updateOverlayColors()
                false
            }
            // DamageTint's own color replaces the style while it is enabled
            mirror.addDisplayCondition { if (DamageTintConfig.enabled) Property.Display.DISABLED else Property.Display.SHOWN }
            target.getProp("enabled").addDependent(mirror)
        }
        //?}

        // put() would copy the value last saved in DamageTint's file over OverflowAnimations' current one
        target.remove(id)
        target.put(mirror)
    }
}
