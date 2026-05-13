package net.ddns.mindustry.blockUtilities.DataStructures;

import arc.Events;
import arc.util.Nullable;
import mindustry.Vars;
import mindustry.game.EventType;

import static net.ddns.mindustry.blockUtilities.Configs.historyLimit;

public class MapHistory {
    private CyclicBlockData[] data;
    private int size;

    public MapHistory() {
        Events.on(EventType.WorldLoadEndEvent.class, this::reset);
        Events.on(EventType.BlockBuildEndEvent.class, (e) -> {
            BlockData data = new BlockData(e.tile.x, e.tile.y, e.unit.getPlayer());

            int index = toIndex(e.tile.x, e.tile.y);
            this.data[index].append(data);
        });
    }

    public void reset(@Nullable EventType.WorldLoadEndEvent e) {
        this.size = Vars.world.height() * Vars.world.width();
        this.data = new CyclicBlockData[this.size];

        for (int x = 0; x < Vars.world.width(); x++) {
            for (int y = 0; y < Vars.world.height(); y++) {
                this.data[toIndex(x, y)] = new CyclicBlockData(historyLimit.num());
            }
        }
    }

    public CyclicBlockData getHistory(int x, int y) {
        int index = toIndex(x, y);
        return this.data[index];
    }

    private int toIndex(int x, int y) {
        return (Vars.world.width() * y) + x;
    }
}
