package practise5;

import java.util.Objects;

public abstract class MissionAction implements Comparable<MissionAction> {

    private final String title;
    private final double massKg;

    protected MissionAction(String title, double massKg) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название этапа не может быть пустым");
        }
        if (massKg <= 0) {
            throw new IllegalArgumentException("Масса должна быть больше 0");
        }
        this.title = title;
        this.massKg = massKg;
    }

    public String getTitle() {
        return title;
    }

    public double getMassKg() {
        return massKg;
    }

    public abstract double calculateLoad(); // в Ньютонах (Н)

    public abstract String getDetails();

    @Override
    public int compareTo(MissionAction other) {
        return Double.compare(this.calculateLoad(), other.calculateLoad());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Масса: %.1f кг | Нагрузка: %.2f Н",
                title, getDetails(), massKg, calculateLoad());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MissionAction that)) return false;
        return Double.compare(massKg, that.massKg) == 0 && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, massKg);
    }
}