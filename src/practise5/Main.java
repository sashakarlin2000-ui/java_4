package practise5;

import java.util.Scanner;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        ExpeditionLog log = new ExpeditionLog();

        while (true) {
            System.out.println("""

                    1 - Добавить спуск (GravityDrop)
                    2 - Добавить двигатель (EngineBurn)
                    3 - Все этапы
                    4 - Сортировка по нагрузке
                    5 - Тестовые данные
                    6 - Полиморфизм
                    7 - equals / hashCode / toString
                    0 - Выход
                    """);

            try {
                switch (SC.nextLine().trim()) {
                    case "1" -> addDrop(log);
                    case "2" -> addBurn(log);
                    case "3" -> printList("Все этапы:", log);
                    case "4" -> printList("По нагрузке:", log.toSortedArray());
                    case "5" -> loadSample(log);
                    case "6" -> demoPolymorphism();
                    case "7" -> demoObject();
                    case "0" -> { return; }
                    default -> System.out.println("Неверный пункт.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void addDrop(ExpeditionLog log) {
        String title = ask("Название этапа: ");
        double mass = askDouble("Масса (кг): ");
        String body = ask("Небесное тело: ");
        double g = askDouble("g (м/с²): ");

        MissionAction action = new GravityDrop(title, mass, body, g);
        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void addBurn(ExpeditionLog log) {
        String title = ask("Название этапа: ");
        double mass = askDouble("Масса (кг): ");
        double a = askDouble("Ускорение a (м/с²): ");
        double k = askDouble("Коэффициент k: ");

        MissionAction action = new EngineBurn(title, mass, a, k);
        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void printList(String header, Iterable<MissionAction> items) {
        System.out.println("\n--- " + header + " ---");
        int i = 1;
        for (MissionAction item : items) {
            System.out.println((i++) + ". " + item);
        }
        if (i == 1) System.out.println("Пусто.");
    }

    private static void printList(String header, MissionAction[] items) {
        System.out.println("\n--- " + header + " ---");
        if (items.length == 0) {
            System.out.println("Пусто.");
            return;
        }
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    private static void loadSample(ExpeditionLog log) {
        log.addAction(new EngineBurn("Старт", 500, 4.5, 1.15));
        log.addAction(new GravityDrop("Марс", 500, "Марс", 3.71));
        log.addAction(new GravityDrop("Луна", 500, "Луна", 1.62));
        log.addAction(new EngineBurn("Орбита", 500, 1.2, 1.05));
        System.out.println("Загружено 4 этапа. Всего: " + log.size());
    }

    private static void demoPolymorphism() {
        MissionAction[] actions = {
                new GravityDrop("Марс", 300, "Марс", 3.71),
                new EngineBurn("Разгон", 300, 5.0, 1.10),
                new GravityDrop("Луна", 300, "Луна", 1.62)
        };
        for (MissionAction a : actions) {
            System.out.printf("%s -> %s | %.2f Н%n", a.getTitle(), a.getDetails(), a.calculateLoad());
        }
    }

    private static void demoObject() {
        MissionAction a = new GravityDrop("Марс", 400, "Марс", 3.71);
        MissionAction b = new GravityDrop("Марс", 400, "Марс", 3.71);
        MissionAction c = new GravityDrop("Луна", 400, "Луна", 1.62);

        System.out.println(a);
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.equals(c): " + a.equals(c));
        System.out.println("hashCode a / b / c: " + a.hashCode() + " / " + b.hashCode() + " / " + c.hashCode());
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }

    private static double askDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(ask(prompt).trim().replace(',', '.'));
                if (v > 0) return v;
                System.out.println("Число должно быть больше 0.");
            } catch (NumberFormatException e) {
                System.out.println("Введите число.");
            }
        }
    }
}