package com.fedpol1.enchantips.mixin;

import net.minecraft.client.gui.components.Tooltip;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Tooltip.class)
public interface TooltipAccessor {

    @Accessor("MAX_WIDTH")
    static int getMaxWidth() {
        throw new AssertionError();
    }
}
