package ru.urfu.student.spaceexpedition.app;

import ru.urfu.student.spaceexpedition.exception.EmptyExpeditionLogException;
import ru.urfu.student.spaceexpedition.exception.InvalidMissionRuleException;
import ru.urfu.student.spaceexpedition.model.CelestialBody;
import ru.urfu.student.spaceexpedition.model.EngineBurn;
import ru.urfu.student.spaceexpedition.model.GravityDrop;
import ru.urfu.student.spaceexpedition.model.MissionAction;
import ru.urfu.student.spaceexpedition.model.PayloadSpec;
import ru.urfu.student.spaceexpedition.service.ExpeditionLog;
import ru.urfu.student.spaceexpedition.service.MissionAnalyzer;

import ru.urfu.student.spaceexpedition.service.JournalFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;

public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        JournalFile file = new JournalFile(Path.of("expedition.json"));
        ExpeditionLog log;
        try {
            log = file.load();
        } catch (IOException e) {
            System.err.println("Не удалось прочитать expedition.json: " + e.getMessage());
            return;
        }
        MissionAnalyzer analyzer = new MissionAnalyzer();

        while (true) {
            System.out.println("""

                    1 - Добавить спуск (GravityDrop)
                    2 - Добавить двигатель (EngineBurn)
                    3 - Все этапы
                    4 - Сортировка по нагрузке
                    5 - Сортировка грузов
                    6 - Рекомендации по телам
                    7 - Тестовые данные
                    8 - Демо ООП и record
                    9 - Демо исключений
                    0 - Выход
                    """);

            try {
                int previousSize = log.size();
                switch (ask("Пункт: ").trim()) {
                    case "1" -> addDrop(log);
                    case "2" -> addBurn(log);
                    case "3" -> printSeq("Все этапы:", analyzer.getAllStagesChecked(log));
                    case "4" -> printArr("По нагрузке:", log.toSortedArray());
                    case "5" -> printSeq("Грузы:", analyzer.getSortedPayloads(log));
                    case "6" -> {
                        for (CelestialBody b : CelestialBody.values()) {
                            System.out.println("* " + analyzer.describeBodyRecommendation(b));
                        }
                    }
                    case "7" -> loadSample(log);
                    case "8" -> demoFeatures(analyzer);
                    case "9" -> demoExceptions(analyzer);
                    case "0" -> { return; }
                    default -> System.out.println("Неверный пункт.");
                }
                if (log.size() != previousSize) {
                    file.save(log);
                }
            } catch (IOException e) {
                System.err.println("Изменения остались только в памяти: " + e.getMessage());
            } catch (EmptyExpeditionLogException e) {
                System.out.println("[EmptyExpeditionLogException] " + e.getMessage());
            } catch (InvalidMissionRuleException e) {
                System.out.println("[InvalidMissionRuleException] " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("[IllegalArgumentException] " + e.getMessage());
            }
        }
    }

    private static PayloadSpec readPayload() {
        return new PayloadSpec(
                ask("Название груза: "),
                readDouble("Масса (кг): ", v -> v > 0, "Число должно быть > 0."),
                readInt("Приоритет (1-5): ", v -> v >= 1 && v <= 5, "Приоритет от 1 до 5.")
        );
    }

    private static CelestialBody readBody() {
        CelestialBody[] bodies = CelestialBody.values();
        for (int i = 0; i < bodies.length; i++) {
            System.out.printf("  %d - %s (%s, g=%.2f)%n",
                    i + 1, bodies[i].name(), bodies[i].getRussianName(), bodies[i].getDefaultGravity());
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
                ? new GravityDrop(title, payload, body, readDouble("g (м/с²): ", v -> v > 0, "Число должно быть > 0."))
                : new GravityDrop(title, payload, body);

        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void addBurn(ExpeditionLog log) {
        String title = ask("Название этапа: ");
        PayloadSpec payload = readPayload();
        double a = readDouble("Ускорение a: ", v -> v > 0, "Число должно быть > 0.");
        double k = readDouble("Коэффициент k: ", v -> v > 0, "Число должно быть > 0.");

        MissionAction action = new EngineBurn(title, payload, a, k);
        log.addAction(action);
        System.out.println("Добавлено: " + action);
    }

    private static void printSeq(String header, Iterable<?> items) {
        System.out.println("\n--- " + header + " ---");
        int i = 1;
        for (Object item : items) {
            System.out.println((i++) + ". " + item);
        }
    }

    private static void printArr(String header, Object[] items) {
        System.out.println("\n--- " + header + " ---");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    private static void loadSample(ExpeditionLog log) {
        int start = log.size();
        log.addAction(new EngineBurn("Старт", new PayloadSpec("Топливный бак", 800, 3), 4.2, 1.15));
        log.addAction(new GravityDrop("Марс", new PayloadSpec("Марсоход", 420, 1), CelestialBody.MARS));
        log.addAction(new GravityDrop("Луна", new PayloadSpec("Модуль", 420, 2), CelestialBody.MOON));
        log.addAction(new EngineBurn("Орбита", new PayloadSpec("Ретранслятор", 150, 1), 2.5, 1.05));
        System.out.println("Загружено 4 этапа. Всего: " + log.size());
        MissionAction[] added = log.toArray();
        for (int i = start; i < added.length; i++) {
            System.out.println((i - start + 1) + ". " + added[i]);
        }
    }

    private static void demoFeatures(MissionAnalyzer analyzer) {
        System.out.println("\n--- 1. Record и неизменяемость ---");
        PayloadSpec p1 = new PayloadSpec("Зонд", 300, 1);
        PayloadSpec p2 = new PayloadSpec("Зонд", 300, 1);
        PayloadSpec pMod = p1.withUpdatedMass(350);
        System.out.println("Исходный груз: " + p1);
        System.out.println("Новый груз: " + pMod);
        System.out.println("Масса исходного груза осталась: " + p1.massKg());
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1 == p2: " + (p1 == p2));

        System.out.println("\n--- 2. equals и hashCode ---");
        MissionAction a1 = new GravityDrop("Спуск", p1, CelestialBody.MARS);
        MissionAction a2 = new GravityDrop("Спуск", p2, CelestialBody.MARS);
        System.out.println("Первый этап: " + a1);
        System.out.println("Второй этап: " + a2);
        System.out.println("equals: " + a1.equals(a2));
        System.out.println("hashCode первого: " + a1.hashCode());
        System.out.println("hashCode второго: " + a2.hashCode());

        System.out.println("\n--- 3. Полиморфизм ---");
        MissionAction burn = new EngineBurn("Разгон", pMod, 3.0, 1.1);
        System.out.println("GravityDrop: " + a1);
        System.out.println("Нагрузка спуска: " + a1.calculateLoad() + " Н");
        System.out.println("EngineBurn: " + burn);
        System.out.println("Нагрузка разгона (350 * 3.0 * 1.1): " + burn.calculateLoad() + " Н");

        System.out.println("\n--- 4. Enum и switch ---");
        System.out.println("Небесное тело: " + CelestialBody.TITAN);
        System.out.println(analyzer.describeBodyRecommendation(CelestialBody.TITAN));
    }

    private static void demoExceptions(MissionAnalyzer analyzer) {
        System.out.println("\n--- 1. Пустой журнал ---");
        ExpeditionLog empty = new ExpeditionLog();
        System.out.println("Количество этапов: " + empty.size());
        try {
            analyzer.getSortedPayloads(empty);
        } catch (EmptyExpeditionLogException e) {
            System.out.println("EmptyExpeditionLogException: " + e.getMessage());
        }

        System.out.println("\n--- 2. Некорректный груз ---");
        String name = "   ";
        double mass = -10;
        int priority = 8;
        System.out.println("Название: [" + name + "]");
        System.out.println("Масса: " + mass + " кг");
        System.out.println("Приоритет: " + priority);
        try {
            new PayloadSpec(name, mass, priority);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        System.out.println("\n--- 3. Недопустимая гравитация ---");
        PayloadSpec probe = new PayloadSpec("Зонд", 200, 2);
        CelestialBody body = CelestialBody.MOON;
        double gravity = 8.5;
        System.out.println("Груз: " + probe);
        System.out.println("Небесное тело: " + body);
        System.out.println("Стандартная гравитация: " + body.getDefaultGravity());
        System.out.println("Заданная гравитация: " + gravity);
        try {
            new GravityDrop("Спуск", probe, body, gravity);
        } catch (InvalidMissionRuleException e) {
            System.out.println("InvalidMissionRuleException: " + e.getMessage());
        }

        System.out.println("\n--- 4. Превышение нагрузки ---");
        PayloadSpec flagship = new PayloadSpec("Флагман", 2500, 1);
        double acceleration = 5.0;
        double efficiency = 1.2;
        System.out.println("Груз: " + flagship);
        System.out.println("Ускорение: " + acceleration);
        System.out.println("Коэффициент: " + efficiency);
        System.out.println("Расчётная нагрузка: " + flagship.massKg() * acceleration * efficiency + " Н");
        try {
            new EngineBurn("Старт", flagship, acceleration, efficiency);
        } catch (InvalidMissionRuleException e) {
            System.out.println("InvalidMissionRuleException: " + e.getMessage());
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }

    private static int readInt(String prompt, IntPredicate ok, String err) {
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

    private static double readDouble(String prompt, DoublePredicate ok, String err) {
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