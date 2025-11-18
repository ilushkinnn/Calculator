package lab;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите выражение:");
        String expr = sc.nextLine();

        try {
            Calculator calc = new Calculator(new ConsoleVariableProvider(sc));
            double result = calc.evaluate(expr);
            System.out.println("Результат: " + result);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
