package com.fedpol1.enchantips;

import com.fedpol1.enchantips.config.ModConfig;
import com.fedpol1.enchantips.event.EnchantmentScreenEvents;
import com.fedpol1.enchantips.gui.screen.EnchantmentInfoScreen;
import com.fedpol1.enchantips.resources.SymbolSetReloadListener;
import com.fedpol1.enchantips.util.EnchantmentBookshelfContext;
import com.fedpol1.enchantips.util.EnchantmentBoundsContext;
import com.fedpol1.enchantips.util.EnchantmentSeedContext;
import com.fedpol1.enchantips.util.EnchantmentSeedSearcher;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingContext;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EnchantipsClient implements ClientModInitializer {

    public static final String MODID = "enchantips";
    public static final Logger LOGGER = LogManager.getLogger();
    public static SymbolSetReloadListener symbolSetReloadListener = new SymbolSetReloadListener();

    private static final KeyMapping ENCHANTMENT_INFO_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.enchantips.enchantment_info",
            InputConstants.Type.KEYBOARD,
            InputConstants.UNKNOWN.getValue(), // unbound by default
            KeyMapping.Category.MISC
    ), KeyMappingContext.IN_GAME);

    private static final KeyMapping CONTEXT_RESET_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.enchantips.context.reset",
            InputConstants.Type.KEYBOARD,
            InputConstants.UNKNOWN.getValue(), // unbound by default
            KeyMapping.Category.MISC
    ), KeyMappingContext.IN_SCREEN);

    @Override
    public void onInitializeClient() {
        ModConfig.registerConfig();

        ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if(screen instanceof EnchantmentScreen) {
                ScreenMouseEvents.afterMouseScroll(screen).register(EnchantmentScreenEvents::onScroll);
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Screen current = Minecraft.getInstance().gui.screen();
            if(ENCHANTMENT_INFO_KEY.consumeClick() && !(current instanceof EnchantmentInfoScreen)) {
                Minecraft.getInstance().setScreenAndShow(
                        new EnchantmentInfoScreen(current)
                );
            }
            if(CONTEXT_RESET_KEY.consumeClick()) {
                EnchantipsClient.resetContexts();
            }
        });

        Identifier symbolSetReloader = EnchantipsClient.id(SymbolSetReloadListener.DIRECTORY);

        ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(
                symbolSetReloader, symbolSetReloadListener
        );
    }

    public static Identifier id(String s) {
        return Identifier.fromNamespaceAndPath(EnchantipsClient.MODID, s);
    }

    public static void resetContexts() {
        EnchantmentBoundsContext.reset();
        EnchantmentSeedContext.reset();
        EnchantmentBookshelfContext.reset();
        EnchantmentSeedSearcher.reset();
    }
}
