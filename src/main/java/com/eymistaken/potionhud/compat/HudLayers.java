package com.eymistaken.potionhud.compat;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

/**
 * Registering this mod's HUD layers with Fabric API.
 *
 * <p>Fabric API's HUD element was handed the frame's {@code DeltaTracker} as a second
 * argument until 26.4, which carries it on the graphics object instead. Neither layer here
 * reads it, so the layers take the graphics object alone and only this class knows which
 * shape the element has.
 */
public final class HudLayers {

    private HudLayers() {}

    /** Something drawn on the HUD every frame. */
    @FunctionalInterface
    public interface Layer {
        void draw(GuiGraphicsExtractor graphics);
    }

    /** A layer standing in for one of Minecraft's, which it may still ask to draw. */
    @FunctionalInterface
    public interface Wrapper {
        void draw(GuiGraphicsExtractor graphics, Runnable original);
    }

    /** Draws {@code layer} every frame, just before vanilla's chat. */
    public static void attachBeforeChat(Identifier id, Layer layer) {
        //? if >=26.4 {
        /*HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, id, layer::draw);
        *///?} else
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, id, (graphics, deltaTracker) -> layer.draw(graphics));
    }

    /** Puts {@code wrapper} in place of Minecraft's effect icons, which it can still draw. */
    public static void wrapMobEffects(Wrapper wrapper) {
        //? if >=26.4 {
        /*HudElementRegistry.replaceElement(VanillaHudElements.MOB_EFFECTS,
            original -> graphics -> wrapper.draw(graphics, () -> original.extractRenderState(graphics)));
        *///?} else {
        HudElementRegistry.replaceElement(VanillaHudElements.MOB_EFFECTS,
            original -> (graphics, deltaTracker) -> wrapper.draw(graphics, () -> original.extractRenderState(graphics, deltaTracker)));
        //?}
    }
}
