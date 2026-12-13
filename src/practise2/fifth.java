package practise2;

import java.util.Scanner;

class GravityCalculator {
    private static final Scanner SC = new Scanner(System.in);
    private static final double G = 9.8;

    public static void main(String[] args) {
        while (true) {
            System.out.print("""
                    \nМЕНЮ
                    1 - Расчёт силы тяжести
                    2 - О программе
                    3 - О разработчике
                    0 - Выход
                    Выберите пункт: """);

            switch (SC.nextLine().trim()) {
                case "1" -> calculate();
                case "2" -> System.out.println("\nРасчёт F = m * g, где g = " + G + " м/с²");
                case "3" -> System.out.println("\nСтудент: Карлин А.Н. | Группа: РИ-250932 | Лаб. №2");
                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }
                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    private static void calculate() {
        while (true) {
            System.out.print("\nВведите массу в кг (или 'q' для отмены): ");
            String input = SC.nextLine().trim();

            if (input.equalsIgnoreCase("q")) return;

            try {
                double mass = Double.parseDouble(input);
                if (mass <= 0) {
                    System.out.println("Масса должна быть больше 0.");
                    continue;
                }
                System.out.printf("Сила тяжести: %.2f Н%n", mass * G);
                return;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }
}