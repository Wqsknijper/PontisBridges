package net.pontiscraft.Bridges.player;

import lombok.Getter;
import lombok.Setter;
import net.pontiscraft.Bridges.game.BridgesBlock;
import net.pontiscraft.Bridges.game.SBManager;
import net.pontiscraft.Core.PontisAPI;
import net.pontiscraft.Core.data.GameProfile;
import net.pontiscraft.Core.data.MainProfile;
import org.bson.Document;
import org.bukkit.Material;

import java.util.UUID;

@Getter @Setter
public class BridgesProfile extends GameProfile {

    private BridgesBlock block = new BridgesBlock(Material.LIGHT_GRAY_WOOL, "Gray Wool", "by joining the server.");
    public BridgesProfile(MainProfile parent) {
        super(parent);
    }

    @Override
    public void fromDocument(Document document) {
        super.fromDocument(document);

        if (this.getParent().getPlayer().getName().equals("MarkDeEngeMan"))
            this.block = new BridgesBlock(Material.AMETHYST_BLOCK, "Amethyst", "by winning the invite contest before the BETA.");
    }

    @Override
    public void createProfile(UUID uuid) {
        super.createProfile(uuid);
    }

    @Override
    public void updateStats() {
        ((SBManager) PontisAPI.getPontisAPI().getGameManager().getScoreboardManager()).updateScores(getParent().getPlayer());
    }
}
