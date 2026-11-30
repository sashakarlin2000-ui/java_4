package practise6;

import java.util.Scanner;

public class n3 {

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

                    Planet planet = choosePlanet();   // enum + switch

                    Calculation c = new CustomGravity(mass, planet);
                    System.out.println(c);
                    history.add(c);
                }

                case "3" -> history.printHistory();
                case "4" -> demonstrateOOP();

                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }

                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    private static Planet choosePlanet() {
        System.out.println("Выберите планету:");
        System.out.println("1 - Земля\n2 - Луна\n3 - Марс\n4 - Юпитер\n5 - Венера");
        System.out.print("Пункт: ");

        int choice = SC.nextInt();
        SC.nextLine();

        return switch (choice) {
            case 1 -> Planet.EARTH;
            case 2 -> Planet.MOON;
            case 3 -> Planet.MARS;
            case 4 -> Planet.JUPITER;
            case 5 -> Planet.VENUS;
            default -> {
                System.out.println("Неверный выбор, используется Земля.");
                yield Planet.EARTH;
            }
        };
    }

    private static void demonstrateOOP() {

        Calculation calculation = new EarthGravity(10);
        System.out.println("\nCalculation:");
        System.out.println(calculation);

        Calculation[] calculations = {
                new EarthGravity(10),
                new CustomGravity(10, Planet.MOON),
                new CustomGravity(10, Planet.MARS)
        };

        System.out.println("\nПолиморфизм:");
        for (Calculation c : calculations) {
            System.out.println(c.getDescription() + " -> " + c.calculate() + " Н");
        }

        // record + Comparable
        GravityResult[] results = {
                new GravityResult("Луна", 10, Planet.MOON, 16.2),
                new GravityResult("Марс", 10, Planet.MARS, 37.1),
                new GravityResult("Земля", 10, Planet.EARTH, 98.1)
        };

        System.out.println("\nСортировка record (Comparable):");
        java.util.Arrays.sort(results);
        for (GravityResult r : results) {
            System.out.println(r);
        }

        GravityResult r1 = new GravityResult("Луна", 10, Planet.MOON, 16.2);
        GravityResult r2 = new GravityResult("Луна", 10, Planet.MOON, 16.2);
        System.out.println("\nequals(): " + r1.equals(r2));
        System.out.println("hashCode: " + r1.hashCode());
        System.out.println("toString(): " + r1);
    }
}