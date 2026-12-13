package practise4;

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

            switch (readInt("Выберите пункт: ")) {
                case 1 -> add(history, new EarthGravity(readDouble("Введите массу: ")));
                case 2 -> add(history, new CustomGravity(
                        readDouble("Введите массу: "),
                        readLine("Введите планету: "),
                        readDouble("Введите ускорение: ")));
                case 3 -> history.printHistory();
                case 4 -> demonstrateOOP();
                case 0 -> { System.out.println("До свидания!"); return; }
                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    private static void add(CalculationHistory h, Calculation c) {
        try {
            System.out.println(c);
            h.add(c);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }


    private static int readInt(String p) {
        while (true) {
            try { return Integer.parseInt(readLine(p)); }
            catch (NumberFormatException e) { System.out.println("Введите целое число."); }
        }
    }

    private static double readDouble(String p) {
        while (true) {
            try {
                double v = Double.parseDouble(readLine(p).replace(',', '.'));
                if (!Double.isFinite(v) || v <= 0) {
                    System.out.println("Значение должно быть > 0.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Введите число, например 9.81.");
            }
        }
    }

    private static String readLine(String p) {
        while (true) {
            System.out.print(p);
            String s = SC.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Пустой ввод.");
        }
    }

    private static void demonstrateOOP() {
        Calculation calculation = new EarthGravity(10);
        System.out.println("\nПеременная Calculation:\n" + calculation);

        Calculation[] calculations = {
                new EarthGravity(10),
                new CustomGravity(10, "Луна", 1.62),
                new CustomGravity(10, "Марс", 3.71)
        };

        System.out.println("\nПолиморфизм:");
        for (Calculation c : calculations)
            System.out.println(c);;

        Calculation c1 = new CustomGravity(10, "Луна", 1.62);
        Calculation c2 = new CustomGravity(10, "Луна", 1.62);

        System.out.println("\nequals(): " + c1.equals(c2));
        System.out.println("hashCode c1: " + c1.hashCode());
        System.out.println("hashCode c2: " + c2.hashCode());
        System.out.println("\ntoString(): " + c1);
    }
}