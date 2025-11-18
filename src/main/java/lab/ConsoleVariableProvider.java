package lab;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleVariableProvider implements VariableProvider {
    private final Map<String, Double> cache = new HashMap<>();
    private final Scanner scanner;

    public ConsoleVariableProvider(Scanner sc) {
        this.scanner = sc;
    }

    @Override
    public double get(String varName) {
        if (cache.containsKey(varName)) return cache.get(varName);

        System.out.print("Введите значение переменной " + varName + ": ");
        double v = scanner.nextDouble();
        cache.put(varName, v);
        return v;
    }
}

