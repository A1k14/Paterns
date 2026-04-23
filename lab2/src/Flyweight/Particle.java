package Flyweight;

public class Particle {
    private int x, y;
    private int speed;
    private ParticleType type;

    public Particle(int x, int y, int speed, ParticleType type) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y, speed);
    }
}
