package strategy;

import java.util.function.Function;

public class StrategyDemo {
    public static void main(String[] args) {
        System.out.println("--- Functional Strategy Implementation ---");

        Function<Double, Double> baseTax = amount -> amount * 1.20;
        Function<Double, Double> reducedTax = amount -> amount * 1.05;
        Function<Double, Double> zeroTax = amount -> amount;

        double baseAmount = 500.0;
        
        System.out.println("Base amount: " + baseAmount);
        System.out.println("Amount with standard tax (20%): " + applyTax(baseAmount, baseTax));
        System.out.println("Amount with reduced tax (5%): " + applyTax(baseAmount, reducedTax));
        System.out.println("Amount without tax: " + applyTax(baseAmount, zeroTax));
    }

    public static double applyTax(double amount, Function<Double, Double> taxStrategy) {
        return taxStrategy.apply(amount);
    }
}
