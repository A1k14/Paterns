package Chain;

public class KitchenBreaker extends BaseCircuitBreaker {
    private final int MAX_CAPACITY = 30;

    @Override
    public void handleSurge(int amperage) {
        if (amperage <= MAX_CAPACITY) {
            System.out.println("Кухонний автомат спрацював. Стрибок " + amperage + "А нейтралізовано. Кухня знеструмлена.");
        } else {
            System.out.println("Кухонний автомат не витримав " + amperage + "А. Напруга йде далі...");
            passToNext(amperage);
        }
    }
}
