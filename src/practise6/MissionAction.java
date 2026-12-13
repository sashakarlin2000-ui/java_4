package practise6;

import java.util.Objects;

public abstract class MissionAction implements Comparable<MissionAction> {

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