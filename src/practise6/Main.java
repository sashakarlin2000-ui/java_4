package practise6;

import java.util.Scanner;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        ExpeditionLog log = new ExpeditionLog();
        MissionAnalyzer analyzer = new MissionAnalyzer();

        while (true) {
            System.out.println("""

                    1 - Добавить спуск (GravityDrop)
                    2 - Добавить двигатель (EngineBurn)
                    3 - Все этапы
                    4 - Сортировка по нагрузке
                    5 - Грузы по приоритету и массе
                    6 - Рекомендации по телам
                    7 - Тестовые данные
                    8 - Демонстрация ООП и record
                    0 - Выход
                    """);

            try {
                switch (ask("Пункт: ").trim()) {
                    case "1" -> addDrop(log);
                    case "2" -> addBurn(log);
                    case "3" -> printSeq("Все этапы:", log, log.size());
                    case "4" -> printArr("По нагрузке:", log.toSortedArray());
                    case "5" -> printSeq("Грузы:", analyzer.getSortedPayloads(log), log.size());
                    case "6" -> {
                        for (CelestialBody b : CelestialBody.values()) {
                            System.out.println("* " + analyzer.describeBodyRecommendation(b));
                        }
                    }
                    case "7" -> loadSample(log);
                    case "8" -> demo(analyzer);
                    case "0" -> { return; }
                    default -> System.out.println("Неверный пункт.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static PayloadSpec readPayload() {
        return new PayloadSpec(
                ask("Название груза: "),
                readDouble("Масса груза (кг): ", v -> v > 0, "Число должно быть больше 0."),
                readInt("Приоритет (1-5): ", v -> v >= 1 && v <= 5, "Приоритет должен быть от 1 до 5.")
        );
    }

    private static CelestialBody readBody() {
        CelestialBody[] bodies = CelestialBody.values();
        for (int i = 0; i < bodies.length; i++) {
            System.out.printf("  %d - %s (%s, g=%.2f)%n",
                    i + 1, bodies[i].name(), bodies[i].getName(), bodies[i].getDefaultGravity());
        }
        int idx = readInt("Номер тела: ", v -> v >= 1 && v <= bodies.length,
                "Введите число от 1 до " + bodies.length + ".");
        return bodies[idx - 1];
    }

    private static void addDrop(ExpeditionLog log) {
        String title = ask("Название этапа: ");
        PayloadSpec payload = readPayload();
        CelestialBody body = readBody();
        String useDefault = ask("Стандартное g (" + body.getDefaultGravity() + ")? (y/n): ").trim().toLowerCase();

        MissionAction action = "n".equals(useDefault)
                ? new GravityDrop(title, payload, body, readDouble("g (м/с²): ", v -> v > 0, "Число должно быть больше 0."))
                : new GravityDrop(title, payload, body);

        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void addBurn(ExpeditionLog log) {
        String title = ask("Название этапа: ");
        PayloadSpec payload = readPayload();
        double a = readDouble("Ускорение a: ", v -> v > 0, "Число должно быть больше 0.");
        double k = readDouble("Коэффициент k: ", v -> v > 0, "Число должно быть больше 0.");

        MissionAction action = new EngineBurn(title, payload, a, k);
        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void printSeq(String title, Iterable<?> items, int size) {
        System.out.println("\n--- " + title + " ---");
        if (size == 0) {
            System.out.println("Пусто.");
            return;
        }
        int i = 1;
        for (Object item : items) {
            System.out.println((i++) + ". " + item);
        }
    }

    private static void printArr(String title, Object[] items) {
        System.out.println("\n--- " + title + " ---");
        if (items.length == 0) {
            System.out.println("Пусто.");
            return;
        }
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    private static void loadSample(ExpeditionLog log) {
        log.addAction(new EngineBurn("Старт", new PayloadSpec("Топливный бак", 800, 3), 4.2, 1.15));
        log.addAction(new GravityDrop("Марс", new PayloadSpec("Марсоход", 420, 1), CelestialBody.MARS));
        log.addAction(new GravityDrop("Луна", new PayloadSpec("Модуль", 420, 2), CelestialBody.MOON));
        log.addAction(new EngineBurn("Орбита", new PayloadSpec("Ретранслятор", 150, 1), 2.5, 1.05));
        System.out.println("Загружено 4 этапа. Всего: " + log.size());
    }

    private static void demo(MissionAnalyzer analyzer) {
        PayloadSpec p1 = new PayloadSpec("Зонд", 300, 1);
        PayloadSpec p2 = new PayloadSpec("Зонд", 300, 1);
        PayloadSpec pMod = p1.withUpdatedMass(350);

        MissionAction a1 = new GravityDrop("Спуск", p1, CelestialBody.MARS);
        MissionAction a2 = new GravityDrop("Спуск", p2, CelestialBody.MARS);

        System.out.println("p1 / pMod / p1.equals(p2): " + p1 + " / " + pMod + " / " + p1.equals(p2));
        System.out.println("a1.equals(a2): " + a1.equals(a2) + ", hashCode: " + (a1.hashCode() == a2.hashCode()));
        System.out.println("a1: " + a1);
        System.out.println(analyzer.describeBodyRecommendation(CelestialBody.TITAN));
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }

    private static int readInt(String prompt, java.util.function.IntPredicate ok, String err) {
        while (true) {
            try {
                int v = Integer.parseInt(ask(prompt).trim());
                if (ok.test(v)) return v;
                System.out.println(err);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private static double readDouble(String prompt, java.util.function.DoublePredicate ok, String err) {
        while (true) {
            try {
                double v = Double.parseDouble(ask(prompt).trim().replace(',', '.'));
                if (ok.test(v)) return v;
                System.out.println(err);
            } catch (NumberFormatException e) {
                System.out.println("Введите число.");
            }
        }
    }
}