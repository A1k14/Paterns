package bridge;

public class V2Gen implements Generator {
    @Override
    public void start() {
        System.out.println("V2 Gen starting...");
    }
    @Override
    public void stop() {
        System.out.println("V2 Gen stop...");
    }
}
