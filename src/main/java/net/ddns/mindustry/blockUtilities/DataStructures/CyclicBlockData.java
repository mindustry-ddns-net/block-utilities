package net.ddns.mindustry.blockUtilities.DataStructures;

public class CyclicBlockData {
    private final int maxSize;
    private int index;
    private BlockData[] data;

    CyclicBlockData(int maxSize) {
        if (maxSize <= 0) {
            throw (new ArrayIndexOutOfBoundsException("Max size cannot be equal to or less than zero."));
        }

        this.maxSize = maxSize;
        this.data = new BlockData[maxSize];
        this.index = 0;
    }

    public void append(BlockData value) {
        int index = this.index % this.maxSize;
        this.data[index] = value;
        this.index++;
    }

    public BlockData[] getData() {
        return this.data.clone();
    }

    public void clear() {
        this.data = new BlockData[this.maxSize];
    }
}
