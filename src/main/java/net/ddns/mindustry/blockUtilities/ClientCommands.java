package net.ddns.mindustry.blockUtilities;

import arc.util.CommandHandler;
import arc.util.Log;
import mindustry.Vars;
import mindustry.gen.Call;
import mindustry.gen.Player;
import mindustry.world.Tile;
import net.ddns.mindustry.blockUtilities.DataStructures.BlockData;
import net.ddns.mindustry.blockUtilities.DataStructures.CyclicBlockData;

import static net.ddns.mindustry.blockUtilities.Main.history;

public class ClientCommands {
    public static void load(CommandHandler handler) {
        handler.<Player>register("history", "Gets the history of the block at the cursor.", (args, player) -> {
            Tile tile = Vars.world.tileWorld((int) player.unit().aimX, (int) player.unit().aimY);
            CyclicBlockData data = history.getHistory(tile.x, tile.y);
            BlockData blockData = data.getData()[0];

            if (blockData == null) {
                Call.infoToast(player.con(), "[scarlet]No history for that tile.", 5);
                return;
            }

            player.sendMessage(String.valueOf(blockData.birthTime));
        });
    }
}
