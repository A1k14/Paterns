package Chain;

public class PowerStrip extends BaseCircuitBreaker {
    private final int MAX_CAPACITY = 15;

    @Override
    public void handleSurge(int amperage) {
        if (amperage <= MAX_CAPACITY) {
            System.out.println("Мережевий фільтр вибив кнопку. Стрибок " + amperage + "А нейтралізовано.");
        } else {
            System.out.println("Мережевий фільтр не витримав " + amperage + "А. Напруга йде далі...");
            passToNext(amperage);
        }
    }
}
