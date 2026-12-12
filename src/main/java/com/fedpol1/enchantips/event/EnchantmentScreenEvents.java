package com.fedpol1.enchantips.event;

import com.fedpol1.enchantips.accessor.EnchantmentMenuAccess;
import com.fedpol1.enchantips.accessor.EnchantmentScreenAccess;
import com.fedpol1.enchantips.mixin.EnchantmentOptionButtonAccessor;
import net.minecraft.client.gui.components.inventory.EnchantmentOptionButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;

public class EnchantmentScreenEvents {

    public static boolean onScroll(Screen screen, double mouseX, double mouseY, double horizontalAmount, double verticalAmount, boolean consumed) {
        if(!consumed && screen instanceof EnchantmentScreen enchScreen) {
            for(EnchantmentOptionButton option : ((EnchantmentScreenAccess)enchScreen).enchantips$getOptionButtons()) {
                if(!option.isMouseOver(mouseX, mouseY)) {
                    continue;
                }
                ((EnchantmentMenuAccess)enchScreen.getMenu()).enchantips$getEnchantmentHint(
                        ((EnchantmentOptionButtonAccessor)option).getIndex()
                ).scroll((int) -verticalAmount);
            }
        }
        return true;
    }
}
