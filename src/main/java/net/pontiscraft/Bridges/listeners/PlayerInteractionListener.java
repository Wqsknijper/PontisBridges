package net.pontiscraft.Bridges.listeners;

import net.pontiscraft.Bridges.managers.BridgesManager;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerInteractionListener implements Listener {

    private final BridgesManager manager;
    public PlayerInteractionListener(BridgesManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onRightClick(PlayerInteractEvent event) {
        if (event.getItem() != null && event.getItem().getType() == Material.CLOCK) {
            manager.spawn(event.getPlayer());
        }
    }
}
