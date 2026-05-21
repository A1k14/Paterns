package around;
import java.util.function.Consumer;

class DatabaseConnection {
    private DatabaseConnection() { System.out.println("--> Ініціалізація з'єднання з БД"); }
    
    public void executeQuery() { System.out.println("--> Обробка SQL запиту..."); }
    
    private void disconnect() { System.out.println("--> З'єднання закрито."); }

    public static void runWithResource(Consumer<DatabaseConnection> action) {
        DatabaseConnection db = new DatabaseConnection();
        try {
            action.accept(db);
        } finally {
            db.disconnect();
        }
    }
}

public class ExecuteAroundDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація Execute Around ===");

        DatabaseConnection.runWithResource(db -> {
            db.executeQuery();
            System.out.println("--> Додаткова обробка результатів клієнтом");
        });
    }
}
