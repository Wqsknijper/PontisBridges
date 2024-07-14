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
        board.updateTitle(LegacyComponentSerializer.legacySection().deserialize("§#03FC0B§lP§#03F20A§lo§#03E709§ln§#02DD08§lt§#02D308§li§#02C807§ls §#01B405§lB§#01AA04§lr§#019F03§li§#019503§ld§#008B02§lg§#008001§le§#007600§ls"));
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
                LegacyComponentSerializer.legacySection().deserialize("§#084CFBp§#1054F3o§#195CECn§#2164E4t§#2A6CDDi§#3273D5s§#3A7BCD.§#4383C6g§#4B8BBEg")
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
