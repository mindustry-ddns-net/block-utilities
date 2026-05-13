package net.ddns.mindustry.blockUtilities.DataStructures;

import mindustry.gen.Player;

import java.util.Date;

public class BlockData {
    public int x;
    public int y;
    public Player player;
    public Date birthTime;

    public BlockData(int x, int y, Player player, Date birthTime) {
        this.x = x;
        this.y = y;
        this.player = player;
        this.birthTime = birthTime;
    }

    public BlockData(int x, int y, Player player) {
        this.x = x;
        this.y = y;
        this.player = player;
        this.birthTime = new Date();
    }
}
