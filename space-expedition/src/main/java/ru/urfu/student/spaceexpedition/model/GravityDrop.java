package ru.urfu.student.spaceexpedition.model;

import ru.urfu.student.spaceexpedition.exception.InvalidMissionRuleException;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class GravityDrop extends MissionAction {

    private final CelestialBody body;
    private final double gravity;

    public GravityDrop(String title, PayloadSpec payload, CelestialBody body) {
        this(title, payload, body, body.getDefaultGravity());
    }

    @JsonCreator
    public GravityDrop(
            @JsonProperty("title") String title,
            @JsonProperty("payload") PayloadSpec payload,
            @JsonProperty("body") CelestialBody body,
            @JsonProperty("gravity") double gravity) {
        super(title, payload);
        this.body = Objects.requireNonNull(body, "Небесное тело не может быть null");
        if (gravity <= 0) {
            throw new IllegalArgumentException("Ускорение свободного падения должно быть больше 0");
        }
        double minAllowed = body.getDefaultGravity() * 0.5;
        double maxAllowed = body.getDefaultGravity() * 2.0;
        if (gravity < minAllowed || gravity > maxAllowed) {
            throw new InvalidMissionRuleException(String.format(
                    "Недопустимое ускорение g=%.2f м/с² для объекта '%s': допустимый диапазон [%.2f .. %.2f] м/с².",
                    gravity, body.getRussianName(), minAllowed, maxAllowed
            ));
        }
        this.gravity = gravity;
        validateLoadRules();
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
                body.getRussianName(), gravity, getEnvironmentFactor());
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