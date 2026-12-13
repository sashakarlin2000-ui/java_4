package practise3;

import java.util.Arrays;
import java.util.Scanner;

class GravityCalculator {
    private static final Scanner SC = new Scanner(System.in);
    private static final double G = 9.8;

    public static void main(String[] args) {
        double[][] history = new double[0][2];

        while (true) {
            System.out.print("""
                    
                    МЕНЮ
                    1 - Расчёт силы тяжести
                    2 - О программе
                    3 - О разработчике
                    4 - История расчётов
                    0 - Выход
                    Выберите пункт: """);

            switch (SC.nextLine().trim()) {
                case "1" -> {
                    double[] params = input();

                    if (params != null) {
                        calculate(params);
                        output(params);
                        history = saveResult(history, params);
                    }
                }

                case "2" -> System.out.println(
                        "\nРасчёт F = m * g, где g = " + G + " м/с²");

                case "3" -> System.out.println(
                        "\nСтудент: Карлин А.Н. | Группа: РИ-250932 | Лаб. №3");

                case "4" -> printHistory(history);

                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }

                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    // Ввод данных
    private static double[] input() {
        while (true) {
            System.out.print(
                    "\nВведите массу в кг (или 'q' для отмены): ");

            String input = SC.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                return null;
            }

            try {
                double mass = Double.parseDouble(input);
                double[] params = {mass, 0};

                if (check(params)) {
                    return params;
                }

                System.out.println("Масса должна быть больше 0.");

            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }

    private static boolean check(double[] params) {
        return Double.isFinite(params[0]) && params[0] > 0;
    }

    private static void calculate(double[] params) {
        params[1] = params[0] * G;
    }

    private static void output(double[] params) {
        System.out.printf("Сила тяжести: %.2f Н%n", params[1]);
    }

    private static double[][] saveResult(
            double[][] history, double[] params) {

        history = Arrays.copyOf(history, history.length + 1);
        history[history.length - 1] = params.clone();

        return history;
    }

    private static void printHistory(double[][] history) {
        if (history.length == 0) {
            System.out.println("\nИстория расчётов пуста.");
            return;
        }

        System.out.println("\nИСТОРИЯ РАСЧЁТОВ");

        for (int i = 0; i < history.length; i++) {
            System.out.printf(
                    "%d. Масса: %.2f кг | Сила тяжести: %.2f Н%n",
                    i + 1,
                    history[i][0],
                    history[i][1]
            );
        }
    }
}
