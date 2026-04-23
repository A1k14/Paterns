package Flyweight;

public class ParticleType {
    private String color;
    private String shape;

    public ParticleType(String color, String shape) {
        this.color = color;
        this.shape = shape;
    }

    public void draw(int x, int y, int speed) {
        System.out.println(
                "Draw " + shape + " particle, color: " + color +
                        " at (" + x + "," + y + "), speed: " + speed
        );
    }
}