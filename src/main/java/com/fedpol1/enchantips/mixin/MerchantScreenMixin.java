package com.fedpol1.enchantips.mixin;

import com.fedpol1.enchantips.config.ModOption;
import com.fedpol1.enchantips.gui.SlotHighlight;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;

@Mixin(targets = "net.minecraft.client.gui.screens.inventory.MerchantScreen$TradeOfferButton")
public abstract class MerchantScreenMixin {

    @WrapOperation(
            method = "extractContents(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screens/inventory/MerchantScreen$TradeOfferButton;extractAndDecorateCostA(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;II)V"
            )
    )
    private void enchantips$highlightFirstbuyItem(@Coerce Object instance, GuiGraphicsExtractor extractor, ItemStack costA, ItemStack baseCostA, int sellItem1X, int decorHeight, Operation<Void> original) {
        if(ModOption.HIGHLIGHTS_SWITCH.getValue()) {
            SlotHighlight.highlightSingleSlot(extractor, costA, sellItem1X, decorHeight, ModOption.HIGHLIGHTS_ALPHA_TRADING.getValue());
        }
        original.call(instance, extractor, costA, baseCostA, sellItem1X, decorHeight);
    }

    @WrapOperation(
            method = "extractContents(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fakeItem(Lnet/minecraft/world/item/ItemStack;II)V"
            )
    )
    private void enchantips$highlightOtherTradeItems(GuiGraphicsExtractor extractor, ItemStack itemStack, int x, int y, Operation<Void> original) {
        if(ModOption.HIGHLIGHTS_SWITCH.getValue()) {
            SlotHighlight.highlightSingleSlot(extractor, itemStack, x, y, ModOption.HIGHLIGHTS_ALPHA_TRADING.getValue());
        }
        original.call(extractor, itemStack, x, y);
    }
}
