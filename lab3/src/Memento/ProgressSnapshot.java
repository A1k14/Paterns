package Memento;

public class ProgressSnapshot {
    private final int level;
    private final int health;

    public ProgressSnapshot(int level, int health) {
        this.level = level;
        this.health = health;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }
}
