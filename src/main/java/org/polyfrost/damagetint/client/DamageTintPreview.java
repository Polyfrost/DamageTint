package org.polyfrost.damagetint.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.damagetint.client.utils.DamageVariant;
import org.polyfrost.damagetint.client.utils.DamageVariantHolder;
import org.polyfrost.damagetint.client.utils.TintFade;
import org.polyfrost.oneconfig.api.ui.v1.platform.ConfigPreview;
//? if >=26.4 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
//?} elif >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
*///?} elif >1.8.9 {
/*import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
*///?} else {
/*import net.minecraft.client.gui.screen.inventory.menu.SurvivalInventoryScreen;
*///?}

public final class DamageTintPreview implements ConfigPreview {
    public static final DamageTintPreview INSTANCE = new DamageTintPreview();

    private static final long FLASH_PERIOD_MS = 1200;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    private DamageTintPreview() {
    }

    //? if >=26.1 {
    @Override
    public void render(GuiGraphicsExtractor graphics, int width, int height, int mouseX, int mouseY, float tickDelta) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player == null) {
            graphics.centeredText(Minecraft.getInstance().font, "Join a world to preview", width / 2, height / 2 - 4, TEXT_COLOR);
            return;
        }
        flash(player, () -> drawEntity(graphics, width, height, mouseX, mouseY, player));
    }

    private static void drawEntity(GuiGraphicsExtractor graphics, int width, int height, int mouseX, int mouseY, LivingEntity player) {
        //? if >=26.4 {
        EntityPortraitWidget.extractEntityInInventoryFollowsMouse(graphics, 0, 0, width, height, height * 0.4f, 0.0625f, player);
        //?} else
        //InventoryScreen.extractEntityInInventoryFollowsMouse(graphics, 0, 0, width, height, (int) (height * 0.4f), 0.0625f, mouseX, mouseY, player);
    }
    //?} elif >1.8.9 {
    /*@Override
    public void render(GuiGraphics graphics, int width, int height, int mouseX, int mouseY, float tickDelta) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player == null) {
            graphics.drawCenteredString(Minecraft.getInstance().font, "Join a world to preview", width / 2, height / 2 - 4, TEXT_COLOR);
            return;
        }
        flash(player, () -> InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, 0, 0, width, height, (int) (height * 0.4f), 0.0625f, mouseX, mouseY, player));
    }
    *///?} else {
    /*@Override
    public void render(int width, int height, int mouseX, int mouseY, float tickDelta) {
        Minecraft minecraft = Minecraft.getInstance();
        LivingEntity player = minecraft.player;
        if (player == null) {
            drawCentered("Join a world to preview", width / 2, height / 2 - 4);
            return;
        }
        int x = width / 2;
        int y = (int) (height * 0.85f);
        int scale = (int) (height * 0.4f);
        flash(player, () -> SurvivalInventoryScreen.renderEntity(x, y, scale, x - mouseX, y - scale * 5 / 3 - mouseY, player));
    }

    private static void drawCentered(String text, int x, int y) {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.textRenderer.drawWithShadow(text, x - minecraft.textRenderer.getWidth(text) / 2f, y, TEXT_COLOR);
    }
    *///?}

    private static void flash(LivingEntity player, Runnable draw) {
        float hurt = Math.max(0.0f, TintFade.HURT_TICKS - System.currentTimeMillis() % FLASH_PERIOD_MS / 50.0f);

        DamageVariantHolder holder = (DamageVariantHolder) player;
        int hurtTime = player.hurtTime;
        DamageVariant heldVariant = holder.damageTint$getVariant();
        player.hurtTime = (int) Math.ceil(hurt);
        TintFade.previewPartialTick = player.hurtTime - hurt;
        holder.damageTint$setVariant(DamageVariant.OTHER);
        try {
            draw.run();
        } finally {
            player.hurtTime = hurtTime;
            TintFade.previewPartialTick = Float.NaN;
            holder.damageTint$setVariant(heldVariant);
        }
    }
}
