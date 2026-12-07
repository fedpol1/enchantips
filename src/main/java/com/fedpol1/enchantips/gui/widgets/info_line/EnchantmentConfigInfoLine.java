package com.fedpol1.enchantips.gui.widgets.info_line;

import com.fedpol1.enchantips.config.ModCategory;
import com.fedpol1.enchantips.config.tree.EnchantmentGroupNode;
import com.fedpol1.enchantips.config.tree.Node;
import net.minecraft.network.chat.Component;

import java.util.Map;

public class EnchantmentConfigInfoLine extends CollapsibleInfoLine {

    private final EnchantmentGroupNode node;

    public EnchantmentConfigInfoLine(EnchantmentGroupNode node) {
        super(Component.literal(node.getIdentifier()));
        this.node = node;
    }

    public EnchantmentGroupNode getNode() {
        return this.node;
    }

    @Override
    public void refresh(int index) {
        for(Map.Entry<String, Node> entry : ModCategory.INDIVIDUAL_ENCHANTMENTS.getNode().getChildren()) {
            if(entry.getValue().equals(this.node)) {
                super.refresh(index);
                return;
            }
        }
        this.markRemoved();
        // two ways for an enchantment to be removed:
        //   - delete button
        //   - prune-enchantments action option
        // both things handle refreshing automatically via setter
        // hence, refresh is not needed here
    }
}
