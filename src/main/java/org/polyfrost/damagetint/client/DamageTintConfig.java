package org.polyfrost.damagetint.client;

import net.minecraft.client.Minecraft;
//? if >1.8.9
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.polyfrost.compose.render.PolyColor;
import org.polyfrost.damagetint.DamageTintConstants;
import org.polyfrost.damagetint.client.utils.DamageVariant;
//? if >1.8.9
import org.polyfrost.damagetint.client.utils.OverlayCoords;
import org.polyfrost.damagetint.client.utils.TintBlendMode;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.ConfigManager;
import org.polyfrost.oneconfig.api.config.v1.Tree;
import org.polyfrost.oneconfig.api.config.v1.annotations.Accordion;
import org.polyfrost.oneconfig.api.config.v1.annotations.Color;
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.Include;
import org.polyfrost.oneconfig.api.config.v1.annotations.Info;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.config.v1.serialize.adapter.impl.PolyColorAdapter;

public final class DamageTintConfig extends Config {

    @Switch(title = "Enable Damage Tint")
    public static boolean enabled = true;

    private static final int defaultColor = 0x4DFF0000;
    private static final int legacyDefaultColor = 1291780096;
    private static final int defaultCritColor = 0x66CFA62B;
    private static final int defaultBlockColor = 0x99000000;

    @Color(title = "Damage Tint Color")
    public static PolyColor colorV2 = new PolyColor(defaultColor);

    //? if >1.8.9 {
    @Dropdown(title = "Blend Mode",
            description = "How the tint mixes with the entity's colors. The tint color's opacity sets the strength. Shader packs draw their own tint and ignore this.",
            options = {"Normal", "Additive", "Multiply", "Screen", "Subtract", "Invert", "Darken", "Lighten",
                    "Overlay", "Difference", "Exclusion", "Color Dodge", "Color Burn", "Hard Light", "Soft Light"})
    //?} else {
    /*@Dropdown(title = "Blend Mode",
            description = "How the tint mixes with the entity's colors. The tint color's opacity sets the strength. The Ender Dragon and shader packs always use Normal.",
            options = {"Normal", "Additive", "Multiply", "Screen", "Subtract", "Invert"})
    *///?}
    public static int blendMode = 0;

    @Accordion(title = "Separate Colors Per Damage Type")
    public static class DamageTypeColors {

        @Include
        public static boolean enabled = false;

        //? if >1.8.9 {
        @Info(title = "Colors may be inaccurate on some servers",
                description = "Some servers do not report the damage type correctly, so hits may be tinted with the wrong color or fall back to the main damage tint color.")
        //?} else {
        /*@Info(title = "Critical and blocked hit colors follow what the server shows you")
        *///?}
        public static String warning = "";

        @Color(title = "Melee Damage Color")
        public static PolyColor melee = new PolyColor(defaultColor);

        @Color(title = "Mace Damage Color")
        public static PolyColor mace = new PolyColor(defaultColor);

        @Color(title = "Ranged Damage Color")
        public static PolyColor ranged = new PolyColor(defaultColor);

        @Color(title = "Explosion Damage Color")
        public static PolyColor explosion = new PolyColor(defaultColor);

        @Color(title = "Magic Damage Color")
        public static PolyColor magic = new PolyColor(defaultColor);

        @Color(title = "Critical Hit Color")
        public static PolyColor crit = new PolyColor(defaultCritColor);

        // only shown on 1.8.9
        //~ if =1.8.9 '@Include' -> '@Color(title = "Blocked Hit Color")'
        @Include
        public static PolyColor block = new PolyColor(defaultBlockColor);
    }

    @Switch(title = "Fade In Damage Tint")
    public static boolean fadeIn = false;

    @Slider(title = "Fade In Duration (ticks)", min = 1, max = 5, step = 1)
    public static float fadeInDuration = 3;

    @Switch(title = "Fade Out Damage Tint")
    public static boolean fade = false;

    @Slider(title = "Fade Out Duration (ticks)", description = "The tint lasts 10 ticks in total, so fading in leaves less time for this.", min = 1, max = 10, step = 1)
    public static float fadeDuration = 10;

    @Switch(title = "Fade Out Dead Entities")
    public static boolean fadeDeath = false;

    @Dropdown(title = "Fade Smoothing",
            description = "Per Frame changes the tint a little on every frame. Per Tick changes it in steps, 20 times a second.",
            options = {"Per Frame", "Per Tick"})
    public static int fadeSmoothing = 0;

    public static final DamageTintConfig INSTANCE = new DamageTintConfig();

    // OneConfig v1 options are static fields, and this singleton's constructor migrates the legacy color into one
    @SuppressWarnings("StaticAssignmentInConstructor")
    public DamageTintConfig() {
        super("damagetint.json", "/assets/damagetint/damagetint_dark.svg", DamageTintConstants.NAME, Category.QOL);

        Tree oldConfig = ConfigManager.active().load(id);
        Object oldRaw = oldConfig == null || oldConfig.getProp("color") == null ? null : oldConfig.getProp("color").get();
        PolyColor oldColor = oldRaw == null ? null
                : oldRaw instanceof PolyColor color ? color
                : new PolyColorAdapter().deserialize(oldRaw);

        for (String option : new String[]{"enabled", "colorV2", "blendMode",
                "DamageTypeColors.enabled", "DamageTypeColors.melee", "DamageTypeColors.mace",
                "DamageTypeColors.ranged", "DamageTypeColors.explosion", "DamageTypeColors.magic",
                "DamageTypeColors.crit"}) {
            addCallback(option, DamageTintConfig::updateOverlayColors);
        }

        //? if =1.8.9 {
        /*for (String undetectable : new String[]{"DamageTypeColors.melee", "DamageTypeColors.mace",
                "DamageTypeColors.ranged", "DamageTypeColors.explosion", "DamageTypeColors.magic"}) {
            hideIf(undetectable, () -> true);
        }
        *///?}

        if (oldColor != null && (oldColor.getChroma() || oldColor.getRawArgb() != legacyDefaultColor)) {
            colorV2 = oldColor;
        }
        save();
    }

    @Override
    protected void onInitialized(Tree tree) {
        tree.addMetadata("preview", DamageTintPreview.INSTANCE);
        updateOverlayColors();
    }

    public static boolean hasChroma() {
        if (colorV2.getChroma()) {
            return true;
        }

        return DamageTypeColors.enabled
                && (DamageTypeColors.melee.getChroma() || DamageTypeColors.mace.getChroma()
                        || DamageTypeColors.ranged.getChroma() || DamageTypeColors.explosion.getChroma()
                        || DamageTypeColors.magic.getChroma() || DamageTypeColors.crit.getChroma());
    }

    //? if =1.8.9 {
    /*public static PolyColor colorFor(DamageVariant variant) {
        if (!DamageTypeColors.enabled) {
            return colorV2;
        }

        return switch (variant) {
            case MELEE -> DamageTypeColors.melee;
            case MACE -> DamageTypeColors.mace;
            case RANGED -> DamageTypeColors.ranged;
            case EXPLOSION -> DamageTypeColors.explosion;
            case MAGIC -> DamageTypeColors.magic;
            case CRIT -> DamageTypeColors.crit;
            case BLOCK -> DamageTypeColors.block;
            case OTHER -> colorV2;
        };
    }
    *///?}

    public static void updateOverlayColors() {
        //? if >1.8.9 {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.execute(() -> {
            if (minecraft.gameRenderer != null) {
                applyOverlayColors(minecraft.gameRenderer.overlayTexture());
            }
        });
        //?}
    }

    //? if >1.8.9 {
    public static void applyOverlayColors(OverlayTexture overlay) {
        if (!enabled) {
            overlay.damageTint$restoreOverlayColors();
            return;
        }

        TintBlendMode mode = TintBlendMode.of(blendMode);
        int[] colors = new int[DamageTypeColors.enabled ? OverlayCoords.VARIANTS : 1];
        colors[DamageVariant.OTHER.ordinal()] = colorV2.getArgb();

        if (DamageTypeColors.enabled) {
            colors[DamageVariant.MELEE.ordinal()] = DamageTypeColors.melee.getArgb();
            colors[DamageVariant.MACE.ordinal()] = DamageTypeColors.mace.getArgb();
            colors[DamageVariant.RANGED.ordinal()] = DamageTypeColors.ranged.getArgb();
            colors[DamageVariant.EXPLOSION.ordinal()] = DamageTypeColors.explosion.getArgb();
            colors[DamageVariant.MAGIC.ordinal()] = DamageTypeColors.magic.getArgb();
            colors[DamageVariant.CRIT.ordinal()] = DamageTypeColors.crit.getArgb();
        }

        for (int i = 0; i < colors.length; i++) {
            colors[i] = mode.encode(colors[i]);
        }

        overlay.damageTint$setOverlayColors(OverlayCoords.texels(colors));
    }
    //?}
}
