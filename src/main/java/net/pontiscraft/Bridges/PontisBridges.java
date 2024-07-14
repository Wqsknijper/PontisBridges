package net.pontiscraft.Bridges;

import lombok.Getter;
import net.pontiscraft.Bridges.listeners.BlockListener;
import net.pontiscraft.Bridges.listeners.NPCClickListener;
import net.pontiscraft.Bridges.listeners.PlayerConnectionListener;
import net.pontiscraft.Bridges.listeners.PlayerInteractionListener;
import net.pontiscraft.Bridges.managers.BridgesManager;
import net.pontiscraft.Core.PontisAPI;
import net.pontiscraft.Core.PontisCore;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;


@Getter
public class PontisBridges extends JavaPlugin {

    private PontisCore spigotCore;
    private BridgesManager bridgesManager;
    private PontisAPI pontisAPI;

    @Override
    public void onEnable() {
        this.spigotCore = PontisAPI.getPontisAPI().getSpigotCore();
        this.pontisAPI = this.spigotCore.getPontisAPI();

        this.register();

        this.pontisAPI.setServerManager(this.bridgesManager);
        this.pontisAPI.setGameManager(this.bridgesManager);

        this.getConfig().getConfigurationSection("spawns").getKeys(false);
    }

    @Override
    public void onDisable() {

    }

    private void register() {
        this.bridgesManager = new BridgesManager(this);

        this.registerListeners();
        this.registerCommands();
    }

    private void registerListeners() {
        final PluginManager pm = this.getServer().getPluginManager();
        pm.registerEvents(new NPCClickListener(this), this);
        pm.registerEvents(new PlayerConnectionListener(this), this);
        pm.registerEvents(new BlockListener(this), this);
        pm.registerEvents(new PlayerInteractionListener(this.bridgesManager), this);
    }

    private void registerCommands() {

    }

}
