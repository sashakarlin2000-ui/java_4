package practise6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class CalculationHistory {

    private final List<GravityResult> results = new ArrayList<>();

    void add(Calculation c) {
        results.add(new GravityResult(
                c.getDescription(),
                c.getMass(),
                c.getPlanet(),
                c.calculate()
        ));
    }

    void printHistory() {
        if (results.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }

        System.out.println("\nИстория (в порядке добавления):");
        results.forEach(System.out::println);

        List<GravityResult> sorted = new ArrayList<>(results);
        Collections.sort(sorted); // использует compareTo записи

        System.out.println("\nОтсортировано по весу:");
        sorted.forEach(System.out::println);
    }
}