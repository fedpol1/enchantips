package com.fedpol1.enchantips.gui.widgets.tiny;

import com.fedpol1.enchantips.EnchantipsClient;
import com.fedpol1.enchantips.gui.widgets.info_line.ConfigInfoLine;
import com.fedpol1.enchantips.mixin.EditBoxAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

public class TextField extends EditBox {

    protected String allowedCharacters;

    public TextField(
            int x,
            int y,
            ConfigInfoLine<?> line,
            int maximumLength,
            String allowedCharacters
    ) {
        super(Minecraft.getInstance().font, x, y, Component.empty());
        this.allowedCharacters = allowedCharacters;
        this.setTextShadow(false);
        this.setTextColor(0xffffffff);
        this.setMaxLength(maximumLength);
        this.setHeight(9);
        this.setMaxWidth(this.computeWidth());
        this.setWidth(this.computeWidth());
        this.setValue("");
        this.setEditable(true);
    }

    public int computeWidth() {
        Font textRenderer = Minecraft.getInstance().font;
        int maxWidth = 0;
        for(int c : this.allowedCharacters.toCharArray()) {
            maxWidth = Math.max(maxWidth, textRenderer.width(Component.literal(Character.toString(c))));
        }
        return maxWidth * ((EditBoxAccessor)this).getMaxLength() + 1;
    }

    @Override
    public void extractWidgetRenderState(@NonNull GuiGraphicsExtractor extractor) {
        Font textRenderer = Minecraft.getInstance().font;

        int textWidth = textRenderer.width(Component.literal(this.getValue()));
        // positions measured from right edge
        int sectionStartPos = textRenderer.width(Component.literal(this.getValue().substring(this.getCursorPosition())));
        int sectionEndPos = textRenderer.width(Component.literal(this.getValue().substring(((EditBoxAccessor)this).getHighlightPosition())));
        String selectionPath = sectionStartPos < sectionEndPos ? "selection" : "selection_alt";
        int width = this.getWidth();

        if(this.capturesInput()) {
            extractor.blitSprite(
                    GuiPipeline.TEXTURED_PREMULTIPLIED_ALPHA,
                    EnchantipsClient.id(selectionPath),
                    this.getX() - 1 + width - Math.max(sectionStartPos, sectionEndPos), this.getY(),
                    1 + Math.abs(sectionEndPos - sectionStartPos), 9
            );
        }
        extractor.text(
                Minecraft.getInstance().font,
                Component.literal(this.getValue()),
                this.getX() + width - textWidth, this.getY() + 1,
                0xffffffff, false
        );
    }

    public void setFocused(boolean focused) {
        if(focused && !this.capturesInput()) {
            this.setCursorPosition(this.getValue().length());
            this.setHighlightPos(0);
            Minecraft.getInstance().textInputManager().onTextInputFocusChange(this, true);
        }
        super.setFocused(focused);
    }

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent click, boolean doubled) {
        return false;
    }

    @Override
    public boolean keyPressed(@NonNull KeyEvent input) {
        if(!this.capturesInput()) { return false; }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(@NonNull CharacterEvent input) {
        if(!this.capturesInput()) { return false; }
        return super.charTyped(input);
    }

    @Override
    public void insertText(@NonNull String input) {
        int[] preprocess = input.chars().filter(in -> this.allowedCharacters.chars().anyMatch(allowed -> in == allowed)).toArray();
        String processedInput = new String(preprocess, 0, preprocess.length);
        if(processedInput.length() != input.length()) {
            return;
        }

        int cursorPos = this.getCursorPosition();
        int highlightPos = ((EditBoxAccessor)this).getHighlightPosition();
        int maxLength = ((EditBoxAccessor)this).getMaxLength();
        int excessLength = this.getValue().length() + processedInput.length() - Math.abs(highlightPos-cursorPos) - maxLength;
        if(excessLength > 0) {
            this.setValue(this.getValue().substring(excessLength));
            this.setCursorPosition(cursorPos-excessLength);
            this.setHighlightPos(highlightPos-excessLength);
        }
        super.insertText(processedInput);
    }
}
