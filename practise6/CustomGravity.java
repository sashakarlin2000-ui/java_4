package practise6;

import java.util.Objects;

public class CustomGravity extends Calculation {

    private final Planet planet;

    public CustomGravity(double mass, Planet planet) {
        super(mass);
        this.planet = Objects.requireNonNull(planet, "planet");
    }

    @Override
    public double calculate() {
        return getMass() * planet.getGravity();
    }

    @Override
    public String getDescription() {
        return "Расчёт на объекте: " + planet.getTitle()
                + " (g = " + planet.getGravity() + " м/с²)";
    }

    @Override
    public Planet getPlanet() {
        return planet;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CustomGravity other = (CustomGravity) o;
        return planet == other.planet;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), planet);
    }
}