package com.fedpol1.enchantips.mixin;

import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EditBox.class)
public interface EditBoxAccessor {

    @Accessor("highlightPos")
    int getHighlightPosition();

    @Accessor("maxLength")
    int getMaxLength();
}
