package net.ddns.mindustry.blockUtilities;

import mindustry.net.Administration;

import static net.ddns.mindustry.blockUtilities.Main.history;

public class Configs {
    public static Administration.Config historyLimit;

    public static void load() {
        historyLimit = new Administration.Config("block-history-limit", "Max size of the block history.",
                10, () -> history.reset(null));
    }
}
