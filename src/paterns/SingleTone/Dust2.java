package paterns.SingleTone;

public class Dust2 {
    private static Dust2 map = null;

    private Dust2() {
    }
    public static Dust2 getInstance() {
        if (map == null) {
            map = new Dust2();
            return map;
        }
        return map;
    }

    public void PlayerLoads(){
        System.out.println("All 10 players is loaded");
    }
}
