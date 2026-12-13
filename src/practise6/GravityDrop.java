package practise6;

import java.util.Objects;

public class GravityDrop extends MissionAction {

    private final CelestialBody body;
    private final double gravity;

    public GravityDrop(String title, PayloadSpec payload, CelestialBody body) {
        this(title, payload, body, body.getDefaultGravity());
    }

    public GravityDrop(String title, PayloadSpec payload, CelestialBody body, double gravity) {
        super(title, payload);
        this.body = Objects.requireNonNull(body, "Небесное тело не может быть null");
        if (gravity <= 0) {
            throw new IllegalArgumentException("Ускорение свободного падения должно быть больше 0");
        }
        this.gravity = gravity;
    }

    public CelestialBody getBody() {
        return body;
    }

    private double getEnvironmentFactor() {
        return switch (body) {
            case MOON -> 1.00;
            case EARTH -> 0.96;
            case MARS -> 0.98;
            case TITAN -> 0.95;
        };
    }

    @Override
    public double calculateLoad() {
        return getMassKg() * gravity * getEnvironmentFactor();
    }

    @Override
    public String getDetails() {
        return String.format("Посадка на %s (g=%.2f м/с², коэфф. среды=%.2f)",
                body.getName(), gravity, getEnvironmentFactor());
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof GravityDrop that)) return false;
        return Double.compare(gravity, that.gravity) == 0 && body == that.body;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), body, gravity);
    }
}