package Chain;

public class BuildingBreaker extends BaseCircuitBreaker {
    @Override
    public void handleSurge(int amperage) {
        System.out.println("Під'їзний запобіжник спрацював. Стрибок " + amperage + "А нейтралізовано. Увесь під'їзд знеструмлено.");
    }
}
