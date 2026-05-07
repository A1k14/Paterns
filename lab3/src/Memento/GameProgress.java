package Memento;

public class GameProgress {
    private int level;
    private int health;

    public void setProgress(int level, int health) {
        this.level = level;
        this.health = health;
    }

    public ProgressSnapshot save() {
        return new ProgressSnapshot(level, health);
    }

    public void restore(ProgressSnapshot snapshot) {
        this.level = snapshot.getLevel();
        this.health = snapshot.getHealth();
    }

    @Override
    public String toString() {
        return "Level: " + level + ", Health: " + health;
    }
}
