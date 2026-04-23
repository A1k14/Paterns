package bridge;

public class BMW implements Auto {
    private final Generator generator;
    public BMW(Generator generator) {
        this.generator = generator;
    }
    @Override
    public void engine() {
        System.out.println("BMW engine started");
        generator.start();
    }
    @Override
    public void turnedoff() {
        System.out.println("BMW turnedoff");
        generator.stop();
    }
}
