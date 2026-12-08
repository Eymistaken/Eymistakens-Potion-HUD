package com.eymistaken.potionhud.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

/**
 * Minecraft's sprite drawing call. 26.4 moved the GUI pipeline it takes from
 * {@code RenderPipelines.GUI_TEXTURED} to {@code GuiPipeline.TEXTURED}; the call is
 * otherwise the same.
 */
public final class Draw {

    private Draw() {}

    /** {@code sprite} stretched over the given rectangle, multiplied by the ARGB {@code tint}. */
    public static void sprite(GuiGraphicsExtractor ctx, Identifier sprite, int x, int y, int w, int h, int tint) {
        //? if >=26.4 {
        /*ctx.blitSprite(net.minecraft.client.gui.GuiPipeline.TEXTURED, sprite, x, y, w, h, tint);
        *///?} else
        ctx.blitSprite(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, sprite, x, y, w, h, tint);
    }
}
