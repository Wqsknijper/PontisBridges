package net.pontiscraft.Bridges.listeners;

import net.pontiscraft.Bridges.PontisBridges;
import net.pontiscraft.Bridges.player.BridgesProfile;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockListener implements Listener {

    private final PontisBridges pontisBridges;
    public BlockListener(PontisBridges pontisBridges) {
        this.pontisBridges = pontisBridges;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (event.isCancelled() || event.getPlayer().getGameMode() == GameMode.CREATIVE) return;

        BridgesProfile profile = (BridgesProfile) pontisBridges.getPontisAPI().getProfileManager().getProfile(event.getPlayer()).getGameProfile();

        event.setCancelled(true);
        event.getBlock().setType(Material.AIR);

        event.getPlayer().getInventory().addItem(profile.getBlock().getPlayerBlocks(1));
    }
}
