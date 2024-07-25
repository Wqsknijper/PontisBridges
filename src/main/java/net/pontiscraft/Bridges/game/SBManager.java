package net.pontiscraft.Bridges.game;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.pontiscraft.Bridges.PontisBridges;
import net.pontiscraft.Bridges.player.BridgesProfile;
import net.pontiscraft.Core.game.scoreboard.CustomScoreboardManager;
import net.pontiscraft.Core.game.scoreboard.FastBoard;
import net.pontiscraft.Core.utils.ColorManager;
import org.bukkit.entity.Player;

import java.time.LocalDate;

public class SBManager extends CustomScoreboardManager {

    private final PontisBridges bridges;
    public SBManager(PontisBridges bridges) {
        super(bridges.getSpigotCore());
        this.bridges = bridges;
    }

    public void updateScores(Player p) {
        BridgesProfile profile = (BridgesProfile) bridges.getPontisAPI().getProfileManager().getProfile(p).getGameProfile();

        FastBoard board = super.getBoards().get(p);
        board.updateTitle(Component.text("Pontis").color(ColorManager.MAIN_PONTIS).append(Component.space().append(Component.text("BETA").decorate(TextDecoration.BOLD).color(ColorManager.YELLOW))));
        board.updateLines(
                Component.text(LocalDate.now().toString()).color(ColorManager.GRAY).decorate(TextDecoration.ITALIC),
                Component.empty(),
                getScoreComponent("Kills", profile.getKills()),
                getScoreComponent("Deaths", profile.getDeaths()),
                getScoreComponent("K/D", profile.getKD()),
                Component.empty(),
                getScoreComponent("Current killstreak", profile.getCurrentKillstreak()),
                getScoreComponent("Highest killstreak", profile.getHighestKillstreak()),
                Component.empty(),
                Component.text("pontis.gg").color(ColorManager.SECONDARY_PONTIS)
        );
    }

    public Component getScoreComponent(String scoreName, int score) {
        return getScoreComponent(scoreName, String.valueOf(score));
    }

    public Component getScoreComponent(String scoreName, double score) {
        return getScoreComponent(scoreName, String.valueOf(score));
    }

    public Component getScoreComponent(String scoreName, String score) {
        return Component.text(scoreName + ": ").color(ColorManager.WHITE).append(Component.text(score).color(ColorManager.GREEN));
    }
}
