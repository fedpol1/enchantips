package com.fedpol1.enchantips.mixin;

import com.fedpol1.enchantips.accessor.EnchantmentMenuAccess;
import com.fedpol1.enchantips.accessor.EnchantmentScreenAccess;
import com.fedpol1.enchantips.config.ModOption;
import com.fedpol1.enchantips.gui.ScrollableTooltipSection;
import com.fedpol1.enchantips.util.*;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.components.inventory.EnchantmentOptionButton;
import net.minecraft.network.chat.CommonComponents;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.enchantment.Enchantment;

@Mixin(EnchantmentScreen.class)
public abstract class EnchantmentScreenMixin implements EnchantmentScreenAccess {

    @Mutable @Final @Shadow
    private final EnchantmentOptionButton[] enchantmentOptions;

    protected EnchantmentScreenMixin(EnchantmentOptionButton[] enchantmentOptions) {
        this.enchantmentOptions = enchantmentOptions;
    }

    @Inject(method = "containerTick()V", at = @At(value = "RETURN"))
    private void enchantips$updateMenu(CallbackInfo ci) {
        EnchantmentMenuAccess menuAccess = (EnchantmentMenuAccess)((EnchantmentScreen)(Object)this).getMenu();
        if(menuAccess.enchantips$isStale()) {
            menuAccess.enchantips$updateContext(0);
            menuAccess.enchantips$updateContext(1);
            menuAccess.enchantips$updateContext(2);
            menuAccess.enchantips$setStale(false);
        }
    }

    @WrapMethod(method = "getClue(I)Lnet/minecraft/network/chat/Component;")
    public Component enchantips$renderExtraEnchantments(
            int index,
            Operation<Component> original
    ) throws IllegalStateException {
        Component clue = original.call(index);
        if(clue == null) {
            return null;
        }
        List<Component> list = new ArrayList<>();
        list.add(clue);
        EnchantmentScreen t = (EnchantmentScreen) (Object)this;
        EnchantmentMenu handler = t.getMenu();
        boolean fullHint = ((EnchantmentMenuAccess)handler).enchantips$isSeeded() && ModOption.ENCHANTMENT_SEED_SWITCH.getValue();
        if(fullHint && ModOption.EXTRA_ENCHANTMENTS_SWITCH.getValue()) {
            ScrollableTooltipSection section = ((EnchantmentMenuAccess)handler).enchantips$getHint(index);
            if(section != null) {
                list.addAll(section.getShownTextAll());
            }
        }
        if(ModOption.ENCHANTMENT_SEED_SWITCH.getValue()) {
            if(!ModOption.ENCHANTING_CONTEXT_SWITCH.getValue() || !fullHint) {
                list.add(TooltipHelper.buildSingleTranslatedInteger(
                        Short.toUnsignedInt((short) handler.getEnchantmentSeed()),
                        TooltipHelper.ENCHANTMENT_SEED_PARTIAL_TOOLTIP
                ));
            }
            if(ModOption.ENCHANTING_CONTEXT_SWITCH.getValue()) {
                ArrayList<Integer> candidates = EnchantmentSeedSearcher.getLatestCandidates();
                list.add(fullHint && !candidates.isEmpty() ?
                        TooltipHelper.buildSingleTranslatedInteger(candidates.getFirst(), TooltipHelper.ENCHANTMENT_SEED_FULL_TOOLTIP) :
                        TooltipHelper.buildSingleTranslatedInteger(candidates.size(), TooltipHelper.ENCHANTMENT_SEED_CANDIDATES_TOOLTIP)
                );
            }
        }
        if(ModOption.ENCHANTING_POWER_SWITCH.getValue() && !fullHint) {
            IntBounds bounds = ((EnchantmentMenuAccess)handler).enchantips$getPowerBounds(index);
            if(bounds != null) {
                list.add(TooltipHelper.buildModifiedLevel(bounds.lower(), bounds.upper()));
            }
        }
        if(!fullHint && ModOption.EXTRA_ENCHANTMENTS_SWITCH.getValue()) {
            ScrollableTooltipSection section = ((EnchantmentMenuAccess)handler).enchantips$getHint(index);
            if(section != null) {
                list.addAll(section.getShownTextAll());
            }
        }
        return CommonComponents.joinLines(list);
    }

    @Redirect(method = "getClue(I)Lnet/minecraft/network/chat/Component;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/Enchantment;getFullname(Lnet/minecraft/core/Holder;I)Lnet/minecraft/network/chat/Component;"))
    private Component enchantips$modifyClueName(Holder<Enchantment> enchantment, int level) {
        return EnchantmentAppearanceHelper.getName(EnchantmentLevel.of(enchantment.value(), level));
    }

    @Unique
    public EnchantmentOptionButton[] enchantips$getOptionButtons() {
        return this.enchantmentOptions;
    }
}
