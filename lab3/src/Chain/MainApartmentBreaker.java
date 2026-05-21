package Chain;

public class MainApartmentBreaker extends BaseCircuitBreaker {
    private final int MAX_CAPACITY = 60;

    @Override
    public void handleSurge(int amperage) {
        if (amperage <= MAX_CAPACITY) {
            System.out.println("Квартирний автомат спрацював. Стрибок " + amperage + "А нейтралізовано. Квартира знеструмлена.");
        } else {
            System.out.println("Квартирний автомат не витримав " + amperage + "А. Напруга йде далі...");
            passToNext(amperage);
        }
    }
}
