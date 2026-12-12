package com.fedpol1.enchantips.mixin;

import net.minecraft.client.gui.components.inventory.EnchantmentOptionButton;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EnchantmentOptionButton.class)
public interface EnchantmentOptionButtonAccessor {

    @Accessor("index")
    int getIndex();
}
