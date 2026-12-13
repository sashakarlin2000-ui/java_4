package practise6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MissionAnalyzer {

    public List<PayloadSpec> getSortedPayloads(ExpeditionLog log) {
        List<PayloadSpec> payloads = new ArrayList<>();
        for (MissionAction action : log) {
            payloads.add(action.getPayload());
        }
        Collections.sort(payloads);
        return payloads;
    }

    public String describeBodyRecommendation(CelestialBody body) {
        return switch (body) {
            case MOON -> "Луна (g = 1.62 м/с²): атмосферы нет, требуется мягкое реактивное торможение.";
            case MARS -> "Марс (g = 3.71 м/с²): тонкая атмосфера, полезны парашют и посадочные опоры.";
            case TITAN -> "Титан (g = 1.35 м/с²): плотная атмосфера и малая гравитация — плавный спуск.";
            case EARTH -> "Земля (g = 9.81 м/с²): максимальная гравитация, высокая нагрузка на старте.";
        };
    }
}