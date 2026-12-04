package com.fedpol1.enchantips.config.deserializer;

import com.fedpol1.enchantips.config.ModCategory;
import com.fedpol1.enchantips.config.tree.*;
import com.google.gson.*;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class ConfigTreeDeserializer implements JsonDeserializer<ConfigTree> {

    private static final HashMap<String, String> FIXERS = new HashMap<>();

    static {
        FIXERS.put("tooltips/swatches", "per_enchantment/swatches");
        FIXERS.put("tooltips/anvil_cost", "per_enchantment/anvil_cost");
        FIXERS.put("tooltips/maximum_enchantment_level", "per_enchantment/maximum_level");
        FIXERS.put("tooltips/enchantment_targets", "per_enchantment/targets");
        FIXERS.put("tooltips/enchantment_tags", "per_enchantment/tags");
        FIXERS.put("tooltips/glint_override", "per_itemstack/glint_override");
        FIXERS.put("tooltips/repair_cost", "per_itemstack/repair_cost");
        FIXERS.put("tooltips/enchantability", "per_itemstack/enchantability");
        FIXERS.put("user_interface/highlights", "per_itemstack/highlights");
        FIXERS.put("tooltips/modified_enchanting_power/color", "enchanting_helpers/color");
        FIXERS.put("tooltips/modified_enchanting_power/color.value", "enchanting_helpers/color.value");
        FIXERS.put("tooltips/modified_enchanting_power/switch", "enchanting_helpers/enchanting_power.switch");
        FIXERS.put("tooltips/extra_enchantments/switch", "enchanting_helpers/extra_enchantments.switch");
        FIXERS.put("tooltips/extra_enchantments/limit", "enchanting_helpers/extra_enchantments.limit");
        FIXERS.put("user_interface/widgets", "miscellaneous/widgets");
        FIXERS.put("user_interface/miscellaneous/unbreakable.color", "miscellaneous/unbreakable/color");
        FIXERS.put("user_interface/miscellaneous/unbreakable.highlight", "miscellaneous/unbreakable/highlight");
        FIXERS.put("tooltips/miscellaneous/decoration", "miscellaneous/decoration");
        FIXERS.put("user_interface/miscellaneous/prioritize_overmax_enchantments", "miscellaneous/prioritize_overmax_enchantments");
        FIXERS.put("user_interface/miscellaneous/global_name_modification", "miscellaneous/global_name_modification");
    }

    public ConfigTree deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        try {
            ConfigTreeDeserializer.fix(json);
        } catch(RuntimeException _) {}
        ConfigTreeDeserializer.deserializeImpl(json, ConfigTree.root);
        return null;
    }

    private static void deserializeImpl(JsonElement json, Node node) {
        for(Map.Entry<String, JsonElement> current : json.getAsJsonObject().asMap().entrySet()) {
            Node child = node.getChild(current.getKey());
            if(child == null) { continue; }
            if(child == ModCategory.INDIVIDUAL_ENCHANTMENTS.getNode()) {
                ConfigTreeDeserializer.deserializeEnchantments(current.getValue(), child);
            } else if(child instanceof OptionNode<?>) {
                ((OptionNode<?>) child).getData().readStringValue(current.getValue().getAsString());
            } else {
                ConfigTreeDeserializer.deserializeImpl(current.getValue(), child);
            }
        }
    }

    private static void deserializeEnchantments(JsonElement json, Node node) {
        if(node != ModCategory.INDIVIDUAL_ENCHANTMENTS.getNode()) { throw new IllegalStateException("Found enchantment outside of individual_enchantments."); }
        TreeMap<String, JsonElement> enchantments = new TreeMap<>(json.getAsJsonObject().asMap());
        for(Map.Entry<String, JsonElement> current : enchantments.entrySet()) {
            EnchantmentGroupNode group = ((CategoryNode) node).addEnchantmentGroup(current.getKey());
            ConfigTreeDeserializer.deserializeImpl(current.getValue(), group);
        }
    }

    private static void fix(JsonElement json) throws IllegalStateException, ClassCastException {
        JsonObject root = json.getAsJsonObject();
        JsonElement tooltips = root.get("tooltips");
        if(tooltips == null) { return; } // don't try to fix if config is already fixed
        for(Map.Entry<String, String> entry : ConfigTreeDeserializer.FIXERS.entrySet()) {
            String[] keyPath = entry.getKey().split("/");
            String[] valuePath = entry.getValue().split("/");
            JsonElement current = root;
            for(String keySegment : keyPath) {
                current = current.getAsJsonObject().get(keySegment);
            }
            JsonElement oldValue = current;
            current = root;
            for(String valueSegment : Arrays.stream(valuePath).limit(valuePath.length-1).toList()) {
                if(!current.getAsJsonObject().has(valueSegment)) {
                    current.getAsJsonObject().add(valueSegment, new JsonObject());
                }
                current = current.getAsJsonObject().getAsJsonObject(valueSegment);
            }
            current.getAsJsonObject().add(valuePath[valuePath.length-1], oldValue);
        }
    }
}
