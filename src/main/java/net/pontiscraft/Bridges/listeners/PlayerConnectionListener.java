package net.pontiscraft.Bridges.listeners;

import net.kyori.adventure.text.Component;
import net.pontiscraft.Bridges.PontisBridges;
import net.pontiscraft.Bridges.game.SBManager;
import net.pontiscraft.Bridges.player.BridgesProfile;
import net.pontiscraft.Core.data.MainProfile;
import org.bson.Document;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.logging.Level;

public class PlayerConnectionListener implements Listener {

    private final PontisBridges main;
    private final SBManager sbManager;
    public PlayerConnectionListener(PontisBridges main) {
        this.main = main;
        this.sbManager = (SBManager) main.getBridgesManager().getScoreboardManager();
    }


    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();

        MainProfile profile = main.getPontisAPI().getProfileManager().createProfile(event.getPlayer());
        profile.setGameProfile(new BridgesProfile(profile));

        sbManager.createBoard(p);

        main.getPontisAPI().getDatabaseManager().getPlayerProfileDocument(event.getPlayer(), doc -> {
            // Debug log om te zien of de callback wordt aangeroepen
            System.out.println("getPlayerProfileDocument callback aangeroepen voor speler: " + p.getName());

            if (doc == null) {
                System.out.println("Document niet gevonden voor speler: " + p.getName());
                profile.createProfile(event.getPlayer().getUniqueId());
            } else {
                System.out.println("Document gevonden voor speler: " + p.getName());
                profile.fromDocument(doc);
            }
        });
    }








    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        MainProfile profile = main.getPontisAPI().getProfileManager().getProfile(p);
        Document doc = profile.toDocument();


        main.getPontisAPI().getDatabaseManager().storePlayerProfileDocument(p, doc, (succes) -> {
            if (!succes) {
                Bukkit.getLogger().log(Level.SEVERE, doc.toString());
            }
        });

        main.getPontisAPI().getProfileManager().deleteProfile(event.getPlayer());
    }

}
