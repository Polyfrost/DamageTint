package org.polyfrost.damagetint.client

import net.minecraft.client.Minecraft
import net.minecraft.world.entity.LivingEntity
import org.polyfrost.damagetint.client.utils.DamageVariant
import org.polyfrost.damagetint.client.utils.TintFade
import org.polyfrost.oneconfig.api.platform.v1.Platform
import org.polyfrost.oneconfig.api.ui.v1.ExperimentalOneConfigUiApi
import org.polyfrost.oneconfig.api.ui.v1.platform.ConfigPreview
//? if >=26.4 {
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.social.EntityPortraitWidget
//?} elif >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.inventory.InventoryScreen
*///?} elif >1.8.9 {
/*import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.screens.inventory.InventoryScreen
*///?} else {
/*import net.minecraft.client.gui.screen.game.inventory.SurvivalInventoryScreen
*///?}

// OneConfig has no stable API for config previews yet
@OptIn(ExperimentalOneConfigUiApi::class)
object DamageTintPreview : ConfigPreview {
    private const val FLASH_PERIOD_MS = 1200L
    private const val TEXT_COLOR = -1

    //? if >=26.1 {
    override fun render(ctx: GuiGraphicsExtractor, width: Int, height: Int, mouseX: Int, mouseY: Int, tickDelta: Float) {
        val player = Minecraft.getInstance().player
        if (player == null) {
            ctx.centeredText(Minecraft.getInstance().font, Platform.i18n().translateString("damagetint.config.preview.join_world"), width / 2, height / 2 - 4, TEXT_COLOR)
            return
        }
        flash(player) {
            //? if >=26.4 {
            EntityPortraitWidget.extractEntityInInventoryFollowsMouse(ctx, 0, 0, width, height, height * 0.4f, 0.0625f, player)
            //?} else
            //InventoryScreen.extractEntityInInventoryFollowsMouse(ctx, 0, 0, width, height, (height * 0.4f).toInt(), 0.0625f, mouseX.toFloat(), mouseY.toFloat(), player)
        }
    }
    //?} elif >1.8.9 {
    /*override fun render(ctx: GuiGraphics, width: Int, height: Int, mouseX: Int, mouseY: Int, tickDelta: Float) {
        val player = Minecraft.getInstance().player
        if (player == null) {
            ctx.drawCenteredString(Minecraft.getInstance().font, Platform.i18n().translateString("damagetint.config.preview.join_world"), width / 2, height / 2 - 4, TEXT_COLOR)
            return
        }
        flash(player) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(ctx, 0, 0, width, height, (height * 0.4f).toInt(), 0.0625f, mouseX.toFloat(), mouseY.toFloat(), player)
        }
    }
    *///?} else {
    /*override fun render(width: Int, height: Int, mouseX: Int, mouseY: Int, tickDelta: Float) {
        val player = Minecraft.getInstance().player
        if (player == null) {
            drawCentered(Platform.i18n().translateString("damagetint.config.preview.join_world"), width / 2, height / 2 - 4)
            return
        }
        val x = width / 2
        val y = (height * 0.85f).toInt()
        val scale = (height * 0.4f).toInt()
        flash(player) {
            SurvivalInventoryScreen.renderEntity(x, y, scale, (x - mouseX).toFloat(), (y - scale * 5 / 3 - mouseY).toFloat(), player)
        }
    }

    private fun drawCentered(text: String, x: Int, y: Int) {
        val font = Minecraft.getInstance().font
        font.drawWithShadow(text, x - font.width(text) / 2f, y.toFloat(), TEXT_COLOR)
    }
    *///?}

    private inline fun flash(player: LivingEntity, draw: () -> Unit) {
        val hurt = Math.max(0.0f, TintFade.HURT_TICKS - System.currentTimeMillis() % FLASH_PERIOD_MS / 50.0f)

        val hurtTime = player.hurtTime
        val heldVariant = player.`damageTint$getVariant`()
        player.hurtTime = Math.ceil(hurt.toDouble()).toInt()
        TintFade.previewPartialTick = player.hurtTime - hurt
        player.`damageTint$setVariant`(DamageVariant.OTHER)
        try {
            draw()
        } finally {
            player.hurtTime = hurtTime
            TintFade.previewPartialTick = Float.NaN
            player.`damageTint$setVariant`(heldVariant)
        }
    }
}
