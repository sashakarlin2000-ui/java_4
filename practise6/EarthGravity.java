package practise6;

import java.util.Objects;

public class EarthGravity extends Calculation {

    // G больше не нужен: берём из enum
    public EarthGravity(double mass) {
        super(mass);
    }

    @Override
    public double calculate() {
        return getMass() * Planet.EARTH.getGravity();
    }

    @Override
    public String getDescription() {
        return "Расчёт на Земле";
    }

    @Override
    public Planet getPlanet() {
        return Planet.EARTH;
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}