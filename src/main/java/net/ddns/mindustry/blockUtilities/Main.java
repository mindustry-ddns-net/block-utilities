package net.ddns.mindustry.blockUtilities;

import arc.util.CommandHandler;
import arc.util.Log;
import mindustry.mod.Plugin;
import net.ddns.mindustry.blockUtilities.DataStructures.MapHistory;

public class Main extends Plugin {
    protected static MapHistory history = new MapHistory();

    @Override
    public void init() {
        Configs.load();
    }

    @Override
    public void registerClientCommands(CommandHandler handler) {
        ClientCommands.load(handler);
    }
}
