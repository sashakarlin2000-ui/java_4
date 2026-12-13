package practise6;

public enum CelestialBody {
    EARTH("Земля", 9.81),
    MOON("Луна", 1.62),
    MARS("Марс", 3.71),
    TITAN("Титан", 1.35);

    private final String name;
    private final double defaultGravity;

    CelestialBody(String name, double defaultGravity) {
        this.name = name;
        this.defaultGravity = defaultGravity;
    }

    public String getName() {
        return name;
    }

    public double getDefaultGravity() {
        return defaultGravity;
    }
}