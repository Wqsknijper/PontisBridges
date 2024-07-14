package net.pontiscraft.Bridges.listeners;

import net.pontiscraft.Bridges.PontisBridges;
import net.pontiscraft.Core.events.NPCClickEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class NPCClickListener implements Listener {

    private final PontisBridges plugin;
    public NPCClickListener(PontisBridges plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void click(NPCClickEvent event){
        if (plugin.getBridgesManager().getNpcs().get("selector") != event.getClickedNPC()) return;
        plugin.getBridgesManager().spawn(event.getClicker());
    }

}
