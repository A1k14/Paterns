package bridge;

public class Mers implements Auto {
    private final Generator generator;
    public Mers(Generator generator) {
        this.generator = generator;
    }

    @Override
    public void engine() {
        System.out.println("Mers engine started");
        generator.start();
    }

    @Override
    public void turnedoff() {
        System.out.println("Mers engine stopped");
        generator.stop();
    }
}
