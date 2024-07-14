package net.pontiscraft.Bridges.game;

import lombok.Getter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.pontiscraft.Core.utils.ColorManager;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

@Getter
public class BridgesBlock {

    private final Material blockType;
    private final String blockName;
    private final String unlockReason;
    public BridgesBlock(Material blockType, String blockName, String unlockReason) {
        this.blockType = blockType;
        this.blockName = blockName;
        this.unlockReason = unlockReason;
    }

    public ItemStack getPlayerBlocks(int amount) {
        ItemStack playerBlock = new ItemStack(blockType, amount);
        playerBlock.editMeta(meta -> meta.displayName(Component.text("Build Blocks").decoration(TextDecoration.ITALIC, false).color(ColorManager.MAIN_PONTIS)));

        return playerBlock;
    }

    public ItemStack getMenuBlocks(boolean unlocked) {
        ItemStack menuBlock = new ItemStack(blockType, 1);

        menuBlock.editMeta(meta -> {
            meta.displayName(Component.text(blockName).decoration(TextDecoration.ITALIC, false).color(unlocked ? ColorManager.GREEN : ColorManager.RED));

            List<Component> lore = new ArrayList<>();
            lore.add(Component.text(unlocked ? "Unlocked " : "Unlock " + this.unlockReason).color(unlocked ? ColorManager.SECONDARY_PONTIS : ColorManager.ORANGE));
            lore.add(Component.empty());
            if (unlocked)
                lore.add(Component.text("Click to select").color(ColorManager.GREEN));
            else
                lore.add(Component.text("Click to unlock").color(ColorManager.ORANGE));
        });

        return menuBlock;
    }
}