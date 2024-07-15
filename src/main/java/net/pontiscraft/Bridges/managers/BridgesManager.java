package net.pontiscraft.Bridges.managers;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.pontiscraft.Bridges.PontisBridges;
import net.pontiscraft.Bridges.game.SBManager;
import net.pontiscraft.Bridges.player.BridgesProfile;
import net.pontiscraft.Core.events.PlayerDeathEvent;
import net.pontiscraft.Core.game.GameManager;
import net.pontiscraft.Core.server.LobbyItem;
import net.pontiscraft.Core.utils.ColorManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class BridgesManager extends GameManager {

    private final PontisBridges main;
    public BridgesManager(PontisBridges pontisBridges) {
        super(pontisBridges, pontisBridges.getPontisAPI().getProfileManager(), "bridges");

        this.main = pontisBridges;

        super.setScoreboardManager(new SBManager(main));

        deathLoop();
    }

    @Override
    public void initiateLobbyItems() {
        LobbyItem[] lobbyItems = new LobbyItem[35];

        ItemStack quickRespawnItem = new ItemStack(Material.CLOCK);
        quickRespawnItem.editMeta(meta -> {
            meta.displayName(Component.text("Quick Respawn").color(ColorManager.SECONDARY_PONTIS).decoration(TextDecoration.ITALIC, false).decorate(TextDecoration.BOLD));
            meta.lore(List.of(
                    Component.empty(),
                    Component.text("Use this to quickly respawn using").color(ColorManager.GRAY),
                    Component.text("the same settings you used last.").color(ColorManager.GRAY),
                    Component.empty())
            );
        });

        lobbyItems[4] = new LobbyItem(quickRespawnItem, "QR1");

        super.setDefaultLobbyItems(lobbyItems);
    }

    @Override
    public void initiateSettings() {
        this.getServerSettings().teleportToLobbyOnJoinSetting(true);

        this.getGameSettings().setKillOnVoidSetting(true);

        this.getGameSettings().setHasRandomSpawns(true);
        this.getGameSettings().setRandomSpawnsRangeStart(getConfig().getInt("settings.randomSpawnsRangeStart"));
        this.getGameSettings().setRandomSpawnsRangeEnd(getConfig().getInt("settings.randomSpawnsRangeEnd"));
        this.getGameSettings().setRandomSpawnsRangeAmount(getConfig().getInt("settings.randomSpawnsAmount"));
        this.getGameSettings().setMaxSpawnHeight(getConfig().getInt("settings.randomSpawnsMaxY"));

        this.getGameSettings().setFallDamageSetting(false);
        this.getGameSettings().setPlayerDamageMultiplier(0);

        this.getServerSettings().playerTakesDamageSetting(true);
    }

    @Override
    public void spawn(Player player) {
        player.teleport(getRandomSpawn());

        BridgesProfile profile = (BridgesProfile) main.getSpigotCore().getPontisAPI().getProfileManager().getProfile(player).getGameProfile();
        profile.setInGame(true);

        profile.updateSlots();

        player.getInventory().clear();
        fillInventory(player);
    }

    public void fillInventory(Player player) {
        BridgesProfile profile = (BridgesProfile) main.getPontisAPI().getProfileManager().getProfile(player).getGameProfile();

        ItemStack[] it = new ItemStack[9];
        for (int i = 0; i < 9; i++) {
            it[i] = profile.getBlock().getPlayerBlocks(64);
        }

        player.getInventory().setContents(it);
    }

    public void deathLoop() {
        Location centerLoc = super.getConfiguratedSpawns().get("_center");
        main.getServer().getScheduler().scheduleSyncRepeatingTask(main, () -> main.getServer().getOnlinePlayers().forEach(p -> {
            BridgesProfile profile = (BridgesProfile) this.getProfileManager().getProfile(p).getGameProfile();

            Location pLoc = p.getLocation();
            pLoc.setY(centerLoc.getY());

            if (profile.isInGame() && (p.getLocation().getY() < 50 || pLoc.distance(centerLoc) > 150)) {
                Player attacker = null;
                if (profile.isInCombat()) {
                    attacker = profile.getLastCombat();
                }

                PlayerDeathEvent event = new PlayerDeathEvent(attacker, p);
                event.callEvent();
            }

            if (!profile.isInGame() && p.getLocation().getY() < 130) {
                teleportToLobby(p);
            }
        }), 10, 5);
    }
}
