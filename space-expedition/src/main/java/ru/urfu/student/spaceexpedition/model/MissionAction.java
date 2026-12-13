package ru.urfu.student.spaceexpedition.model;

import ru.urfu.student.spaceexpedition.exception.InvalidMissionRuleException;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = GravityDrop.class, name = "drop"),
        @JsonSubTypes.Type(value = EngineBurn.class, name = "burn")
})
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE)
public abstract class MissionAction implements Comparable<MissionAction> {

    private static final double MAX_HIGH_PRIORITY_LOAD_N = 10_000.0;

    private final String title;
    private final PayloadSpec payload;

    protected MissionAction(String title, PayloadSpec payload) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название этапа не может быть пустым");
        }
        this.title = title;
        this.payload = Objects.requireNonNull(payload, "Спецификация груза не может быть null");
    }

    public String getTitle() {
        return title;
    }

    public PayloadSpec getPayload() {
        return payload;
    }

    public double getMassKg() {
        return payload.massKg();
    }

    public abstract double calculateLoad();

    public abstract String getDetails();

    protected void validateLoadRules() {
        double load = calculateLoad();
        if (payload.priorityLevel() == 1 && load > MAX_HIGH_PRIORITY_LOAD_N) {
            throw new InvalidMissionRuleException(String.format(
                    "Нарушено правило безопасности: груз высшего приоритета (1) '%s' получает нагрузку %.2f Н, что превышает предел %.2f Н.",
                    payload.name(), load, MAX_HIGH_PRIORITY_LOAD_N
            ));
        }
    }

    @Override
    public int compareTo(MissionAction other) {
        return Double.compare(this.calculateLoad(), other.calculateLoad());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Груз: %s (%.1f кг, приор. %d) | Нагрузка: %.2f Н",
                title, getDetails(), payload.name(), payload.massKg(),
                payload.priorityLevel(), calculateLoad());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MissionAction that)) return false;
        return Objects.equals(title, that.title) && Objects.equals(payload, that.payload);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, payload);
    }
}