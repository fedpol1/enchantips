package com.fedpol1.enchantips.gui.widgets.tiny;

import com.fedpol1.enchantips.gui.widgets.info_line.ConfigInfoLine;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;

public abstract class TextSetter<T> extends BaseSetter<ConfigInfoLine<T>, T> {

    protected TextField textField;

    public TextSetter(int x, int y, ConfigInfoLine<T> line, T value) {
        super(x, y, line);
        this.value = value;
        this.action = () -> this.textField.setFocused(!this.textField.isFocused());
    }

    public abstract void readStringValue(String s);

    public abstract String getStringValue();

    @Override
    public void setValue(T c) {
        this.value = c;
        this.textField.setValue(this.getStringValue());
    }

    @Override
    public boolean canTrigger() {
        return true;
    }

    @Override
    public void onUnfocus() {
        this.textField.setFocused(false);
    }

    @Override
    public boolean keyPressed(KeyEvent input) {
        if(!this.isFocused()) { return false; }
        if(this.textField.keyPressed(input)) {
            this.readStringValue(this.textField.getValue());
            return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(CharacterEvent input) {
        if(!this.isFocused()) { return false; }
        if(this.textField.charTyped(input)) {
            this.readStringValue(this.textField.getValue());
            return true;
        }
        return false;
    }
}
