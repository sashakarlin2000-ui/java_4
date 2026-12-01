package practise5;

import java.util.Scanner;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {

        CalculationHistory history = new CalculationHistory();

        while (true) {
            System.out.println("""
                    МЕНЮ
                    1 - Расчёт на Земле
                    2 - Расчёт на другой планете
                    3 - История расчётов
                    4 - Демонстрация ООП
                    5 - Сортировка истории (Comparable)
                    0 - Выход
                    """);

            System.out.print("Выберите пункт: ");

            switch (SC.nextLine()) {

                case "1" -> {
                    System.out.print("Введите массу: ");
                    double mass = SC.nextDouble();
                    SC.nextLine();

                    Calculation c = new EarthGravity(mass);

                    System.out.println(c);
                    history.add(c);
                }

                case "2" -> {
                    System.out.print("Введите массу: ");
                    double mass = SC.nextDouble();
                    SC.nextLine();

                    System.out.print("Введите планету: ");
                    String planet = SC.nextLine();

                    System.out.print("Введите ускорение: ");
                    double gravity = SC.nextDouble();
                    SC.nextLine();

                    Calculation c = new CustomGravity(mass, planet, gravity);
                    System.out.println(c);
                    history.add(c);
                }

                case "3" -> history.printHistory();

                case "4" -> demonstrateOOP();

                case "5" -> demonstrateComparable(history);

                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }

                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    private static void demonstrateOOP() {
        Calculation calculation = new EarthGravity(10);

        System.out.println("\nПеременная Calculation:");
        System.out.println(calculation);

        Calculation[] calculations = {
                new EarthGravity(10),
                new CustomGravity(10, "Луна", 1.62),
                new CustomGravity(10, "Марс", 3.71)
        };

        System.out.println("\nПолиморфизм:");

        for (Calculation c : calculations) {
            System.out.println(c.getDescription());
            System.out.println("Результат: " + c.calculate());
        }
    }

    private static void demonstrateComparable(CalculationHistory history) {

        Calculation[] sortedArray = history.getSortedHistory();

        if (sortedArray.length == 0) {
            System.out.println("\nИстория пуста. Добавьте расчёты (пункты 1 или 2), чтобы их отсортировать.");
            return;
        }

        System.out.println("\n=== История ПОСЛЕ сортировки (по силе, возрастание) ===");
        for (Calculation c : sortedArray) {
            System.out.println(c);
        }
    }
}