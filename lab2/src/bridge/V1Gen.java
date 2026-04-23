package bridge;

public class V1Gen implements Generator {
    @Override
    public void start() {
        System.out.println("V1 Gen working...");
    }
    @Override
    public void stop() {
        System.out.println("V1 Gen stop...");
    }
}
