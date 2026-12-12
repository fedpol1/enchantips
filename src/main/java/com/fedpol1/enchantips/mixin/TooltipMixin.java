package com.fedpol1.enchantips.mixin;

import com.fedpol1.enchantips.config.ModOption;
import net.minecraft.client.gui.components.Tooltip;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Tooltip.class)
public abstract class TooltipMixin {

    @ModifyArgs(
            method = "splitTooltip(Lnet/minecraft/client/Minecraft;Lnet/minecraft/network/chat/Component;)Ljava/util/List;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;")
    )
    private static void enchantips$modifyTooltipWidth(Args args) {
        args.set(1, ModOption.TOOLTIP_WIDTH.getValue());
    }
}
