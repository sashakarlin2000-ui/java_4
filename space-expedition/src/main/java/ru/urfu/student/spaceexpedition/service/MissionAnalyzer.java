package ru.urfu.student.spaceexpedition.service;

import ru.urfu.student.spaceexpedition.exception.EmptyExpeditionLogException;
import ru.urfu.student.spaceexpedition.model.CelestialBody;
import ru.urfu.student.spaceexpedition.model.MissionAction;
import ru.urfu.student.spaceexpedition.model.PayloadSpec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MissionAnalyzer {

    public List<MissionAction> getAllStagesChecked(ExpeditionLog log) throws EmptyExpeditionLogException {
        if (log.size() == 0) {
            throw new EmptyExpeditionLogException(
                    "Журнал этапов пуст: сначала добавьте этапы или загрузите тестовый набор."
            );
        }
        List<MissionAction> result = new ArrayList<>();
        for (MissionAction action : log) {
            result.add(action);
        }
        return result;
    }

    public List<PayloadSpec> getSortedPayloads(ExpeditionLog log) throws EmptyExpeditionLogException {
        if (log.size() == 0) {
            throw new EmptyExpeditionLogException(
                    "Нет грузов для сортировки: журнал этапов экспедиции пуст."
            );
        }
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