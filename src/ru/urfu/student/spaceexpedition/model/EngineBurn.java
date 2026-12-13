package ru.urfu.student.spaceexpedition.model;

import java.util.Objects;

public class EngineBurn extends MissionAction {

    private final double acceleration;
    private final double efficiencyFactor;

    public EngineBurn(String title, PayloadSpec payload, double acceleration, double efficiencyFactor) {
        super(title, payload);
        if (acceleration <= 0) {
            throw new IllegalArgumentException("Ускорение должно быть больше 0");
        }
        if (efficiencyFactor <= 0) {
            throw new IllegalArgumentException("Коэффициент тяги должен быть больше 0");
        }
        this.acceleration = acceleration;
        this.efficiencyFactor = efficiencyFactor;
        validateLoadRules();
    }

    @Override
    public double calculateLoad() {
        return getMassKg() * acceleration * efficiencyFactor;
    }

    @Override
    public String getDetails() {
        return String.format("Тяга двигателя (a=%.2f м/с², k=%.2f)", acceleration, efficiencyFactor);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof EngineBurn that)) return false;
        return Double.compare(acceleration, that.acceleration) == 0
                && Double.compare(efficiencyFactor, that.efficiencyFactor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), acceleration, efficiencyFactor);
    }
}