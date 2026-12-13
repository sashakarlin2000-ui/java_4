package practise5;

import java.util.Objects;

public class GravityDrop extends MissionAction {

    private final String bodyName;
    private final double gravity;

    public GravityDrop(String title, double massKg, String bodyName, double gravity) {
        super(title, massKg);
        if (bodyName == null || bodyName.isBlank()) {
            throw new IllegalArgumentException("Укажите название небесного тела");
        }
        if (gravity <= 0) {
            throw new IllegalArgumentException("Ускорение свободного падения должно быть больше 0");
        }
        this.bodyName = bodyName;
        this.gravity = gravity;
    }

    @Override
    public double calculateLoad() {
        return getMassKg() * gravity;
    }

    @Override
    public String getDetails() {
        return "Гравитация (" + bodyName + ", g=" + gravity + " м/с²)";
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof GravityDrop that)) return false;
        return Double.compare(gravity, that.gravity) == 0
                && Objects.equals(bodyName, that.bodyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bodyName, gravity);
    }
}
