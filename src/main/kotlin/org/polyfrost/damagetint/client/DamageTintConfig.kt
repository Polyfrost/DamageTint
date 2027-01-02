package org.polyfrost.damagetint.client

import net.minecraft.client.Minecraft
//? if >1.8.9
import net.minecraft.client.renderer.texture.OverlayTexture
import org.polyfrost.compose.render.PolyColor
import org.polyfrost.damagetint.DamageTintConstants
import org.polyfrost.damagetint.client.utils.DamageVariant
//? if >1.8.9 {
import org.polyfrost.damagetint.client.utils.OverlayCoords
import org.polyfrost.damagetint.client.utils.tintBlendMode
//?}
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.ConfigManager
import org.polyfrost.oneconfig.api.config.v1.Property
import org.polyfrost.oneconfig.api.config.v1.Tree
import org.polyfrost.oneconfig.api.config.v1.annotations.Accordion
import org.polyfrost.oneconfig.api.config.v1.annotations.Color
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown
import org.polyfrost.oneconfig.api.config.v1.annotations.Include
import org.polyfrost.oneconfig.api.config.v1.annotations.Info
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch
import org.polyfrost.oneconfig.api.config.v1.serialize.adapter.impl.PolyColorAdapter

object DamageTintConfig : Config(
    "damagetint.json",
    "/assets/damagetint/damagetint_dark.svg",
    DamageTintConstants.NAME,
    Category.QOL,
) {
    private const val DEFAULT_COLOR = 0x4DFF0000
    private const val LEGACY_DEFAULT_COLOR = 1291780096
    private const val DEFAULT_CRIT_COLOR = 0x66CFA62B
    private const val DEFAULT_BLOCK_COLOR = 0x99000000.toInt()

    @JvmField
    @Switch(title = "Enable Damage Tint")
    var enabled = true

    @JvmField
    @Color(title = "Damage Tint Color")
    var colorV2 = PolyColor(DEFAULT_COLOR)

    @JvmField
    //? if >1.8.9 {
    @Dropdown(
        title = "Blend Mode",
        description = "How the tint mixes with the entity's colors. The tint color's opacity sets the strength. Shader packs draw their own tint and ignore this.",
        options = [
            "Normal", "Additive", "Multiply", "Screen", "Subtract", "Invert", "Darken", "Lighten",
            "Overlay", "Difference", "Exclusion", "Color Dodge", "Color Burn", "Hard Light", "Soft Light",
        ],
    )
    //?} else {
    /*@Dropdown(
        title = "Blend Mode",
        description = "How the tint mixes with the entity's colors. The tint color's opacity sets the strength. The Ender Dragon and shader packs always use Normal.",
        options = ["Normal", "Additive", "Multiply", "Screen", "Subtract", "Invert"],
    )
    *///?}
    var blendMode = 0

    @Accordion(title = "Separate Colors Per Damage Type")
    object DamageTypeColors {
        @JvmField
        @Include
        var enabled = false

        @JvmField
        //? if >1.8.9 {
        @Info(
            title = "Colors may be inaccurate on some servers",
            description = "Some servers do not report the damage type correctly, so hits may be tinted with the wrong color or fall back to the main damage tint color.",
        )
        //?} else
        //@Info(title = "Critical and blocked hit colors follow what the server shows you")
        var warning = ""

        @JvmField
        @Color(title = "Melee Damage Color")
        var melee = PolyColor(DEFAULT_COLOR)

        @JvmField
        @Color(title = "Mace Damage Color")
        var mace = PolyColor(DEFAULT_COLOR)

        @JvmField
        @Color(title = "Ranged Damage Color")
        var ranged = PolyColor(DEFAULT_COLOR)

        @JvmField
        @Color(title = "Explosion Damage Color")
        var explosion = PolyColor(DEFAULT_COLOR)

        @JvmField
        @Color(title = "Magic Damage Color")
        var magic = PolyColor(DEFAULT_COLOR)

        @JvmField
        @Color(title = "Critical Hit Color")
        var crit = PolyColor(DEFAULT_CRIT_COLOR)

        // only shown on 1.8.9
        @JvmField
        //~ if =1.8.9 '@Include' -> '@Color(title = "Blocked Hit Color")'
        @Include
        var block = PolyColor(DEFAULT_BLOCK_COLOR)
    }

    @JvmField
    @Switch(title = "Fade In Damage Tint")
    var fadeIn = false

    @JvmField
    @Slider(title = "Fade In Duration (ticks)", min = 1f, max = 5f, step = 1f)
    var fadeInDuration = 3f

    @JvmField
    @Switch(title = "Fade Out Damage Tint")
    var fade = false

    @JvmField
    @Slider(title = "Fade Out Duration (ticks)", description = "The tint lasts 10 ticks in total, so fading in leaves less time for this.", min = 1f, max = 10f, step = 1f)
    var fadeDuration = 10f

    @JvmField
    @Switch(title = "Fade Out Dead Entities")
    var fadeDeath = false

    @JvmField
    @Dropdown(
        title = "Fade Smoothing",
        description = "Per Frame changes the tint a little on every frame. Per Tick changes it in steps, 20 times a second.",
        options = ["Per Frame", "Per Tick"],
    )
    var fadeSmoothing = 0

    init {
        val oldColor = readOldColor(ConfigManager.active().load(id)?.getProp("color")?.get())

        for (option in arrayOf(
            "enabled", "colorV2", "blendMode",
            "DamageTypeColors.enabled", "DamageTypeColors.melee", "DamageTypeColors.mace",
            "DamageTypeColors.ranged", "DamageTypeColors.explosion", "DamageTypeColors.magic",
            "DamageTypeColors.crit",
        )) {
            addCallback(option, Runnable { updateOverlayColors() })
        }

        disableAllUnless("enabled")
        addDependency("fadeInDuration", "fadeIn")
        addDependency("fadeDuration", "fade")
        addDependency("fadeDeath", "fade")
        addDependency("fadeSmoothing", "Fade In or Fade Out") {
            if (fadeIn || fade) Property.Display.SHOWN else Property.Display.DISABLED
        }

        //? if =1.8.9 {
        /*for (undetectable in arrayOf(
            "DamageTypeColors.melee", "DamageTypeColors.mace",
            "DamageTypeColors.ranged", "DamageTypeColors.explosion", "DamageTypeColors.magic",
        )) {
            hideIf(undetectable) { true }
        }
        *///?}

        if (oldColor != null && (oldColor.chroma || oldColor.rawArgb != LEGACY_DEFAULT_COLOR)) {
            colorV2 = oldColor
        }
        save()
    }

    override fun onInitialized(tree: Tree) {
        tree.addMetadata("preview", DamageTintPreview)
        updateOverlayColors()
    }

    fun hasChroma(): Boolean {
        if (colorV2.chroma) {
            return true
        }

        return DamageTypeColors.enabled &&
            (
                DamageTypeColors.melee.chroma || DamageTypeColors.mace.chroma ||
                    DamageTypeColors.ranged.chroma || DamageTypeColors.explosion.chroma ||
                    DamageTypeColors.magic.chroma || DamageTypeColors.crit.chroma
                )
    }

    //? if =1.8.9 {
    /*@JvmStatic
    fun colorFor(variant: DamageVariant): PolyColor {
        if (!DamageTypeColors.enabled) {
            return colorV2
        }

        return when (variant) {
            DamageVariant.MELEE -> DamageTypeColors.melee
            DamageVariant.MACE -> DamageTypeColors.mace
            DamageVariant.RANGED -> DamageTypeColors.ranged
            DamageVariant.EXPLOSION -> DamageTypeColors.explosion
            DamageVariant.MAGIC -> DamageTypeColors.magic
            DamageVariant.CRIT -> DamageTypeColors.crit
            DamageVariant.BLOCK -> DamageTypeColors.block
            DamageVariant.OTHER -> colorV2
        }
    }
    *///?}

    fun updateOverlayColors() {
        //? if >1.8.9 {
        val minecraft = Minecraft.getInstance()
        minecraft.execute {
            if (minecraft.gameRenderer != null) {
                applyOverlayColors(minecraft.gameRenderer.overlayTexture())
            }
        }
        //?}
    }

    //? if >1.8.9 {
    fun applyOverlayColors(overlay: OverlayTexture) {
        if (!enabled) {
            overlay.`damageTint$restoreOverlayColors`()
            return
        }

        val mode = tintBlendMode(blendMode)
        val colors = IntArray(if (DamageTypeColors.enabled) OverlayCoords.VARIANTS else 1)
        colors[DamageVariant.OTHER.ordinal] = colorV2.argb

        if (DamageTypeColors.enabled) {
            colors[DamageVariant.MELEE.ordinal] = DamageTypeColors.melee.argb
            colors[DamageVariant.MACE.ordinal] = DamageTypeColors.mace.argb
            colors[DamageVariant.RANGED.ordinal] = DamageTypeColors.ranged.argb
            colors[DamageVariant.EXPLOSION.ordinal] = DamageTypeColors.explosion.argb
            colors[DamageVariant.MAGIC.ordinal] = DamageTypeColors.magic.argb
            colors[DamageVariant.CRIT.ordinal] = DamageTypeColors.crit.argb
        }

        for (i in colors.indices) {
            colors[i] = mode.encode(colors[i])
        }

        overlay.`damageTint$setOverlayColors`(OverlayCoords.texels(colors))
    }
    //?}
}

// the adapter throws a different exception for each way a value can be malformed
internal fun readOldColor(old: Any?): PolyColor? = try {
    when (old) {
        null -> null
        is PolyColor -> old
        else -> PolyColorAdapter().deserialize(old)
    }
} catch (e: RuntimeException) {
    DamageTintClient.LOGGER.warn("Ignoring the malformed damage tint color from an old config: {}", old, e)
    null
}
