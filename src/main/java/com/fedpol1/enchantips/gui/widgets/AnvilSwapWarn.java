package com.fedpol1.enchantips.gui.widgets;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.narration.NarrationTrigger;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class AnvilSwapWarn implements Renderable, GuiEventListener, NarratableEntry {

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final Identifier texture;
    private boolean isFocused = false;

    public AnvilSwapWarn(int x, int y, int width, int height, Identifier texture) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.texture = texture;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor) {
        extractor.blitSprite(GuiPipeline.TEXTURED_PREMULTIPLIED_ALPHA, this.texture, this.x, this.y, this.width, this.height);
    }

    @Override
    public void setFocused(boolean focused) {
        this.isFocused = focused;
    }

    @Override
    public boolean isFocused() {
        return this.isFocused;
    }

    @Override
    public @NonNull NarrationPriority narrationPriority(@NonNull NarrationTrigger narrationTrigger) {
        return NarrationPriority.NONE;
    }

    @Override
    public void updateNarration(@NonNull NarrationElementOutput output) {
    }
}
