package decorator;

import java.util.function.Function;

public class DecoratorDemo {
    public static void main(String[] args) {
        System.out.println("--- Патерн Декоратор (Функціональний підхід) ---");

        Function<String, String> defaultString = s -> s;
        Function<String, String> addAsterisks = s -> "*** " + s + " ***";
        Function<String, String> toLowerCase = String::toLowerCase;

        // Ланцюжок декораторів
        Function<String, String> pipeline = defaultString
                .andThen(addAsterisks)
                .andThen(toLowerCase);

        String input = "Design Patterns in Java";
        System.out.println("Вхідний рядок: " + input);
        System.out.println("Результат після декорування: " + pipeline.apply(input));
    }
}
