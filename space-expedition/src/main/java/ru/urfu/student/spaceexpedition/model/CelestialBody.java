package ru.urfu.student.spaceexpedition.model;

public enum CelestialBody {
    EARTH("Земля", 9.81),
    MOON("Луна", 1.62),
    MARS("Марс", 3.71),
    TITAN("Титан", 1.35);

    private final String russianName;
    private final double defaultGravity;

    CelestialBody(String russianName, double defaultGravity) {
        this.russianName = russianName;
        this.defaultGravity = defaultGravity;
    }

    public String getRussianName() {
        return russianName;
    }

    public double getDefaultGravity() {
        return defaultGravity;
    }
}